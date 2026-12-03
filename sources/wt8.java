// default package

import android.app.Activity;
import android.app.Fragment;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class wt8 extends u44 {
    final /* synthetic */ yt8 this$0;

    /* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
    public static final class a extends u44 {
        final /* synthetic */ yt8 this$0;

        public a(yt8 yt8Var) {
            this.this$0 = yt8Var;
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPostResumed(Activity activity) {
            activity.getClass();
            this.this$0.a();
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPostStarted(Activity activity) {
            activity.getClass();
            yt8 yt8Var = this.this$0;
            int i = yt8Var.a + 1;
            yt8Var.a = i;
            if (i == 1 && yt8Var.d) {
                yt8Var.f.e(u66.ON_START);
                yt8Var.d = false;
            }
        }
    }

    public wt8(yt8 yt8Var) {
        this.this$0 = yt8Var;
    }

    @Override // u44, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
        activity.getClass();
        if (Build.VERSION.SDK_INT < 29) {
            int i = ah9.b;
            Fragment findFragmentByTag = activity.getFragmentManager().findFragmentByTag("androidx.lifecycle.LifecycleDispatcher.report_fragment_tag");
            findFragmentByTag.getClass();
            ((ah9) findFragmentByTag).a = this.this$0.n;
        }
    }

    @Override // u44, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        activity.getClass();
        yt8 yt8Var = this.this$0;
        int i = yt8Var.b - 1;
        yt8Var.b = i;
        if (i == 0) {
            Handler handler = yt8Var.e;
            handler.getClass();
            handler.postDelayed(yt8Var.h, 700L);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPreCreated(Activity activity, Bundle bundle) {
        activity.getClass();
        vt8.a(activity, new a(this.this$0));
    }

    @Override // u44, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        activity.getClass();
        yt8 yt8Var = this.this$0;
        int i = yt8Var.a - 1;
        yt8Var.a = i;
        if (i == 0 && yt8Var.c) {
            yt8Var.f.e(u66.ON_STOP);
            yt8Var.d = true;
        }
    }
}
