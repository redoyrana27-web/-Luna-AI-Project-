import android.accessibilityservice.AccessibilityService
import android.accessibilityservice.AccessibilityServiceInfo
import android.view.accessibility.AccessibilityEvent

class LunaAccessibilityService : AccessibilityService() {

    override fun onAccessibilityEvent(event: AccessibilityEvent?) {
        // এখানে ইভেন্ট হ্যান্ডেল করার কোড হবে
    }

    override fun onInterrupt() {
        // সার্ভিস বন্ধ হলে কী হবে
    }
}

override fun onAccessibilityEvent(event: AccessibilityEvent?) {
    val packageName = event?.packageName?.toString()
    if (packageName != null) {
        // এখানে অ্যাপের নামের সাথে কাজ করা যাবে
    }
}
