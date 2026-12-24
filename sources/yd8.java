// default package

import android.view.GestureDetector;
import android.view.MotionEvent;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class yd8 extends GestureDetector.SimpleOnGestureListener {
    public float a;
    public boolean b;
    public float c;
    public final /* synthetic */ ae8 d;

    public yd8(ae8 ae8Var) {
        this.d = ae8Var;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onDown(MotionEvent motionEvent) {
        ae8 ae8Var = this.d;
        boolean contains = ae8Var.e.contains(motionEvent.getX(), motionEvent.getY());
        if (ae8Var.f != contains) {
            ae8Var.f = contains;
            ae8Var.invalidate();
            if (contains) {
                zd8 zd8Var = ae8Var.O;
                this.a = zd8Var != null ? zd8Var.get() : ae8Var.L.c;
                this.b = false;
            }
        }
        return ae8Var.f;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        ae8 ae8Var = this.d;
        if (ae8Var.f) {
            if (!this.b) {
                this.c = motionEvent.getY() - motionEvent2.getY();
                this.b = true;
            }
            float f3 = this.a;
            float y = ((motionEvent.getY() - motionEvent2.getY()) - this.c) / ae8Var.e.height();
            float f4 = ae8Var.K;
            float f5 = ae8Var.J;
            float a = qhf.a(rl4.z(f4, f5, y, f3), f5, f4);
            zd8 zd8Var = ae8Var.O;
            if (zd8Var != null) {
                zd8Var.K1(a);
            } else {
                ae8Var.L.c = a;
            }
            ae8Var.x.f(true, a);
            Runnable runnable = ae8Var.M;
            if (runnable != null) {
                runnable.run();
            }
            ae8Var.invalidate();
        }
        return ae8Var.f;
    }
}
