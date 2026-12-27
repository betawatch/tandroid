// default package

import android.util.DisplayMetrics;
import android.view.GestureDetector;
import android.view.MotionEvent;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class xt4 extends GestureDetector.SimpleOnGestureListener {
    public float a;
    public float b;
    public final /* synthetic */ zt4 c;

    public xt4(zt4 zt4Var) {
        this.c = zt4Var;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onDown(MotionEvent motionEvent) {
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        DisplayMetrics displayMetrics;
        float f3;
        zt4 zt4Var = this.c;
        if (!zt4Var.f || zt4Var.n) {
            return false;
        }
        b8b b8bVar = zt4Var.c.m;
        if ((f / 7.0f) + ((float) b8bVar.i) >= zt4Var.getWidth() / 2.0f) {
            displayMetrics = zt4Var.getResources().getDisplayMetrics();
            f3 = 2.1474836E9f;
        } else {
            displayMetrics = zt4Var.getResources().getDisplayMetrics();
            f3 = -2.1474836E9f;
        }
        b8bVar.i = zt4.a(displayMetrics, f3);
        zt4Var.d.m.i = zt4.b(zt4Var.getResources().getDisplayMetrics(), (f2 / 10.0f) + ((float) zt4Var.d.m.i));
        zt4Var.c.h();
        zt4Var.d.h();
        zt4Var.h = true;
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        zt4 zt4Var = this.c;
        int i = zt4Var.J;
        if (!zt4Var.n) {
            an.r(zt4Var.r);
        }
        if (!zt4Var.f && (Math.abs(f) >= i || Math.abs(f2) >= i)) {
            this.a = (float) zt4Var.c.m.i;
            this.b = (float) zt4Var.d.m.i;
            zt4Var.f = true;
        }
        if (zt4Var.f && !zt4Var.n) {
            zt4Var.c.m.i = (motionEvent2.getRawX() + this.a) - motionEvent.getRawX();
            zt4Var.d.m.i = (motionEvent2.getRawY() + this.b) - motionEvent.getRawY();
            zt4Var.c.h();
            zt4Var.d.h();
        }
        return zt4Var.f;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        zt4 zt4Var = this.c;
        if (zt4Var.n || zt4Var.s) {
            return false;
        }
        zt4Var.c(true);
        return true;
    }
}
