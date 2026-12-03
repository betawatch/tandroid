// default package

import android.app.Activity;
import android.app.Fragment;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class xt8 extends v44 {
    final /* synthetic */ zt8 this$0;

    /* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
    public static final class a extends v44 {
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
                zt8Var.f.e(w66.ON_START);
                zt8Var.d = false;
            }
        }
    }

    public xt8(zt8 zt8Var) {
        this.this$0 = zt8Var;
    }

    @Override // v44, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
        activity.getClass();
        if (Build.VERSION.SDK_INT < 29) {
            int i = bh9.b;
            Fragment findFragmentByTag = activity.getFragmentManager().findFragmentByTag("androidx.lifecycle.LifecycleDispatcher.report_fragment_tag");
            findFragmentByTag.getClass();
            ((bh9) findFragmentByTag).a = this.this$0.n;
        }
    }

    @Override // v44, android.app.Application.ActivityLifecycleCallbacks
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

    @Override // v44, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        activity.getClass();
        zt8 zt8Var = this.this$0;
        int i = zt8Var.a - 1;
        zt8Var.a = i;
        if (i == 0 && zt8Var.c) {
            zt8Var.f.e(w66.ON_STOP);
            zt8Var.d = true;
        }
    }
}
