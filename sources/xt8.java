// default package

import android.app.Activity;
import android.app.Fragment;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class xt8 extends u44 {
    final /* synthetic */ zt8 this$0;

    /* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
    public static final class a extends u44 {
        final /* synthetic */ zt8 this$0;

        public a(zt8 zt8Var) {
            this.this$0 = zt8Var;
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPostResumed(Activity activity) {
            activity.getClass();
            this.this$0.a();
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPostStarted(Activity activity) {
            activity.getClass();
            zt8 zt8Var = this.this$0;
            int i = zt8Var.a + 1;
            zt8Var.a = i;
            if (i == 1 && zt8Var.d) {
                zt8Var.f.e(v66.ON_START);
                zt8Var.d = false;
            }
        }
    }

    public xt8(zt8 zt8Var) {
        this.this$0 = zt8Var;
    }

    @Override // u44, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
        activity.getClass();
        if (Build.VERSION.SDK_INT < 29) {
            int i = bh9.b;
            Fragment findFragmentByTag = activity.getFragmentManager().findFragmentByTag("androidx.lifecycle.LifecycleDispatcher.report_fragment_tag");
            findFragmentByTag.getClass();
            ((bh9) findFragmentByTag).a = this.this$0.n;
        }
    }

    @Override // u44, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        activity.getClass();
        zt8 zt8Var = this.this$0;
        int i = zt8Var.b - 1;
        zt8Var.b = i;
        if (i == 0) {
            Handler handler = zt8Var.e;
            handler.getClass();
            handler.postDelayed(zt8Var.h, 700L);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPreCreated(Activity activity, Bundle bundle) {
        activity.getClass();
        wt8.a(activity, new a(this.this$0));
    }

    @Override // u44, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        activity.getClass();
        zt8 zt8Var = this.this$0;
        int i = zt8Var.a - 1;
        zt8Var.a = i;
        if (i == 0 && zt8Var.c) {
            zt8Var.f.e(v66.ON_STOP);
            zt8Var.d = true;
        }
    }
}
