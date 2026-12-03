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

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public class whc extends FrameLayout {
    public ValueAnimator a;
    public float b;
    public boolean c;
    public Boolean d;
    public final /* synthetic */ yhc e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public whc(yhc yhcVar, Context context) {
        super(context);
        this.e = yhcVar;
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
        yhc yhcVar = this.e;
        Drawable drawable = yhcVar.m1;
        RectF rectF = yhcVar.s1;
        int M = ol.M(6.0f) + (yhcVar.t1 - yhcVar.r0);
        int M2 = (yhcVar.t1 - yhcVar.r0) - ol.M(13.0f);
        int M3 = ol.M(50.0f) + getMeasuredHeight();
        int i = yhcVar.r0;
        int i2 = ol.m;
        int i3 = M2 + i2;
        int i4 = M + i2;
        int i5 = (M3 + i) - i2;
        float translationY = getTranslationY() + i + i3;
        int i6 = ol.m;
        if (translationY < (i6 << 1)) {
            int min = (int) Math.min(i6, ((r8 - i3) - yhcVar.r0) - getTranslationY());
            i3 -= min;
            i5 += min;
            f = 1.0f - Math.min(1.0f, (min << 1) / ol.m);
        } else {
            f = 1.0f;
        }
        float translationY2 = getTranslationY() + yhcVar.r0 + i3;
        float f2 = ol.m;
        int min2 = translationY2 < f2 ? (int) Math.min(f2, ((r7 - i3) - yhcVar.r0) - getTranslationY()) : 0;
        drawable.setBounds(0, i3, getMeasuredWidth(), i5);
        drawable.draw(canvas);
        if (!yhcVar.I1) {
            if (f != 1.0f) {
                xtb.s0.setColor(yhcVar.v1);
                rectF.set(yhcVar.s0, yhcVar.r0 + i3, getMeasuredWidth() - yhcVar.s0, ol.M(24.0f) + yhcVar.r0 + i3);
                canvas.drawRoundRect(rectF, ol.M(12.0f) * f, ol.M(12.0f) * f, xtb.s0);
            }
            int M4 = ol.M(36.0f);
            rectF.set((getMeasuredWidth() - M4) / 2, i4, (getMeasuredWidth() + M4) / 2, ol.M(4.0f) + i4);
            xtb.s0.setColor(xtb.w0(null, yhcVar.y1, false));
            canvas.drawRoundRect(rectF, ol.M(2.0f), ol.M(2.0f), xtb.s0);
        }
        if (min2 > 0) {
            xtb.s0.setColor(yhcVar.v1);
        }
        boolean z = min2 > ol.m / 2;
        Boolean bool = this.d;
        if (bool == null || bool.booleanValue() != z) {
            boolean z2 = ol.B(xtb.v0(xtb.h5, yhcVar.H0)) > 0.721f;
            boolean z3 = ol.B(xtb.v(xtb.v0(xtb.s8, yhcVar.H0), 855638016)) > 0.721f;
            this.d = Boolean.valueOf(z);
            if (!z) {
                z2 = z3;
            }
            ol.o3(yhcVar.getWindow(), z2);
        }
        canvas.restore();
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            float y = motionEvent.getY();
            yhc yhcVar = this.e;
            if (y < yhcVar.t1) {
                yhcVar.dismiss();
                return true;
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.e.G0();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int M;
        int size = View.MeasureSpec.getSize(i2);
        this.c = true;
        yhc yhcVar = this.e;
        s1a s1aVar = yhcVar.j1;
        int i3 = yhcVar.s0;
        setPadding(i3, ol.m, i3, 0);
        this.c = false;
        int paddingTop = size - getPaddingTop();
        if (yhcVar.d) {
            M = ol.M(8.0f);
            yhcVar.n0(false);
            int i4 = yhcVar.t1;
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
                ofFloat.addUpdateListener(new t2c(this, (byte) 9));
                this.a.setDuration(250L);
                this.a.setInterpolator(hb.w);
                this.a.addListener(new kfb(this, (byte) 15));
                this.a.start();
            } else if (this.a != null) {
                setTranslationY(this.b);
            }
        } else {
            M = (paddingTop - ((paddingTop / 5) * 3)) + ol.M(8.0f);
            yhcVar.p0 = true;
        }
        if (s1aVar.getPaddingTop() != M) {
            this.c = true;
            s1aVar.setPadding(0, M, 0, 0);
            this.c = false;
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30));
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return !this.e.I && super.onTouchEvent(motionEvent);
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
