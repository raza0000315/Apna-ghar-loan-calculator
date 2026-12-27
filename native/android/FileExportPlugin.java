package pk.akhuwat.apnagharcalculator;

import android.app.Activity;
import android.content.ContentValues;
import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.print.PrintAttributes;
import android.print.PrintManager;
import android.provider.MediaStore;
import android.webkit.PrintDocumentAdapter;
import com.getcapacitor.JSObject;
import com.getcapacitor.Plugin;
import com.getcapacitor.PluginCall;
import com.getcapacitor.PluginMethod;
import com.getcapacitor.annotation.CapacitorPlugin;
import java.io.File;
import java.io.FileOutputStream;
import java.io.OutputStream;

@CapacitorPlugin(name = "FileExportPlugin")
public class FileExportPlugin extends Plugin {

    @PluginMethod
    public void saveCsv(PluginCall call) {
        String filename = call.getString("filename");
        String contentBase64 = call.getString("contentBase64");
        if (filename == null || contentBase64 == null) {
            call.reject("A filename and CSV content are required.");
            return;
        }

        try {
            byte[] content = android.util.Base64.decode(contentBase64, android.util.Base64.DEFAULT);
            Uri savedUri;
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
                ContentValues values = new ContentValues();
                values.put(MediaStore.Downloads.DISPLAY_NAME, filename);
                values.put(MediaStore.Downloads.MIME_TYPE, "text/csv");
                values.put(
                    MediaStore.Downloads.RELATIVE_PATH,
                    Environment.DIRECTORY_DOWNLOADS + "/Apna Ghar Loan Calculator"
                );
                values.put(MediaStore.Downloads.IS_PENDING, 1);

                Context context = getContext();
                Uri collection = MediaStore.Downloads.EXTERNAL_CONTENT_URI;
                savedUri = context.getContentResolver().insert(collection, values);
                if (savedUri == null) {
                    throw new IllegalStateException("Could not create the CSV file in Downloads.");
                }

                try (OutputStream output = context.getContentResolver().openOutputStream(savedUri)) {
                    if (output == null) {
                        throw new IllegalStateException("Could not write the CSV file.");
                    }
                    output.write(content);
                }

                values.clear();
                values.put(MediaStore.Downloads.IS_PENDING, 0);
                context.getContentResolver().update(savedUri, values, null, null);
            } else {
                File directory = getContext().getExternalFilesDir(Environment.DIRECTORY_DOWNLOADS);
                if (directory == null || (!directory.exists() && !directory.mkdirs())) {
                    throw new IllegalStateException("Could not access the Downloads folder.");
                }
                File file = new File(directory, filename);
                try (FileOutputStream output = new FileOutputStream(file)) {
                    output.write(content);
                }
                savedUri = Uri.fromFile(file);
            }

            JSObject result = new JSObject();
            result.put("uri", savedUri.toString());
            call.resolve(result);
        } catch (Exception exception) {
            call.reject("Could not save the CSV schedule.", exception);
        }
    }

    @PluginMethod
    public void printSchedule(PluginCall call) {
        Activity activity = getActivity();
        activity.runOnUiThread(() -> {
            try {
                PrintManager printManager =
                    (PrintManager) activity.getSystemService(Context.PRINT_SERVICE);
                if (printManager == null) {
                    throw new IllegalStateException("Android print service is unavailable.");
                }
                PrintDocumentAdapter adapter =
                    bridge.getWebView().createPrintDocumentAdapter("Apna-Ghar-Loan-Schedule");
                PrintAttributes attributes = new PrintAttributes.Builder()
                    .setMediaSize(PrintAttributes.MediaSize.ISO_A4)
                    .build();
                printManager.print("Apna Ghar Loan Schedule", adapter, attributes);
                call.resolve();
            } catch (Exception exception) {
                call.reject("Could not open the PDF print dialog.", exception);
            }
        });
    }
}
