// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public class vge extends FrameLayout {
    public ValueAnimator a;
    public float b;
    public boolean c;
    public Boolean d;
    public final /* synthetic */ xge e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vge(xge xgeVar, Context context) {
        super(context);
        this.e = xgeVar;
        this.c = false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        canvas.save();
        canvas.clipRect(0, getPaddingTop(), getMeasuredWidth(), getMeasuredHeight());
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float f;
        canvas.save();
        xge xgeVar = this.e;
        Drawable drawable = xgeVar.p1;
        RectF rectF = xgeVar.v1;
        int M = an.M(6.0f) + (xgeVar.w1 - xgeVar.u0);
        int M2 = (xgeVar.w1 - xgeVar.u0) - an.M(13.0f);
        int M3 = an.M(50.0f) + getMeasuredHeight();
        int i = xgeVar.u0;
        int i2 = an.m;
        int i3 = M2 + i2;
        int i4 = M + i2;
        int i5 = (M3 + i) - i2;
        float translationY = getTranslationY() + i + i3;
        int i6 = an.m;
        if (translationY < (i6 << 1)) {
            int min = (int) Math.min(i6, ((r8 - i3) - xgeVar.u0) - getTranslationY());
            i3 -= min;
            i5 += min;
            f = 1.0f - Math.min(1.0f, (min << 1) / an.m);
        } else {
            f = 1.0f;
        }
        float translationY2 = getTranslationY() + xgeVar.u0 + i3;
        float f2 = an.m;
        int min2 = translationY2 < f2 ? (int) Math.min(f2, ((r7 - i3) - xgeVar.u0) - getTranslationY()) : 0;
        drawable.setBounds(0, i3, getMeasuredWidth(), i5);
        drawable.draw(canvas);
        if (!xgeVar.L1) {
            if (f != 1.0f) {
                ord.q0.setColor(xgeVar.y1);
                rectF.set(xgeVar.v0, xgeVar.u0 + i3, getMeasuredWidth() - xgeVar.v0, an.M(24.0f) + xgeVar.u0 + i3);
                canvas.drawRoundRect(rectF, an.M(12.0f) * f, an.M(12.0f) * f, ord.q0);
            }
            int M4 = an.M(36.0f);
            rectF.set((getMeasuredWidth() - M4) / 2, i4, (getMeasuredWidth() + M4) / 2, an.M(4.0f) + i4);
            ord.q0.setColor(ord.v0(null, xgeVar.B1, false));
            canvas.drawRoundRect(rectF, an.M(2.0f), an.M(2.0f), ord.q0);
        }
        if (min2 > 0) {
            ord.q0.setColor(xgeVar.y1);
        }
        boolean z = min2 > an.m / 2;
        Boolean bool = this.d;
        if (bool == null || bool.booleanValue() != z) {
            boolean z2 = an.B(ord.u0(ord.b5, xgeVar.K0)) > 0.721f;
            boolean z3 = an.B(ord.s(ord.u0(ord.m8, xgeVar.K0), 855638016)) > 0.721f;
            this.d = Boolean.valueOf(z);
            if (!z) {
                z2 = z3;
            }
            an.s3(xgeVar.getWindow(), z2);
        }
        canvas.restore();
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            float y = motionEvent.getY();
            xge xgeVar = this.e;
            if (y < xgeVar.w1) {
                xgeVar.dismiss();
                return true;
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.e.H0();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int M;
        int size = View.MeasureSpec.getSize(i2);
        this.c = true;
        xge xgeVar = this.e;
        tda tdaVar = xgeVar.m1;
        int i3 = xgeVar.v0;
        setPadding(i3, an.m, i3, 0);
        this.c = false;
        int paddingTop = size - getPaddingTop();
        if (xgeVar.d) {
            M = an.M(8.0f);
            xgeVar.o0(false);
            int i4 = xgeVar.w1;
            if (i4 != 0) {
                float f = i4;
                this.b = f;
                setTranslationY(f);
                ValueAnimator valueAnimator = this.a;
                if (valueAnimator != null) {
                    valueAnimator.removeAllListeners();
                    this.a.cancel();
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(this.b, 0.0f);
                this.a = ofFloat;
                ofFloat.addUpdateListener(new yrb(this, (byte) 21));
                this.a.setDuration(250L);
                this.a.setInterpolator(kb.w);
                this.a.addListener(new wcb(this, (byte) 25));
                this.a.start();
            } else if (this.a != null) {
                setTranslationY(this.b);
            }
        } else {
            M = (paddingTop - ((paddingTop / 5) * 3)) + an.M(8.0f);
            xgeVar.s0 = true;
        }
        if (tdaVar.getPaddingTop() != M) {
            this.c = true;
            tdaVar.setPadding(0, M, 0, 0);
            this.c = false;
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30));
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return !this.e.L && super.onTouchEvent(motionEvent);
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.c) {
            return;
        }
        super.requestLayout();
    }

    @Override // android.view.View
    public void setTranslationY(float f) {
        super.setTranslationY(f);
        invalidate();
    }
}
