// default package

import android.animation.ValueAnimator;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.PathInterpolator;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class wn3 extends GestureDetector.SimpleOnGestureListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ View b;

    public /* synthetic */ wn3(View view, byte b) {
        this.a = b;
        this.b = view;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
    public final boolean onDoubleTap(MotionEvent motionEvent) {
        switch (this.a) {
            case 2:
                owb owbVar = (owb) this.b;
                int i = owbVar.d6;
                boolean z = false;
                if (owbVar.Sd == 2 && iw6.d0(i).S() != null) {
                    boolean I5 = owbVar.getMessageObject().I5(ga9.b(iw6.d0(i).S()), false);
                    owbVar.z3(owbVar.getMessageObject(), null, false, false, false, false);
                    owbVar.requestLayout();
                    ca9.b(false);
                    z = true;
                    if (I5) {
                        pwb pwbVar = owbVar.Td;
                        ca9.d(pwbVar.x, null, pwbVar.n[1], null, motionEvent.getX(), motionEvent.getY(), ga9.b(iw6.d0(i).S()), owbVar.d6, 0);
                        ca9.f();
                    }
                    owbVar.getViewTreeObserver().addOnPreDrawListener(new gb(this, (byte) 11));
                }
                return z;
            default:
                return super.onDoubleTap(motionEvent);
        }
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onDown(MotionEvent motionEvent) {
        switch (this.a) {
            case 0:
                xn3 xn3Var = (xn3) this.b;
                xn3Var.n = true;
                xn3Var.a();
                return true;
            case 1:
                return true;
            default:
                return super.onDown(motionEvent);
        }
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        switch (this.a) {
            case 0:
                rv4 rv4Var = ((xn3) this.b).a;
                rv4Var.d -= f * 0.5f;
                rv4Var.i -= f2 * 0.05f;
                return true;
            default:
                return super.onScroll(motionEvent, motionEvent2, f, f2);
        }
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        byte b = this.a;
        View view = this.b;
        switch (b) {
            case 0:
                xn3 xn3Var = (xn3) view;
                rv4 rv4Var = xn3Var.a;
                if (Math.abs(rv4Var.d) <= 10.0f) {
                    float max = Math.max(1.0f, xn3Var.getWidth() / 2.0f);
                    float x = ((max - motionEvent.getX()) * ((((float) Math.random()) * 30.0f) + 40.0f)) / max;
                    float y = ((max - motionEvent.getY()) * ((((float) Math.random()) * 30.0f) + 40.0f)) / max;
                    xn3Var.a();
                    float f = rv4Var.d;
                    float f2 = rv4Var.i;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    xn3Var.d = ofFloat;
                    ofFloat.setDuration(220L);
                    xn3Var.d.setInterpolator(new PathInterpolator(0.23f, 1.0f, 0.32f, 1.0f));
                    xn3Var.d.addUpdateListener(new im(this, f, x, f2, y, (byte) 3));
                    xn3Var.d.addListener(new fi2(this, (byte) 13));
                    xn3Var.d.start();
                    break;
                }
                break;
            case 1:
                c57 c57Var = ((b57) view).e;
                if (!c57Var.c.getBounds().contains((int) motionEvent.getX(), (int) motionEvent.getY()) && (c57Var.f.getLeft() >= motionEvent.getX() || motionEvent.getX() >= c57Var.f.getRight() || c57Var.f.getTop() >= motionEvent.getY() || motionEvent.getY() >= c57Var.f.getBottom())) {
                    c57Var.e(false);
                }
                break;
        }
        return super.onSingleTapUp(motionEvent);
    }
}
