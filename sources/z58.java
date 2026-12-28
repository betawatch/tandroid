// default package

import android.view.GestureDetector;
import android.view.MotionEvent;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class z58 extends GestureDetector.SimpleOnGestureListener {
    public float a;
    public boolean b;
    public float c;
    public final /* synthetic */ b68 d;

    public z58(b68 b68Var) {
        this.d = b68Var;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onDown(MotionEvent motionEvent) {
        b68 b68Var = this.d;
        boolean contains = b68Var.e.contains(motionEvent.getX(), motionEvent.getY());
        if (b68Var.f != contains) {
            b68Var.f = contains;
            b68Var.invalidate();
            if (contains) {
                a68 a68Var = b68Var.O;
                this.a = a68Var != null ? a68Var.get() : b68Var.L.c;
                this.b = false;
            }
        }
        return b68Var.f;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        b68 b68Var = this.d;
        if (b68Var.f) {
            if (!this.b) {
                this.c = motionEvent.getY() - motionEvent2.getY();
                this.b = true;
            }
            float f3 = this.a;
            float y = ((motionEvent.getY() - motionEvent2.getY()) - this.c) / b68Var.e.height();
            float f4 = b68Var.K;
            float f5 = b68Var.J;
            float a = trh.a(rh4.z(f4, f5, y, f3), f5, f4);
            a68 a68Var = b68Var.O;
            if (a68Var != null) {
                a68Var.K0(a);
            } else {
                b68Var.L.c = a;
            }
            b68Var.x.f(true, a);
            Runnable runnable = b68Var.M;
            if (runnable != null) {
                runnable.run();
            }
            b68Var.invalidate();
        }
        return b68Var.f;
    }
}
