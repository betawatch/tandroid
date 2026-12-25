// default package

import android.app.Activity;
import android.app.Fragment;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class v49 extends q94 {
    final /* synthetic */ w49 this$0;

    /* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
    public static final class a extends q94 {
        final /* synthetic */ w49 this$0;

        public a(w49 w49Var) {
            this.this$0 = w49Var;
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPostResumed(Activity activity) {
            activity.getClass();
            this.this$0.a();
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPostStarted(Activity activity) {
            activity.getClass();
            w49 w49Var = this.this$0;
            int i = w49Var.a + 1;
            w49Var.a = i;
            if (i == 1 && w49Var.d) {
                w49Var.f.e(ag6.ON_START);
                w49Var.d = false;
            }
        }
    }

    public v49(w49 w49Var) {
        this.this$0 = w49Var;
    }

    @Override // q94, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
        activity.getClass();
        if (Build.VERSION.SDK_INT < 29) {
            int i = js9.b;
            Fragment findFragmentByTag = activity.getFragmentManager().findFragmentByTag("androidx.lifecycle.LifecycleDispatcher.report_fragment_tag");
            findFragmentByTag.getClass();
            ((js9) findFragmentByTag).a = this.this$0.n;
        }
    }

    @Override // q94, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        activity.getClass();
        w49 w49Var = this.this$0;
        int i = w49Var.b - 1;
        w49Var.b = i;
        if (i == 0) {
            Handler handler = w49Var.e;
            handler.getClass();
            handler.postDelayed(w49Var.h, 700L);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPreCreated(Activity activity, Bundle bundle) {
        activity.getClass();
        u49.a(activity, new a(this.this$0));
    }

    @Override // q94, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        activity.getClass();
        w49 w49Var = this.this$0;
        int i = w49Var.a - 1;
        w49Var.a = i;
        if (i == 0 && w49Var.c) {
            w49Var.f.e(ag6.ON_STOP);
            w49Var.d = true;
        }
    }
}
