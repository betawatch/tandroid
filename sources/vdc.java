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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class vdc extends bva {
    public final Paint T;
    public boolean U;
    public boolean V;
    public boolean W;
    public ValueAnimator a0;
    public float b0;
    public final float[] c0;
    public boolean d0;
    public final /* synthetic */ wdc e0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vdc(wdc wdcVar, Context context) {
        super(context, null);
        this.e0 = wdcVar;
        this.T = new Paint(1);
        this.U = false;
        this.V = false;
        this.W = false;
        this.b0 = 0.0f;
        this.c0 = new float[8];
        setWillNotDraw(false);
        int i = wdcVar.s0;
        setPadding(i, 0, i, 0);
        setDelegate(new udc(this));
    }

    public final float R() {
        wdc wdcVar = this.e0;
        return Math.min(1.0f, Math.max(0.0f, wdcVar.k1 / (wdcVar.h1 * 2.0f)));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        wdc wdcVar = this.e0;
        kec kecVar = wdcVar.j1;
        int i = wdcVar.h1;
        GradientDrawable gradientDrawable = wdcVar.i1;
        float R = R();
        boolean z = R == 0.0f && !wdcVar.I;
        if (this.W != z) {
            ValueAnimator valueAnimator = this.a0;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            this.W = z;
            ValueAnimator valueAnimator2 = this.a0;
            float f = this.b0;
            if (valueAnimator2 == null) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(f, z ? 1.0f : 0.0f);
                this.a0 = ofFloat;
                ofFloat.addUpdateListener(new pmb(this, (byte) 13));
                this.a0.setDuration(200L);
            } else {
                valueAnimator2.setFloatValues(f, z ? 1.0f : 0.0f);
            }
            this.a0.start();
        }
        boolean z2 = this.b0 > 0.5f;
        if (this.d0 != z2) {
            this.d0 = z2;
            boolean z3 = am.B(jwb.w0(jwb.h5, wdcVar.H0)) > 0.721f;
            boolean z4 = am.B(jwb.v(jwb.w0(jwb.s8, wdcVar.H0), 855638016)) > 0.721f;
            if (!z2) {
                z3 = z4;
            }
            am.q3(wdcVar.getWindow(), z3);
        }
        if (this.b0 > 0.0f) {
            int w0 = jwb.w0(jwb.h5, wdcVar.H0);
            Paint paint = this.T;
            paint.setColor(w0);
            float max = (int) Math.max(0.0f, kecVar.getTranslationY() + (am.m - i) + ((1.0f - R()) * i) + wdcVar.k1 + am.M(24.0f));
            canvas2 = canvas;
            canvas2.drawRect(wdcVar.s0, am.X1(this.b0, r1, -am.m), getMeasuredWidth() - wdcVar.s0, max, paint);
        } else {
            canvas2 = canvas;
        }
        super.dispatchDraw(canvas);
        canvas2.save();
        canvas2.translate(0.0f, (kecVar.getTranslationY() + am.m) - i);
        int M = am.M(36.0f);
        int M2 = am.M(4.0f);
        int i2 = (int) ((1.0f - R) * M2 * 2.0f);
        gradientDrawable.setCornerRadius(am.M(2.0f));
        gradientDrawable.setColor(vo2.o(jwb.w0(jwb.xj, wdcVar.H0), (int) (Color.alpha(r5) * R)));
        gradientDrawable.setBounds((getWidth() - M) / 2, gp9.w(10.0f, wdcVar.k1, i2), (getWidth() + M) / 2, am.M(10.0f) + wdcVar.k1 + i2 + M2);
        gradientDrawable.draw(canvas2);
        canvas2.restore();
    }

    @Override // android.view.View
    public final float getTranslationY() {
        return this.e0.j1.getTranslationY();
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        am.g3(new hub(this, (byte) 20), 200L);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        wdc wdcVar = this.e0;
        GradientDrawable gradientDrawable = wdcVar.i1;
        kec kecVar = wdcVar.j1;
        if (kecVar.c()) {
            wdcVar.k1 = kecVar.getContentTopOffset();
            wdcVar.b.invalidate();
        }
        super.onDraw(canvas);
        float R = R();
        int i = wdcVar.h1;
        int i2 = (int) ((1.0f - R) * i);
        int i3 = am.m - i;
        canvas.save();
        canvas.translate(0.0f, kecVar.getTranslationY() + i3);
        wdcVar.q0.setBounds(0, (wdcVar.k1 - wdcVar.r0) + i2, getMeasuredWidth(), getMeasuredHeight() + (i3 < 0 ? -i3 : 0));
        wdcVar.q0.draw(canvas);
        if (R > 0.0f && R < 1.0f) {
            float M = am.M(12.0f) * R;
            gradientDrawable.setColor(jwb.w0(jwb.h5, wdcVar.H0));
            float[] fArr = this.c0;
            fArr[3] = M;
            fArr[2] = M;
            fArr[1] = M;
            fArr[0] = M;
            gradientDrawable.setCornerRadii(fArr);
            gradientDrawable.setBounds(wdcVar.s0, wdcVar.k1 + i2, getWidth() - wdcVar.s0, am.M(24.0f) + wdcVar.k1 + i2);
            gradientDrawable.draw(canvas);
        }
        canvas.restore();
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            wdc wdcVar = this.e0;
            if (wdcVar.k1 != 0 && motionEvent.getY() < wdcVar.k1) {
                wdcVar.dismiss();
                return true;
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // bva, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5 = am.m;
        int size = View.MeasureSpec.getSize(getMeasuredHeight()) - i5;
        int J = J();
        int i6 = (int) ((size + J) * 0.2f);
        this.V = true;
        int M = am.M(20.0f);
        wdc wdcVar = this.e0;
        kec kecVar = wdcVar.j1;
        if (J > M) {
            kecVar.a(true);
            wdcVar.p0 = false;
            this.U = true;
        } else {
            kecVar.a(false);
            wdcVar.p0 = true;
            this.U = false;
        }
        kecVar.setContentViewPaddingTop(i6);
        if (getPaddingTop() != i5) {
            int i7 = wdcVar.s0;
            setPadding(i7, i5, i7, 0);
        }
        this.V = false;
        super.onLayout(z, i, i2, i3, i4);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2), TLObject.FLAG_30));
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return !this.e0.I && super.onTouchEvent(motionEvent);
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.V) {
            return;
        }
        super.requestLayout();
    }

    @Override // android.view.View
    public final void setTranslationY(float f) {
        this.e0.j1.setTranslationY(f);
        invalidate();
    }
}
