# Apna Ghar Loan Calculator

An offline, single-file housing finance calculator packaged as an Android app with Capacitor. It includes a printable amortization schedule and CSV export and does not need a network connection.

## Update the app

Edit `www/index.html`; it is the Capacitor web app source. The page is self-contained and works offline. In the app, edit loan values and press **Calculate** to apply them. **Download CSV** saves the schedule to Downloads, while **Download PDF** opens Android's print dialog; choose **Save as PDF** there.

## Build and download the Debug APK

The APK build runs automatically when changes are pushed to `main`. To start one manually, open **Actions**, select **Build Debug APK**, and choose **Run workflow**.

When the run completes, open the workflow run and download the artifact named **apna-ghar-loan-calculator-apk**. The artifact contains `app-debug.apk`.
