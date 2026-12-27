// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.drawable.GradientDrawable;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class y9e extends b6b {
    public final Paint a0;
    public boolean b0;
    public boolean c0;
    public boolean d0;
    public ValueAnimator e0;
    public float f0;
    public final float[] g0;
    public boolean h0;
    public final /* synthetic */ z9e i0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y9e(z9e z9eVar, Context context) {
        super(context, null);
        this.i0 = z9eVar;
        this.a0 = new Paint(1);
        this.b0 = false;
        this.c0 = false;
        this.d0 = false;
        this.f0 = 0.0f;
        this.g0 = new float[8];
        setWillNotDraw(false);
        int i = z9eVar.v0;
        setPadding(i, 0, i, 0);
        setDelegate(new x9e(this));
    }

    public final float R() {
        z9e z9eVar = this.i0;
        return Math.min(1.0f, Math.max(0.0f, z9eVar.n1 / (z9eVar.k1 * 2.0f)));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        z9e z9eVar = this.i0;
        nae naeVar = z9eVar.m1;
        int i = z9eVar.k1;
        GradientDrawable gradientDrawable = z9eVar.l1;
        float R = R();
        boolean z = R == 0.0f && !z9eVar.L;
        if (this.d0 != z) {
            ValueAnimator valueAnimator = this.e0;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            this.d0 = z;
            ValueAnimator valueAnimator2 = this.e0;
            float f = this.f0;
            if (valueAnimator2 == null) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(f, z ? 1.0f : 0.0f);
                this.e0 = ofFloat;
                ofFloat.addUpdateListener(new yrb(this, (byte) 18));
                this.e0.setDuration(200L);
            } else {
                valueAnimator2.setFloatValues(f, z ? 1.0f : 0.0f);
            }
            this.e0.start();
        }
        boolean z2 = this.f0 > 0.5f;
        if (this.h0 != z2) {
            this.h0 = z2;
            boolean z3 = an.B(ord.u0(ord.b5, z9eVar.K0)) > 0.721f;
            boolean z4 = an.B(ord.s(ord.u0(ord.m8, z9eVar.K0), 855638016)) > 0.721f;
            if (!z2) {
                z3 = z4;
            }
            an.s3(z9eVar.getWindow(), z3);
        }
        if (this.f0 > 0.0f) {
            int u0 = ord.u0(ord.b5, z9eVar.K0);
            Paint paint = this.a0;
            paint.setColor(u0);
            float max = (int) Math.max(0.0f, naeVar.getTranslationY() + (an.m - i) + ((1.0f - R()) * i) + z9eVar.n1 + an.M(24.0f));
            canvas2 = canvas;
            canvas2.drawRect(z9eVar.v0, an.Y1(this.f0, r1, -an.m), getMeasuredWidth() - z9eVar.v0, max, paint);
        } else {
            canvas2 = canvas;
        }
        super.dispatchDraw(canvas);
        canvas2.save();
        canvas2.translate(0.0f, (naeVar.getTranslationY() + an.m) - i);
        int M = an.M(36.0f);
        int M2 = an.M(4.0f);
        int i2 = (int) ((1.0f - R) * M2 * 2.0f);
        gradientDrawable.setCornerRadius(an.M(2.0f));
        gradientDrawable.setColor(gr2.p(ord.u0(ord.rj, z9eVar.K0), (int) (Color.alpha(r5) * R)));
        gradientDrawable.setBounds((getWidth() - M) / 2, de9.v(10.0f, z9eVar.n1, i2), (getWidth() + M) / 2, an.M(10.0f) + z9eVar.n1 + i2 + M2);
        gradientDrawable.draw(canvas2);
        canvas2.restore();
    }

    @Override // android.view.View
    public final float getTranslationY() {
        return this.i0.m1.getTranslationY();
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        an.i3(new g8e(this, (byte) 3), 200L);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        z9e z9eVar = this.i0;
        GradientDrawable gradientDrawable = z9eVar.l1;
        nae naeVar = z9eVar.m1;
        if (naeVar.c()) {
            z9eVar.n1 = naeVar.getContentTopOffset();
            z9eVar.b.invalidate();
        }
        super.onDraw(canvas);
        float R = R();
        int i = z9eVar.k1;
        int i2 = (int) ((1.0f - R) * i);
        int i3 = an.m - i;
        canvas.save();
        canvas.translate(0.0f, naeVar.getTranslationY() + i3);
        z9eVar.t0.setBounds(0, (z9eVar.n1 - z9eVar.u0) + i2, getMeasuredWidth(), getMeasuredHeight() + (i3 < 0 ? -i3 : 0));
        z9eVar.t0.draw(canvas);
        if (R > 0.0f && R < 1.0f) {
            float M = an.M(12.0f) * R;
            gradientDrawable.setColor(ord.u0(ord.b5, z9eVar.K0));
            float[] fArr = this.g0;
            fArr[3] = M;
            fArr[2] = M;
            fArr[1] = M;
            fArr[0] = M;
            gradientDrawable.setCornerRadii(fArr);
            gradientDrawable.setBounds(z9eVar.v0, z9eVar.n1 + i2, getWidth() - z9eVar.v0, an.M(24.0f) + z9eVar.n1 + i2);
            gradientDrawable.draw(canvas);
        }
        canvas.restore();
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            z9e z9eVar = this.i0;
            if (z9eVar.n1 != 0 && motionEvent.getY() < z9eVar.n1) {
                z9eVar.dismiss();
                return true;
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // b6b, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5 = an.m;
        int size = View.MeasureSpec.getSize(getMeasuredHeight()) - i5;
        int J = J();
        int i6 = (int) ((size + J) * 0.2f);
        this.c0 = true;
        int M = an.M(20.0f);
        z9e z9eVar = this.i0;
        nae naeVar = z9eVar.m1;
        if (J > M) {
            naeVar.a(true);
            z9eVar.s0 = false;
            this.b0 = true;
        } else {
            naeVar.a(false);
            z9eVar.s0 = true;
            this.b0 = false;
        }
        naeVar.setContentViewPaddingTop(i6);
        if (getPaddingTop() != i5) {
            int i7 = z9eVar.v0;
            setPadding(i7, i5, i7, 0);
        }
        this.c0 = false;
        super.onLayout(z, i, i2, i3, i4);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2), TLObject.FLAG_30));
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return !this.i0.L && super.onTouchEvent(motionEvent);
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.c0) {
            return;
        }
        super.requestLayout();
    }

    @Override // android.view.View
    public final void setTranslationY(float f) {
        this.i0.m1.setTranslationY(f);
        invalidate();
    }
}
