# Apna Ghar Loan Calculator

An offline, single-file housing finance calculator packaged as an Android app with Capacitor. The English-only interface includes a printable amortization schedule, CSV export, and debt burden ratio calculation without requiring a network connection.

## Update the app

Edit `www/index.html`; it is the Capacitor web app source. The page is self-contained and works offline. In the app, edit loan values and press **Calculate** to apply them. **Download CSV** saves the schedule to Downloads, while **Download PDF** opens Android's print dialog; choose **Save as PDF** there.

The financing amount starts at PKR 0, and the term can be selected from 36 to 120 months. DBR adds the proposed installment to existing monthly installments (six-month installments are divided by six), then divides by monthly income. The maximum DBR is 50%; the app also displays the minimum monthly income needed to stay within that limit. The Early Settlement tab is a visual placeholder and does not calculate settlement amounts.

## Build and download the Debug APK

The APK build runs automatically when changes are pushed to `main`. To start one manually, open **Actions**, select **Build Debug APK**, and choose **Run workflow**.

When the run completes, open the workflow run and download the artifact named **apna-ghar-loan-calculator-apk**. The artifact contains `app-debug.apk`.
