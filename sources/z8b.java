// default package

import android.app.Activity;
import android.view.MotionEvent;
import android.view.View;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class z8b extends tff {
    public boolean c0;
    public final /* synthetic */ z9b d0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z8b(z9b z9bVar, Activity activity) {
        super(activity, null);
        this.d0 = z9bVar;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        boolean z;
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            z9b z9bVar = this.d0;
            if (z9bVar.n0 != null) {
                View currentView = getCurrentView();
                yk1 yk1Var = z9bVar.n0;
                if (currentView == yk1Var) {
                    boolean H = yk1Var.H(motionEvent.getX() - z9bVar.n0.getX(), motionEvent.getY() - z9bVar.n0.getY());
                    yk1Var.T0 = H;
                    if (H && yk1Var.d1.b.canScrollHorizontally(-1)) {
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

    @Override // tff, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return !this.c0 && super.onInterceptTouchEvent(motionEvent);
    }

    @Override // tff, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return !this.c0 && B(motionEvent);
    }

    @Override // tff
    public final void u() {
        z9b z9bVar = this.d0;
        z9bVar.x0(z9bVar.l0.getCurrentPosition(), true);
        z9bVar.y0(false, 0.0f);
    }

    @Override // tff
    public final void w(boolean z) {
        z9b z9bVar = this.d0;
        float positionAnimated = z9bVar.l0.getPositionAnimated();
        z9bVar.y0(!z, positionAnimated);
        if (z) {
            return;
        }
        z9bVar.x0(Math.round(positionAnimated), true);
    }
}
