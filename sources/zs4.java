// default package

import android.util.DisplayMetrics;
import android.view.GestureDetector;
import android.view.MotionEvent;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class zs4 extends GestureDetector.SimpleOnGestureListener {
    public float a;
    public float b;
    public final /* synthetic */ bt4 c;

    public zs4(bt4 bt4Var) {
        this.c = bt4Var;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onDown(MotionEvent motionEvent) {
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        DisplayMetrics displayMetrics;
        float f3;
        bt4 bt4Var = this.c;
        if (!bt4Var.f || bt4Var.n) {
            return false;
        }
        k7b k7bVar = bt4Var.c.m;
        if ((f / 7.0f) + ((float) k7bVar.i) >= bt4Var.getWidth() / 2.0f) {
            displayMetrics = bt4Var.getResources().getDisplayMetrics();
            f3 = 2.1474836E9f;
        } else {
            displayMetrics = bt4Var.getResources().getDisplayMetrics();
            f3 = -2.1474836E9f;
        }
        k7bVar.i = bt4.a(displayMetrics, f3);
        bt4Var.d.m.i = bt4.b(bt4Var.getResources().getDisplayMetrics(), (f2 / 10.0f) + ((float) bt4Var.d.m.i));
        bt4Var.c.h();
        bt4Var.d.h();
        bt4Var.h = true;
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        bt4 bt4Var = this.c;
        int i = bt4Var.J;
        if (!bt4Var.n) {
            cm.r(bt4Var.r);
        }
        if (!bt4Var.f && (Math.abs(f) >= i || Math.abs(f2) >= i)) {
            this.a = (float) bt4Var.c.m.i;
            this.b = (float) bt4Var.d.m.i;
            bt4Var.f = true;
        }
        if (bt4Var.f && !bt4Var.n) {
            bt4Var.c.m.i = (motionEvent2.getRawX() + this.a) - motionEvent.getRawX();
            bt4Var.d.m.i = (motionEvent2.getRawY() + this.b) - motionEvent.getRawY();
            bt4Var.c.h();
            bt4Var.d.h();
        }
        return bt4Var.f;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        bt4 bt4Var = this.c;
        if (bt4Var.n || bt4Var.s) {
            return false;
        }
        bt4Var.c(true);
        return true;
    }
}
