// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final class wo4 extends FrameLayout {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ep4 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ wo4(ep4 ep4Var, Activity activity, byte b) {
        super(activity);
        this.a = b;
        this.b = ep4Var;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        switch (this.a) {
            case 0:
                super.dispatchDraw(canvas);
                ep4 ep4Var = this.b;
                t6a t6aVar = ep4Var.J;
                if (t6aVar != null && t6aVar.a()) {
                    ep4Var.J.setBounds(getLeft(), getTop(), getRight(), getBottom());
                    ep4Var.J.draw(canvas);
                    break;
                }
                break;
            default:
                super.dispatchDraw(canvas);
                break;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:36:0x009b, code lost:
    
        if (r3 == false) goto L39;
     */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        boolean z;
        switch (this.a) {
            case 1:
                ep4 ep4Var = this.b;
                float[] fArr = ep4Var.S;
                uo4 uo4Var = ep4Var.T;
                boolean z2 = ep4Var.d;
                am8 am8Var = ep4Var.b;
                if (ep4Var.N || ep4Var.O || ep4Var.P) {
                    return false;
                }
                int actionMasked = motionEvent.getActionMasked();
                if (!z2 && (actionMasked == 0 || actionMasked == 5)) {
                    if (motionEvent.getPointerCount() == 1) {
                        ep4Var.R = true;
                        fArr[0] = motionEvent.getX();
                        fArr[1] = motionEvent.getY();
                        am.g3(uo4Var, 500L);
                    } else {
                        ep4Var.R = false;
                        am8Var.W();
                        am.r(uo4Var);
                    }
                }
                if (actionMasked == 1 || actionMasked == 3 || actionMasked == 6) {
                    ep4Var.R = false;
                    am8Var.W();
                    am.r(uo4Var);
                } else if (actionMasked == 2 && am8Var.I()) {
                    am8Var.Y(motionEvent.getX());
                }
                if (ep4Var.w != null) {
                    MotionEvent obtain = MotionEvent.obtain(motionEvent);
                    obtain.offsetLocation(-ep4Var.w.getX(), -ep4Var.w.getY());
                    boolean dispatchTouchEvent = ep4Var.w.dispatchTouchEvent(obtain);
                    obtain.recycle();
                    if (actionMasked == 1 || actionMasked == 3 || actionMasked == 6) {
                        ep4Var.w = null;
                        break;
                    }
                }
                if (z2) {
                    z = false;
                } else {
                    MotionEvent obtain2 = MotionEvent.obtain(motionEvent);
                    obtain2.offsetLocation(motionEvent.getRawX() - motionEvent.getX(), motionEvent.getRawY() - motionEvent.getY());
                    z = ep4Var.s.onTouchEvent(obtain2);
                    obtain2.recycle();
                }
                boolean z3 = !ep4Var.s.isInProgress() && ep4Var.t.U(motionEvent);
                if (!ep4Var.O) {
                    if (actionMasked == 1 || actionMasked == 3 || actionMasked == 6) {
                        ep4Var.u = false;
                        ep4Var.v = false;
                        if (z2) {
                            if (ep4Var.h() > ep4Var.A / 4.0f) {
                                ep4Var.o();
                            } else if (ep4Var.j.getAlpha() != 1.0f) {
                                ep4Var.j.animate().alpha(1.0f).setDuration(150L).start();
                            }
                        }
                        zxa zxaVar = ep4Var.G;
                        if (!zxaVar.f) {
                            zxaVar.b = ep4Var.E;
                            zxaVar.c = true;
                            zxaVar.m.i = ep4.p(r1, ep4Var.A);
                            ep4Var.G.h();
                        }
                        zxa zxaVar2 = ep4Var.H;
                        if (!zxaVar2.f) {
                            zxaVar2.b = ep4Var.F;
                            zxaVar2.c = true;
                            zxaVar2.m.i = ep4.e(r1, ep4Var.B);
                            ep4Var.H.h();
                        }
                    }
                    if (!z && !z3) {
                        return false;
                    }
                }
                return true;
            default:
                return super.dispatchTouchEvent(motionEvent);
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        switch (this.a) {
            case 0:
                ep4 ep4Var = this.b;
                zmc zmcVar = ep4Var.I;
                if (zmcVar.j) {
                    zmcVar.setBounds(getLeft(), getTop(), getRight(), getBottom());
                    zmcVar.draw(canvas);
                }
                canvas.save();
                canvas.translate(getLeft(), getTop());
                ep4Var.b.E0(canvas, getRight() - getLeft(), getBottom() - getTop());
                canvas.restore();
                break;
            default:
                super.onDraw(canvas);
                break;
        }
    }
}
