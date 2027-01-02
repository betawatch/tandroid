// default package

import android.app.Activity;
import android.view.MotionEvent;
import android.view.View;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class vya extends srf {
    public boolean c0;
    public final /* synthetic */ tza d0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vya(tza tzaVar, Activity activity) {
        super(activity, null);
        this.d0 = tzaVar;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        boolean z;
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            tza tzaVar = this.d0;
            if (tzaVar.n0 != null) {
                View currentView = getCurrentView();
                zj1 zj1Var = tzaVar.n0;
                if (currentView == zj1Var) {
                    boolean H = zj1Var.H(motionEvent.getX() - tzaVar.n0.getX(), motionEvent.getY() - tzaVar.n0.getY());
                    zj1Var.T0 = H;
                    if (H && zj1Var.d1.b.canScrollHorizontally(-1)) {
                        z = true;
                        this.c0 = z;
                    }
                }
            }
            z = false;
            this.c0 = z;
        }
        try {
            boolean dispatchTouchEvent = super.dispatchTouchEvent(motionEvent);
            if (actionMasked != 1 && actionMasked != 3) {
                return dispatchTouchEvent;
            }
            this.c0 = false;
            return dispatchTouchEvent;
        } catch (Throwable th) {
            if (actionMasked == 1 || actionMasked == 3) {
                this.c0 = false;
            }
            throw th;
        }
    }

    @Override // srf, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return !this.c0 && super.onInterceptTouchEvent(motionEvent);
    }

    @Override // srf, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return !this.c0 && B(motionEvent);
    }

    @Override // srf
    public final void u() {
        tza tzaVar = this.d0;
        tzaVar.x0(tzaVar.l0.getCurrentPosition(), true);
        tzaVar.y0(false, 0.0f);
    }

    @Override // srf
    public final void w(boolean z) {
        tza tzaVar = this.d0;
        float positionAnimated = tzaVar.l0.getPositionAnimated();
        tzaVar.y0(!z, positionAnimated);
        if (z) {
            return;
        }
        tzaVar.x0(Math.round(positionAnimated), true);
    }
}
