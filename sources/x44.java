// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.ImageView;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class x44 extends ImageView {
    public int a;
    public qm b;
    public boolean c;
    public bn d;
    public c44 e;
    public final ut5[] f;
    public float h;
    public ValueAnimator n;

    public x44(Context context) {
        super(context);
        this.f = new ut5[2];
        setScaleType(ImageView.ScaleType.CENTER);
        int i = cyb.c6;
        wv9 V = cyb.V(cyb.v0(null, i, false), bm.M(2.0f), bm.M(2.0f));
        azb M = ezb.M(i);
        setBackground(V);
        ezb.j(this, V, null, M, null);
    }

    public final void a(my3 my3Var, boolean z) {
        setImageDrawable(my3Var);
        this.c = z;
    }

    public bn getSpan() {
        return this.d;
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onDraw(Canvas canvas) {
        if (isPressed()) {
            float f = this.h;
            if (f != 1.0f) {
                float min = (Math.min(40.0f, 1000.0f / bm.r) / 100.0f) + f;
                this.h = min;
                this.h = Utilities.i(min, 1.0f, 0.0f);
                invalidate();
            }
        }
        float f2 = ((1.0f - this.h) * 0.2f) + 0.8f;
        canvas.save();
        canvas.scale(f2, f2, getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f);
        super.onDraw(canvas);
        canvas.restore();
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
            if (z && (valueAnimator = this.n) != null) {
                valueAnimator.removeAllListeners();
                this.n.cancel();
            }
            if (z) {
                return;
            }
            float f = this.h;
            if (f != 0.0f) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(f, 0.0f);
                this.n = ofFloat;
                ofFloat.addUpdateListener(new h02(this, (byte) 26));
                this.n.addListener(new zi2(this, (byte) 20));
                o40.p(5.0f, this.n);
                this.n.setDuration(350L);
                this.n.start();
            }
        }
    }

    public void setSpan(bn bnVar) {
        this.d = bnVar;
    }
}
