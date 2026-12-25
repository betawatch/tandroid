// default package

import android.view.GestureDetector;
import android.view.MotionEvent;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class yc8 extends GestureDetector.SimpleOnGestureListener {
    public float a;
    public boolean b;
    public float c;
    public final /* synthetic */ ad8 d;

    public yc8(ad8 ad8Var) {
        this.d = ad8Var;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onDown(MotionEvent motionEvent) {
        ad8 ad8Var = this.d;
        boolean contains = ad8Var.e.contains(motionEvent.getX(), motionEvent.getY());
        if (ad8Var.f != contains) {
            ad8Var.f = contains;
            ad8Var.invalidate();
            if (contains) {
                zc8 zc8Var = ad8Var.O;
                this.a = zc8Var != null ? zc8Var.get() : ad8Var.L.c;
                this.b = false;
            }
        }
        return ad8Var.f;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        ad8 ad8Var = this.d;
        if (ad8Var.f) {
            if (!this.b) {
                this.c = motionEvent.getY() - motionEvent2.getY();
                this.b = true;
            }
            float f3 = this.a;
            float y = ((motionEvent.getY() - motionEvent2.getY()) - this.c) / ad8Var.e.height();
            float f4 = ad8Var.K;
            float f5 = ad8Var.J;
            float a = igf.a(pl4.z(f4, f5, y, f3), f5, f4);
            zc8 zc8Var = ad8Var.O;
            if (zc8Var != null) {
                zc8Var.J1(a);
            } else {
                ad8Var.L.c = a;
            }
            ad8Var.x.f(true, a);
            Runnable runnable = ad8Var.M;
            if (runnable != null) {
                runnable.run();
            }
            ad8Var.invalidate();
        }
        return ad8Var.f;
    }
}
