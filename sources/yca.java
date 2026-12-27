// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.widget.HorizontalScrollView;
import android.widget.LinearLayout;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public abstract class yca extends HorizontalScrollView {
    public boolean a;
    public LinearLayout b;
    public ValueAnimator c;
    public boolean d;
    public int e;
    public ValueAnimator f;

    public yca(Context context) {
        super(context);
        this.e = -1;
    }

    public final void a(int i) {
        if (this.e != i) {
            this.e = i;
            ValueAnimator valueAnimator = this.f;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            if (getScrollX() == i) {
                return;
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(getScrollX(), i);
            this.f = ofFloat;
            ofFloat.addUpdateListener(new d79(this, (byte) 25));
            this.f.setInterpolator(d93.h);
            this.f.setDuration(250L);
            this.f.addListener(new e59((Object) this, (byte) 14));
            this.f.start();
        }
    }

    public final void b(int i, int i2) {
        int measuredWidth;
        if (getChildCount() > 0) {
            int M = an.M(50.0f);
            if (i < getScrollX() + M) {
                measuredWidth = i - M;
            } else {
                if (i2 <= (getMeasuredWidth() - M) + getScrollX()) {
                    return;
                } else {
                    measuredWidth = (i2 - getMeasuredWidth()) + M;
                }
            }
            a(x0h.b(measuredWidth, 0, getChildAt(0).getMeasuredWidth() - getMeasuredWidth()));
        }
    }

    public final void c() {
        pn pnVar;
        gn gnVar;
        qj9 qj9Var;
        ValueAnimator valueAnimator;
        int childCount = this.b.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = this.b.getChildAt(i);
            if (childAt instanceof r54) {
                r54 r54Var = (r54) childAt;
                boolean z = childAt.getRight() - getScrollX() > 0 && childAt.getLeft() - getScrollX() < getMeasuredWidth();
                boolean z2 = this.d && ((valueAnimator = this.c) == null || !valueAnimator.isRunning());
                if (!r54Var.H && z && (qj9Var = r54Var.e) != null && !qj9Var.m0 && !z2) {
                    r54Var.e.P(true, 0.0f);
                    r54Var.e.start();
                }
                if (r54Var.H != z) {
                    r54Var.H = z;
                    if (z) {
                        r54Var.invalidate();
                        b29 b29Var = r54Var.f;
                        if (b29Var != null) {
                            b29Var.invalidate();
                        }
                        b29 b29Var2 = r54Var.f;
                        if (b29Var2 != null && (pnVar = r54Var.x) != null && (gnVar = pnVar.k) != null) {
                            b29Var2.setImageReceiver(gnVar);
                        }
                        vg0 vg0Var = r54Var.d;
                        if (vg0Var != null) {
                            vg0Var.invalidate();
                        }
                    } else {
                        r54Var.b();
                    }
                    r54Var.c();
                }
            }
        }
    }

    @Override // android.widget.HorizontalScrollView, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        c();
    }

    @Override // android.view.View
    public final void onScrollChanged(int i, int i2, int i3, int i4) {
        super.onScrollChanged(i, i2, i3, i4);
        if ((Math.abs(i2 - i4) < 2 || i2 >= getMeasuredHeight() || i2 == 0) && !this.a) {
            requestDisallowInterceptTouchEvent(false);
        }
        c();
    }

    @Override // android.widget.HorizontalScrollView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() != 0 && motionEvent.getAction() != 1) {
            motionEvent.getAction();
        }
        return super.onTouchEvent(motionEvent);
    }
}
