// default package

import android.window.BackEvent;
import android.window.OnBackAnimationCallback;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class xd6 implements OnBackAnimationCallback {
    public boolean b;
    public boolean e;
    public final /* synthetic */ LaunchActivity f;
    public final ro a = new ro((int[]) null);
    public boolean c = false;
    public boolean d = false;

    public xd6(LaunchActivity launchActivity) {
        this.f = launchActivity;
    }

    public final void onBackCancelled() {
        ActionBarLayout actionBarLayout;
        this.c = false;
        this.d = false;
        if (this.b) {
            this.a.e();
            this.b = false;
        }
        if (cm.R1() || (actionBarLayout = this.f.s0) == null || !actionBarLayout.m1) {
            return;
        }
        actionBarLayout.m1 = false;
        actionBarLayout.d(true);
    }

    public final void onBackInvoked() {
        this.d = true;
        if (this.b) {
            this.a.e();
            this.b = false;
        }
        boolean R1 = cm.R1();
        LaunchActivity launchActivity = this.f;
        if (R1) {
            launchActivity.onBackPressed();
            return;
        }
        if (launchActivity.d0(true)) {
            ActionBarLayout actionBarLayout = launchActivity.s0;
            if (actionBarLayout == null) {
                launchActivity.onBackPressed();
            } else if (!actionBarLayout.m1) {
                actionBarLayout.E();
            } else {
                actionBarLayout.m1 = false;
                actionBarLayout.d(false);
            }
        }
    }

    public final void onBackProgressed(BackEvent backEvent) {
        ActionBarLayout actionBarLayout;
        ActionBarLayout actionBarLayout2;
        if (this.c && this.d) {
            return;
        }
        float progress = backEvent.getProgress();
        boolean z = this.e;
        LaunchActivity launchActivity = this.f;
        if (!z && progress > 0.015f) {
            this.e = true;
            if (!cm.R1() && launchActivity.d0(false) && (actionBarLayout2 = launchActivity.s0) != null && actionBarLayout2.F(backEvent.getTouchX(), backEvent.getTouchY()) && !this.b) {
                this.a.d();
                this.b = true;
            }
        }
        float max = Math.max(0.0f, progress - 0.015f) / 0.985f;
        if (cm.R1() || (actionBarLayout = launchActivity.s0) == null || !actionBarLayout.m1) {
            return;
        }
        float interpolation = i83.l.getInterpolation(max) * cm.M(56.0f);
        actionBarLayout.o1 = max > 0.0f;
        actionBarLayout.s.setTranslationX(interpolation);
        actionBarLayout.setInnerTranslationX(interpolation);
    }

    public final void onBackStarted(BackEvent backEvent) {
        this.c = true;
        this.d = false;
        this.e = false;
    }
}
