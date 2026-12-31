// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final class vn4 extends FrameLayout {
    public final /* synthetic */ byte a;
    public final /* synthetic */ do4 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ vn4(do4 do4Var, Activity activity, byte b) {
        super(activity);
        this.a = b;
        this.b = do4Var;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        switch (this.a) {
            case 0:
                super.dispatchDraw(canvas);
                do4 do4Var = this.b;
                d3a d3aVar = do4Var.K;
                if (d3aVar != null && d3aVar.a()) {
                    do4Var.K.setBounds(getLeft(), getTop(), getRight(), getBottom());
                    do4Var.K.draw(canvas);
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
                do4 do4Var = this.b;
                float[] fArr = do4Var.T;
                tn4 tn4Var = do4Var.U;
                boolean z2 = do4Var.d;
                sj8 sj8Var = do4Var.b;
                if (do4Var.O || do4Var.P || do4Var.Q) {
                    return false;
                }
                int actionMasked = motionEvent.getActionMasked();
                if (!z2 && (actionMasked == 0 || actionMasked == 5)) {
                    if (motionEvent.getPointerCount() == 1) {
                        do4Var.S = true;
                        fArr[0] = motionEvent.getX();
                        fArr[1] = motionEvent.getY();
                        pm.i3(tn4Var, 500L);
                    } else {
                        do4Var.S = false;
                        sj8Var.U();
                        pm.r(tn4Var);
                    }
                }
                if (actionMasked == 1 || actionMasked == 3 || actionMasked == 6) {
                    do4Var.S = false;
                    sj8Var.U();
                    pm.r(tn4Var);
                } else if (actionMasked == 2 && sj8Var.D()) {
                    sj8Var.Y(motionEvent.getX());
                }
                if (do4Var.x != null) {
                    MotionEvent obtain = MotionEvent.obtain(motionEvent);
                    obtain.offsetLocation(-do4Var.x.getX(), -do4Var.x.getY());
                    boolean dispatchTouchEvent = do4Var.x.dispatchTouchEvent(obtain);
                    obtain.recycle();
                    if (actionMasked == 1 || actionMasked == 3 || actionMasked == 6) {
                        do4Var.x = null;
                        break;
                    }
                }
                if (z2) {
                    z = false;
                } else {
                    MotionEvent obtain2 = MotionEvent.obtain(motionEvent);
                    obtain2.offsetLocation(motionEvent.getRawX() - motionEvent.getX(), motionEvent.getRawY() - motionEvent.getY());
                    z = do4Var.t.onTouchEvent(obtain2);
                    obtain2.recycle();
                }
                boolean z3 = !do4Var.t.isInProgress() && do4Var.u.B(motionEvent);
                if (!do4Var.P) {
                    if (actionMasked == 1 || actionMasked == 3 || actionMasked == 6) {
                        do4Var.v = false;
                        do4Var.w = false;
                        if (z2) {
                            if (do4Var.h() > do4Var.B / 4.0f) {
                                do4Var.o();
                            } else if (do4Var.k.getAlpha() != 1.0f) {
                                do4Var.k.animate().alpha(1.0f).setDuration(150L).start();
                            }
                        }
                        ata ataVar = do4Var.H;
                        if (!ataVar.f) {
                            ataVar.b = do4Var.F;
                            ataVar.c = true;
                            ataVar.m.i = do4.p(r1, do4Var.B);
                            do4Var.H.h();
                        }
                        ata ataVar2 = do4Var.I;
                        if (!ataVar2.f) {
                            ataVar2.b = do4Var.G;
                            ataVar2.c = true;
                            ataVar2.m.i = do4.e(r1, do4Var.C);
                            do4Var.I.h();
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
                do4 do4Var = this.b;
                imf imfVar = do4Var.J;
                if (imfVar.j) {
                    imfVar.setBounds(getLeft(), getTop(), getRight(), getBottom());
                    imfVar.draw(canvas);
                }
                canvas.save();
                canvas.translate(getLeft(), getTop());
                do4Var.b.t0(canvas, getRight() - getLeft(), getBottom() - getTop());
                canvas.restore();
                break;
            default:
                super.onDraw(canvas);
                break;
        }
    }
}
