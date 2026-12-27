// default package

import android.window.OnBackInvokedCallback;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class ye6 implements OnBackInvokedCallback {
    public final /* synthetic */ LaunchActivity a;

    public ye6(LaunchActivity launchActivity) {
        this.a = launchActivity;
    }

    public final void onBackInvoked() {
        boolean S1 = an.S1();
        LaunchActivity launchActivity = this.a;
        if (S1) {
            launchActivity.onBackPressed();
            return;
        }
        if (launchActivity.e0(true)) {
            ActionBarLayout actionBarLayout = launchActivity.s0;
            if (actionBarLayout == null) {
                launchActivity.onBackPressed();
            } else if (!actionBarLayout.m1) {
                actionBarLayout.F();
            } else {
                actionBarLayout.m1 = false;
                actionBarLayout.d(false);
            }
        }
    }
}
