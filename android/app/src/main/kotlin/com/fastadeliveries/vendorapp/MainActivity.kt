package com.fastadeliveries.vendorapp

import io.flutter.embedding.android.FlutterFragmentActivity

// FlutterFragmentActivity, not FlutterActivity: local_auth's biometric prompt needs a FragmentActivity.
class MainActivity : FlutterFragmentActivity()
