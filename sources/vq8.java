// default package

import android.app.Activity;
import android.app.Fragment;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class vq8 extends a34 {
    final /* synthetic */ wq8 this$0;

    /* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
    public static final class a extends a34 {
        final /* synthetic */ wq8 this$0;

        public a(wq8 wq8Var) {
            this.this$0 = wq8Var;
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPostResumed(Activity activity) {
            activity.getClass();
            this.this$0.a();
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPostStarted(Activity activity) {
            activity.getClass();
            wq8 wq8Var = this.this$0;
            int i = wq8Var.a + 1;
            wq8Var.a = i;
            if (i == 1 && wq8Var.d) {
                wq8Var.f.e(a46.ON_START);
                wq8Var.d = false;
            }
        }
    }

    public vq8(wq8 wq8Var) {
        this.this$0 = wq8Var;
    }

    @Override // a34, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
        activity.getClass();
        if (Build.VERSION.SDK_INT < 29) {
            int i = ae9.b;
            Fragment findFragmentByTag = activity.getFragmentManager().findFragmentByTag("androidx.lifecycle.LifecycleDispatcher.report_fragment_tag");
            findFragmentByTag.getClass();
            ((ae9) findFragmentByTag).a = this.this$0.n;
        }
    }

    @Override // a34, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        activity.getClass();
        wq8 wq8Var = this.this$0;
        int i = wq8Var.b - 1;
        wq8Var.b = i;
        if (i == 0) {
            Handler handler = wq8Var.e;
            handler.getClass();
            handler.postDelayed(wq8Var.h, 700L);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPreCreated(Activity activity, Bundle bundle) {
        activity.getClass();
        uq8.a(activity, new a(this.this$0));
    }

    @Override // a34, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        activity.getClass();
        wq8 wq8Var = this.this$0;
        int i = wq8Var.a - 1;
        wq8Var.a = i;
        if (i == 0 && wq8Var.c) {
            wq8Var.f.e(a46.ON_STOP);
            wq8Var.d = true;
        }
    }
}
