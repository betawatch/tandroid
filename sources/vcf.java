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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class vcf extends gla {
    public final Paint a0;
    public boolean b0;
    public boolean c0;
    public boolean d0;
    public ValueAnimator e0;
    public float f0;
    public final float[] g0;
    public boolean h0;
    public final /* synthetic */ wcf i0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vcf(wcf wcfVar, Context context) {
        super(context, null);
        this.i0 = wcfVar;
        this.a0 = new Paint(1);
        this.b0 = false;
        this.c0 = false;
        this.d0 = false;
        this.f0 = 0.0f;
        this.g0 = new float[8];
        setWillNotDraw(false);
        int i = wcfVar.v0;
        setPadding(i, 0, i, 0);
        setDelegate(new ucf(this));
    }

    public final float Q() {
        wcf wcfVar = this.i0;
        return Math.min(1.0f, Math.max(0.0f, wcfVar.n1 / (wcfVar.k1 * 2.0f)));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        wcf wcfVar = this.i0;
        ddf ddfVar = wcfVar.m1;
        int i = wcfVar.k1;
        GradientDrawable gradientDrawable = wcfVar.l1;
        float Q = Q();
        boolean z = Q == 0.0f && !wcfVar.L;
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
                ofFloat.addUpdateListener(new w5b(this, (byte) 18));
                this.e0.setDuration(200L);
            } else {
                valueAnimator2.setFloatValues(f, z ? 1.0f : 0.0f);
            }
            this.e0.start();
        }
        boolean z2 = this.f0 > 0.5f;
        if (this.h0 != z2) {
            this.h0 = z2;
            boolean z3 = pm.B(eve.u0(eve.b5, wcfVar.K0)) > 0.721f;
            boolean z4 = pm.B(eve.s(eve.u0(eve.m8, wcfVar.K0), 855638016)) > 0.721f;
            if (!z2) {
                z3 = z4;
            }
            pm.s3(wcfVar.getWindow(), z3);
        }
        if (this.f0 > 0.0f) {
            int u0 = eve.u0(eve.b5, wcfVar.K0);
            Paint paint = this.a0;
            paint.setColor(u0);
            float max = (int) Math.max(0.0f, ddfVar.getTranslationY() + (pm.m - i) + ((1.0f - Q()) * i) + wcfVar.n1 + pm.M(24.0f));
            canvas2 = canvas;
            canvas2.drawRect(wcfVar.v0, pm.Y1(this.f0, r1, -pm.m), getMeasuredWidth() - wcfVar.v0, max, paint);
        } else {
            canvas2 = canvas;
        }
        super.dispatchDraw(canvas);
        canvas2.save();
        canvas2.translate(0.0f, (ddfVar.getTranslationY() + pm.m) - i);
        int M = pm.M(36.0f);
        int M2 = pm.M(4.0f);
        int i2 = (int) ((1.0f - Q) * M2 * 2.0f);
        gradientDrawable.setCornerRadius(pm.M(2.0f));
        gradientDrawable.setColor(im2.p(eve.u0(eve.rj, wcfVar.K0), (int) (Color.alpha(r5) * Q)));
        gradientDrawable.setBounds((getWidth() - M) / 2, s98.u(10.0f, wcfVar.n1, i2), (getWidth() + M) / 2, pm.M(10.0f) + wcfVar.n1 + i2 + M2);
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
        pm.i3(new t9f(this, (byte) 8), 200L);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        wcf wcfVar = this.i0;
        GradientDrawable gradientDrawable = wcfVar.l1;
        ddf ddfVar = wcfVar.m1;
        if (ddfVar.c()) {
            wcfVar.n1 = ddfVar.getContentTopOffset();
            wcfVar.b.invalidate();
        }
        super.onDraw(canvas);
        float Q = Q();
        int i = wcfVar.k1;
        int i2 = (int) ((1.0f - Q) * i);
        int i3 = pm.m - i;
        canvas.save();
        canvas.translate(0.0f, ddfVar.getTranslationY() + i3);
        wcfVar.t0.setBounds(0, (wcfVar.n1 - wcfVar.u0) + i2, getMeasuredWidth(), getMeasuredHeight() + (i3 < 0 ? -i3 : 0));
        wcfVar.t0.draw(canvas);
        if (Q > 0.0f && Q < 1.0f) {
            float M = pm.M(12.0f) * Q;
            gradientDrawable.setColor(eve.u0(eve.b5, wcfVar.K0));
            float[] fArr = this.g0;
            fArr[3] = M;
            fArr[2] = M;
            fArr[1] = M;
            fArr[0] = M;
            gradientDrawable.setCornerRadii(fArr);
            gradientDrawable.setBounds(wcfVar.v0, wcfVar.n1 + i2, getWidth() - wcfVar.v0, pm.M(24.0f) + wcfVar.n1 + i2);
            gradientDrawable.draw(canvas);
        }
        canvas.restore();
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            wcf wcfVar = this.i0;
            if (wcfVar.n1 != 0 && motionEvent.getY() < wcfVar.n1) {
                wcfVar.dismiss();
                return true;
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // gla, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5 = pm.m;
        int size = View.MeasureSpec.getSize(getMeasuredHeight()) - i5;
        int J = J();
        int i6 = (int) ((size + J) * 0.2f);
        this.c0 = true;
        int M = pm.M(20.0f);
        wcf wcfVar = this.i0;
        ddf ddfVar = wcfVar.m1;
        if (J > M) {
            ddfVar.a(true);
            wcfVar.s0 = false;
            this.b0 = true;
        } else {
            ddfVar.a(false);
            wcfVar.s0 = true;
            this.b0 = false;
        }
        ddfVar.setContentViewPaddingTop(i6);
        if (getPaddingTop() != i5) {
            int i7 = wcfVar.v0;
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
