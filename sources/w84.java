// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.os.SystemClock;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class w84 extends ImageView {
    public int a;
    public boolean b;
    public co c;
    public rn d;
    public b84 e;
    public float f;
    public ValueAnimator h;

    public w84(Context context) {
        super(context);
        setScaleType(ImageView.ScaleType.CENTER);
        int i = d7c.c6;
        k3a W = d7c.W(d7c.v0(null, i, false), cn.M(2.0f), cn.M(2.0f));
        b8c M = f8c.M(i);
        setBackground(W);
        f8c.j(this, W, null, M, null);
    }

    public final void a(o24 o24Var, boolean z) {
        setImageDrawable(o24Var);
        this.b = z;
    }

    public final void b(co coVar, int i) {
        this.c = coVar;
        rn rnVar = null;
        if (coVar != null) {
            if (coVar.standard) {
                i = 8;
            } else {
                int i2 = coVar.cacheType;
                if (i2 >= 0) {
                    i = i2;
                }
            }
            TLRPC.Document document = coVar.document;
            int i3 = yuc.w0;
            rnVar = document != null ? rn.l(i3, i, document) : rn.m(i3, coVar.documentId, null, i);
        }
        rn rnVar2 = this.d;
        if (rnVar2 == rnVar) {
            return;
        }
        if (rnVar2 != null && isAttachedToWindow()) {
            this.d.o(this);
        }
        this.d = rnVar;
        if (rnVar != null && isAttachedToWindow()) {
            this.d.b(this);
        }
        invalidate();
    }

    public co getSpan() {
        return this.c;
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        rn rnVar = this.d;
        if (rnVar != null) {
            rnVar.b(this);
        }
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        rn rnVar = this.d;
        if (rnVar != null) {
            rnVar.o(this);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0143  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x015a  */
    @Override // android.widget.ImageView, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onDraw(Canvas canvas) {
        float f;
        float f2;
        long j;
        if (isPressed()) {
            float f3 = this.f;
            if (f3 != 1.0f) {
                float min = (Math.min(40.0f, 1000.0f / cn.r) / 100.0f) + f3;
                this.f = min;
                this.f = Utilities.i(min, 1.0f, 0.0f);
                invalidate();
            }
        }
        float f4 = ((1.0f - this.f) * 0.2f) + 0.8f;
        canvas.save();
        canvas.scale(f4, f4, getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f);
        super.onDraw(canvas);
        canvas.restore();
        if (this.d == null || !(getParent() instanceof a84)) {
            return;
        }
        a84 a84Var = (a84) getParent();
        rn rnVar = this.d;
        n94 n94Var = a84Var.m3;
        int paddingTop = getPaddingTop() + ((int) (getHeight() * 0.03f));
        Rect rect = cn.Q;
        rect.set(getPaddingLeft(), paddingTop, getWidth() - getPaddingRight(), ((getMeasuredHeight() + paddingTop) - getPaddingBottom()) - getPaddingTop());
        float f5 = this.f;
        float f6 = f5 != 0.0f ? (((1.0f - f5) * 0.2f) + 0.8f) * 1.0f : 1.0f;
        if (n94Var.x2 > 0 && SystemClock.elapsedRealtime() - n94Var.x2 < a84Var.I1() && n94Var.v2 >= 0 && n94Var.w2 >= 0) {
            int U = RecyclerView.U(this);
            int i = n94Var.v2;
            int i2 = U - i;
            int i3 = n94Var.w2 - i;
            if (i2 >= 0 && i2 < i3) {
                k93 k93Var = k93.g;
                long elapsedRealtime = SystemClock.elapsedRealtime() - n94Var.x2;
                n94 n94Var2 = a84Var.m3;
                long min2 = Math.min(55, n94Var2.w2 - n94Var2.v2) * 40;
                f = 1.0f;
                long max = elapsedRealtime / Math.max(600L, min2);
                if (max < 0) {
                    j = 0;
                } else {
                    j = 1;
                    if (max <= 1) {
                        j = max;
                    }
                }
                float interpolation = k93Var.getInterpolation(j);
                float f7 = i3;
                float f8 = f7 / 4.0f;
                float s = cn.s(interpolation, i2, f7, f8);
                int i4 = i3 / 4;
                f6 *= (a84Var.k3.getInterpolation(cn.s(interpolation, i2 + i4, i3 + i4, f8)) * 0.5f) + 0.5f;
                f2 = s * 1.0f;
                rnVar.setAlpha((int) (f2 * 255.0f));
                rnVar.setBounds(rect);
                rnVar.setColorFilter(n94Var.h2);
                if (f6 != f) {
                    rnVar.draw(canvas);
                    return;
                }
                canvas.save();
                canvas.scale(f6, f6, rect.centerX(), rect.centerY());
                rnVar.draw(canvas);
                canvas.restore();
                return;
            }
        }
        f = 1.0f;
        f2 = 1.0f;
        rnVar.setAlpha((int) (f2 * 255.0f));
        rnVar.setBounds(rect);
        rnVar.setColorFilter(n94Var.h2);
        if (f6 != f) {
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName("android.view.View");
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(View.MeasureSpec.getSize(i), View.MeasureSpec.getSize(i));
    }

    @Override // android.view.View
    public void setPressed(boolean z) {
        ValueAnimator valueAnimator;
        if (isPressed() != z) {
            super.setPressed(z);
            invalidate();
            if (z && (valueAnimator = this.h) != null) {
                valueAnimator.removeAllListeners();
                this.h.cancel();
            }
            if (z) {
                return;
            }
            float f = this.f;
            if (f != 0.0f) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(f, 0.0f);
                this.h = ofFloat;
                ofFloat.addUpdateListener(new av1(this, (byte) 28));
                this.h.addListener(new xi2((Object) this, (byte) 23));
                y50.p(5.0f, this.h);
                this.h.setDuration(350L);
                this.h.start();
            }
        }
    }
}
