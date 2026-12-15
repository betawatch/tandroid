// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.widget.HorizontalScrollView;
import android.widget.LinearLayout;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public abstract class w3a extends HorizontalScrollView {
    public boolean a;
    public LinearLayout b;
    public ValueAnimator c;
    public boolean d;
    public int e;
    public ValueAnimator f;

    public w3a(Context context) {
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
            ofFloat.addUpdateListener(new b29(this, (byte) 22));
            this.f.setInterpolator(f73.h);
            this.f.setDuration(250L);
            this.f.addListener(new w09((Object) this, (byte) 11));
            this.f.start();
        }
    }

    public final void b(int i, int i2) {
        int measuredWidth;
        if (getChildCount() > 0) {
            int M = bm.M(50.0f);
            if (i < getScrollX() + M) {
                measuredWidth = i - M;
            } else {
                if (i2 <= (getMeasuredWidth() - M) + getScrollX()) {
                    return;
                } else {
                    measuredWidth = (i2 - getMeasuredWidth()) + M;
                }
            }
            a(c4f.b(measuredWidth, 0, getChildAt(0).getMeasuredWidth() - getMeasuredWidth()));
        }
    }

    public final void c() {
        qm qmVar;
        hm hmVar;
        ab9 ab9Var;
        ValueAnimator valueAnimator;
        int childCount = this.b.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = this.b.getChildAt(i);
            if (childAt instanceof s14) {
                s14 s14Var = (s14) childAt;
                boolean z = childAt.getRight() - getScrollX() > 0 && childAt.getLeft() - getScrollX() < getMeasuredWidth();
                boolean z2 = this.d && ((valueAnimator = this.c) == null || !valueAnimator.isRunning());
                if (!s14Var.E && z && (ab9Var = s14Var.e) != null && !ab9Var.l0 && !z2) {
                    s14Var.e.P(true, 0.0f);
                    s14Var.e.start();
                }
                if (s14Var.E != z) {
                    s14Var.E = z;
                    if (z) {
                        s14Var.invalidate();
                        tt8 tt8Var = s14Var.f;
                        if (tt8Var != null) {
                            tt8Var.invalidate();
                        }
                        tt8 tt8Var2 = s14Var.f;
                        if (tt8Var2 != null && (qmVar = s14Var.x) != null && (hmVar = qmVar.k) != null) {
                            tt8Var2.setImageReceiver(hmVar);
                        }
                        mf0 mf0Var = s14Var.d;
                        if (mf0Var != null) {
                            mf0Var.invalidate();
                        }
                    } else {
                        s14Var.b();
                    }
                    s14Var.c();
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
