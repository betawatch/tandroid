// default package

import android.util.DisplayMetrics;
import android.view.GestureDetector;
import android.view.MotionEvent;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class vl4 extends GestureDetector.SimpleOnGestureListener {
    public float a;
    public float b;
    public final /* synthetic */ xl4 c;

    public vl4(xl4 xl4Var) {
        this.c = xl4Var;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onDown(MotionEvent motionEvent) {
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        DisplayMetrics displayMetrics;
        float f3;
        xl4 xl4Var = this.c;
        if (!xl4Var.f || xl4Var.n) {
            return false;
        }
        foa foaVar = xl4Var.c.m;
        if ((f / 7.0f) + ((float) foaVar.i) >= xl4Var.getWidth() / 2.0f) {
            displayMetrics = xl4Var.getResources().getDisplayMetrics();
            f3 = 2.1474836E9f;
        } else {
            displayMetrics = xl4Var.getResources().getDisplayMetrics();
            f3 = -2.1474836E9f;
        }
        foaVar.i = xl4.a(displayMetrics, f3);
        xl4Var.d.m.i = xl4.b(xl4Var.getResources().getDisplayMetrics(), (f2 / 10.0f) + ((float) xl4Var.d.m.i));
        xl4Var.c.h();
        xl4Var.d.h();
        xl4Var.h = true;
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        xl4 xl4Var = this.c;
        int i = xl4Var.J;
        if (!xl4Var.n) {
            pm.r(xl4Var.r);
        }
        if (!xl4Var.f && (Math.abs(f) >= i || Math.abs(f2) >= i)) {
            this.a = (float) xl4Var.c.m.i;
            this.b = (float) xl4Var.d.m.i;
            xl4Var.f = true;
        }
        if (xl4Var.f && !xl4Var.n) {
            xl4Var.c.m.i = (motionEvent2.getRawX() + this.a) - motionEvent.getRawX();
            xl4Var.d.m.i = (motionEvent2.getRawY() + this.b) - motionEvent.getRawY();
            xl4Var.c.h();
            xl4Var.d.h();
        }
        return xl4Var.f;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        xl4 xl4Var = this.c;
        if (xl4Var.n || xl4Var.s) {
            return false;
        }
        xl4Var.c(true);
        return true;
    }
}
