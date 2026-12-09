// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final class yo4 extends FrameLayout {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gp4 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ yo4(gp4 gp4Var, Activity activity, byte b) {
        super(activity);
        this.a = b;
        this.b = gp4Var;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        switch (this.a) {
            case 0:
                super.dispatchDraw(canvas);
                gp4 gp4Var = this.b;
                z6a z6aVar = gp4Var.J;
                if (z6aVar != null && z6aVar.a()) {
                    gp4Var.J.setBounds(getLeft(), getTop(), getRight(), getBottom());
                    gp4Var.J.draw(canvas);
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
                gp4 gp4Var = this.b;
                float[] fArr = gp4Var.S;
                wo4 wo4Var = gp4Var.T;
                boolean z2 = gp4Var.d;
                km8 km8Var = gp4Var.b;
                if (gp4Var.N || gp4Var.O || gp4Var.P) {
                    return false;
                }
                int actionMasked = motionEvent.getActionMasked();
                if (!z2 && (actionMasked == 0 || actionMasked == 5)) {
                    if (motionEvent.getPointerCount() == 1) {
                        gp4Var.R = true;
                        fArr[0] = motionEvent.getX();
                        fArr[1] = motionEvent.getY();
                        bm.g3(wo4Var, 500L);
                    } else {
                        gp4Var.R = false;
                        km8Var.Y();
                        bm.r(wo4Var);
                    }
                }
                if (actionMasked == 1 || actionMasked == 3 || actionMasked == 6) {
                    gp4Var.R = false;
                    km8Var.Y();
                    bm.r(wo4Var);
                } else if (actionMasked == 2 && km8Var.K()) {
                    km8Var.a0(motionEvent.getX());
                }
                if (gp4Var.w != null) {
                    MotionEvent obtain = MotionEvent.obtain(motionEvent);
                    obtain.offsetLocation(-gp4Var.w.getX(), -gp4Var.w.getY());
                    boolean dispatchTouchEvent = gp4Var.w.dispatchTouchEvent(obtain);
                    obtain.recycle();
                    if (actionMasked == 1 || actionMasked == 3 || actionMasked == 6) {
                        gp4Var.w = null;
                        break;
                    }
                }
                if (z2) {
                    z = false;
                } else {
                    MotionEvent obtain2 = MotionEvent.obtain(motionEvent);
                    obtain2.offsetLocation(motionEvent.getRawX() - motionEvent.getX(), motionEvent.getRawY() - motionEvent.getY());
                    z = gp4Var.s.onTouchEvent(obtain2);
                    obtain2.recycle();
                }
                boolean z3 = !gp4Var.s.isInProgress() && gp4Var.t.I(motionEvent);
                if (!gp4Var.O) {
                    if (actionMasked == 1 || actionMasked == 3 || actionMasked == 6) {
                        gp4Var.u = false;
                        gp4Var.v = false;
                        if (z2) {
                            if (gp4Var.h() > gp4Var.A / 4.0f) {
                                gp4Var.o();
                            } else if (gp4Var.j.getAlpha() != 1.0f) {
                                gp4Var.j.animate().alpha(1.0f).setDuration(150L).start();
                            }
                        }
                        fya fyaVar = gp4Var.G;
                        if (!fyaVar.f) {
                            fyaVar.b = gp4Var.E;
                            fyaVar.c = true;
                            fyaVar.m.i = gp4.p(r1, gp4Var.A);
                            gp4Var.G.h();
                        }
                        fya fyaVar2 = gp4Var.H;
                        if (!fyaVar2.f) {
                            fyaVar2.b = gp4Var.F;
                            fyaVar2.c = true;
                            fyaVar2.m.i = gp4.e(r1, gp4Var.B);
                            gp4Var.H.h();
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
                gp4 gp4Var = this.b;
                knc kncVar = gp4Var.I;
                if (kncVar.j) {
                    kncVar.setBounds(getLeft(), getTop(), getRight(), getBottom());
                    kncVar.draw(canvas);
                }
                canvas.save();
                canvas.translate(getLeft(), getTop());
                gp4Var.b.D0(canvas, getRight() - getLeft(), getBottom() - getTop());
                canvas.restore();
                break;
            default:
                super.onDraw(canvas);
                break;
        }
    }
}
