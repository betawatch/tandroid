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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public class xec extends FrameLayout {
    public ValueAnimator a;
    public float b;
    public boolean c;
    public Boolean d;
    public final /* synthetic */ zec e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xec(zec zecVar, Context context) {
        super(context);
        this.e = zecVar;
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
        zec zecVar = this.e;
        Drawable drawable = zecVar.q1;
        RectF rectF = zecVar.w1;
        int L = hm.L(6.0f) + (zecVar.x1 - zecVar.t0);
        int L2 = (zecVar.x1 - zecVar.t0) - hm.L(13.0f);
        int L3 = hm.L(50.0f) + getMeasuredHeight();
        int i = zecVar.t0;
        int i2 = hm.m;
        int i3 = L2 + i2;
        int i4 = L + i2;
        int i5 = (L3 + i) - i2;
        float translationY = getTranslationY() + i + i3;
        int i6 = hm.m;
        if (translationY < (i6 << 1)) {
            int min = (int) Math.min(i6, ((r8 - i3) - zecVar.t0) - getTranslationY());
            i3 -= min;
            i5 += min;
            f = 1.0f - Math.min(1.0f, (min << 1) / hm.m);
        } else {
            f = 1.0f;
        }
        float translationY2 = getTranslationY() + zecVar.t0 + i3;
        float f2 = hm.m;
        int min2 = translationY2 < f2 ? (int) Math.min(f2, ((r7 - i3) - zecVar.t0) - getTranslationY()) : 0;
        drawable.setBounds(0, i3, getMeasuredWidth(), i5);
        drawable.draw(canvas);
        if (!zecVar.M1) {
            if (f != 1.0f) {
                brb.s0.setColor(zecVar.z1);
                rectF.set(zecVar.u0, zecVar.t0 + i3, getMeasuredWidth() - zecVar.u0, hm.L(24.0f) + zecVar.t0 + i3);
                canvas.drawRoundRect(rectF, hm.L(12.0f) * f, hm.L(12.0f) * f, brb.s0);
            }
            int L4 = hm.L(36.0f);
            rectF.set((getMeasuredWidth() - L4) / 2, i4, (getMeasuredWidth() + L4) / 2, hm.L(4.0f) + i4);
            brb.s0.setColor(brb.w0(null, zecVar.C1, false));
            canvas.drawRoundRect(rectF, hm.L(2.0f), hm.L(2.0f), brb.s0);
        }
        if (min2 > 0) {
            brb.s0.setColor(zecVar.z1);
        }
        boolean z = min2 > hm.m / 2;
        Boolean bool = this.d;
        if (bool == null || bool.booleanValue() != z) {
            boolean z2 = hm.B(brb.v0(brb.h5, zecVar.J0)) > 0.721f;
            boolean z3 = hm.B(brb.v(brb.v0(brb.s8, zecVar.J0), 855638016)) > 0.721f;
            this.d = Boolean.valueOf(z);
            if (!z) {
                z2 = z3;
            }
            hm.n3(zecVar.getWindow(), z2);
        }
        canvas.restore();
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            float y = motionEvent.getY();
            zec zecVar = this.e;
            if (y < zecVar.x1) {
                zecVar.dismiss();
                return true;
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.e.M0();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int L;
        int size = View.MeasureSpec.getSize(i2);
        this.c = true;
        zec zecVar = this.e;
        az9 az9Var = zecVar.n1;
        int i3 = zecVar.u0;
        setPadding(i3, hm.m, i3, 0);
        this.c = false;
        int paddingTop = size - getPaddingTop();
        if (zecVar.d) {
            L = hm.L(8.0f);
            zecVar.s0(false);
            int i4 = zecVar.x1;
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
                ofFloat.addUpdateListener(new w1c(this, (byte) 7));
                this.a.setDuration(250L);
                this.a.setInterpolator(hb.w);
                this.a.addListener(new ocb(this, (byte) 15));
                this.a.start();
            } else if (this.a != null) {
                setTranslationY(this.b);
            }
        } else {
            L = (paddingTop - ((paddingTop / 5) * 3)) + hm.L(8.0f);
            zecVar.r0 = true;
        }
        if (az9Var.getPaddingTop() != L) {
            this.c = true;
            az9Var.setPadding(0, L, 0, 0);
            this.c = false;
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30));
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return !this.e.J && super.onTouchEvent(motionEvent);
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
