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

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class w44 extends ImageView {
    public int a;
    public boolean b;
    public bn c;
    public qm d;
    public b44 e;
    public float f;
    public ValueAnimator h;

    public w44(Context context) {
        super(context);
        setScaleType(ImageView.ScaleType.CENTER);
        int i = p0c.c6;
        tx9 W = p0c.W(p0c.v0(null, i, false), bm.M(2.0f), bm.M(2.0f));
        n1c M = r1c.M(i);
        setBackground(W);
        r1c.j(this, W, null, M, null);
    }

    public final void a(oy3 oy3Var, boolean z) {
        setImageDrawable(oy3Var);
        this.b = z;
    }

    public final void b(bn bnVar, int i) {
        this.c = bnVar;
        qm qmVar = null;
        if (bnVar != null) {
            if (bnVar.standard) {
                i = 8;
            } else {
                int i2 = bnVar.cacheType;
                if (i2 >= 0) {
                    i = i2;
                }
            }
            TLRPC.Document document = bnVar.document;
            int i3 = znc.t0;
            qmVar = document != null ? qm.l(i3, i, document) : qm.m(i3, bnVar.documentId, null, i);
        }
        qm qmVar2 = this.d;
        if (qmVar2 == qmVar) {
            return;
        }
        if (qmVar2 != null && isAttachedToWindow()) {
            this.d.o(this);
        }
        this.d = qmVar;
        if (qmVar != null && isAttachedToWindow()) {
            this.d.b(this);
        }
        invalidate();
    }

    public bn getSpan() {
        return this.c;
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        qm qmVar = this.d;
        if (qmVar != null) {
            qmVar.b(this);
        }
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        qm qmVar = this.d;
        if (qmVar != null) {
            qmVar.o(this);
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
                float min = (Math.min(40.0f, 1000.0f / bm.r) / 100.0f) + f3;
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
        if (this.d == null || !(getParent() instanceof a44)) {
            return;
        }
        a44 a44Var = (a44) getParent();
        qm qmVar = this.d;
        n54 n54Var = a44Var.j3;
        int paddingTop = getPaddingTop() + ((int) (getHeight() * 0.03f));
        Rect rect = bm.Q;
        rect.set(getPaddingLeft(), paddingTop, getWidth() - getPaddingRight(), ((getMeasuredHeight() + paddingTop) - getPaddingBottom()) - getPaddingTop());
        float f5 = this.f;
        float f6 = f5 != 0.0f ? (((1.0f - f5) * 0.2f) + 0.8f) * 1.0f : 1.0f;
        if (n54Var.u2 > 0 && SystemClock.elapsedRealtime() - n54Var.u2 < a44Var.H1() && n54Var.s2 >= 0 && n54Var.t2 >= 0) {
            int U = RecyclerView.U(this);
            int i = n54Var.s2;
            int i2 = U - i;
            int i3 = n54Var.t2 - i;
            if (i2 >= 0 && i2 < i3) {
                a73 a73Var = a73.g;
                long elapsedRealtime = SystemClock.elapsedRealtime() - n54Var.u2;
                n54 n54Var2 = a44Var.j3;
                long min2 = Math.min(55, n54Var2.t2 - n54Var2.s2) * 40;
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
                float interpolation = a73Var.getInterpolation(j);
                float f7 = i3;
                float f8 = f7 / 4.0f;
                float s = bm.s(interpolation, i2, f7, f8);
                int i4 = i3 / 4;
                f6 *= (a44Var.h3.getInterpolation(bm.s(interpolation, i2 + i4, i3 + i4, f8)) * 0.5f) + 0.5f;
                f2 = s * 1.0f;
                qmVar.setAlpha((int) (f2 * 255.0f));
                qmVar.setBounds(rect);
                qmVar.setColorFilter(n54Var.e2);
                if (f6 != f) {
                    qmVar.draw(canvas);
                    return;
                }
                canvas.save();
                canvas.scale(f6, f6, rect.centerX(), rect.centerY());
                qmVar.draw(canvas);
                canvas.restore();
                return;
            }
        }
        f = 1.0f;
        f2 = 1.0f;
        qmVar.setAlpha((int) (f2 * 255.0f));
        qmVar.setBounds(rect);
        qmVar.setColorFilter(n54Var.e2);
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
                ofFloat.addUpdateListener(new a02(this, (byte) 26));
                this.h.addListener(new zi2(this, (byte) 20));
                o40.p(5.0f, this.h);
                this.h.setDuration(350L);
                this.h.start();
            }
        }
    }
}
