# Fasta Deliveries Vendor App

The Flutter app sellers use to run their shop on [Fasta Deliveries](https://fastadeliveries.co.ke): orders, products, promotions, BrandSite, payouts and reports.

- Android package: `com.fastadeliveries.vendorapp`
- API: `https://fastadeliveries.co.ke` (see `lib/util/app_constants.dart`)

## Build

```bash
flutter pub get
flutter build apk --release        # installable APK
flutter build appbundle --release  # .aab for Google Play
```

Release builds are signed with the upload key described in `android/key.properties`. Bump `version:` in `pubspec.yaml` before each Play release; Play rejects a build number it has already seen.

See `README-bundle-api.md` for the bundle and BOGO API used by the promotions screens.
