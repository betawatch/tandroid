// default package

import android.util.DisplayMetrics;
import android.view.GestureDetector;
import android.view.MotionEvent;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class yt4 extends GestureDetector.SimpleOnGestureListener {
    public float a;
    public float b;
    public final /* synthetic */ au4 c;

    public yt4(au4 au4Var) {
        this.c = au4Var;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onDown(MotionEvent motionEvent) {
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        DisplayMetrics displayMetrics;
        float f3;
        au4 au4Var = this.c;
        if (!au4Var.f || au4Var.n) {
            return false;
        }
        a9b a9bVar = au4Var.c.m;
        if ((f / 7.0f) + ((float) a9bVar.i) >= au4Var.getWidth() / 2.0f) {
            displayMetrics = au4Var.getResources().getDisplayMetrics();
            f3 = 2.1474836E9f;
        } else {
            displayMetrics = au4Var.getResources().getDisplayMetrics();
            f3 = -2.1474836E9f;
        }
        a9bVar.i = au4.a(displayMetrics, f3);
        au4Var.d.m.i = au4.b(au4Var.getResources().getDisplayMetrics(), (f2 / 10.0f) + ((float) au4Var.d.m.i));
        au4Var.c.h();
        au4Var.d.h();
        au4Var.h = true;
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        au4 au4Var = this.c;
        int i = au4Var.J;
        if (!au4Var.n) {
            an.r(au4Var.r);
        }
        if (!au4Var.f && (Math.abs(f) >= i || Math.abs(f2) >= i)) {
            this.a = (float) au4Var.c.m.i;
            this.b = (float) au4Var.d.m.i;
            au4Var.f = true;
        }
        if (au4Var.f && !au4Var.n) {
            au4Var.c.m.i = (motionEvent2.getRawX() + this.a) - motionEvent.getRawX();
            au4Var.d.m.i = (motionEvent2.getRawY() + this.b) - motionEvent.getRawY();
            au4Var.c.h();
            au4Var.d.h();
        }
        return au4Var.f;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        au4 au4Var = this.c;
        if (au4Var.n || au4Var.s) {
            return false;
        }
        au4Var.c(true);
        return true;
    }
}
