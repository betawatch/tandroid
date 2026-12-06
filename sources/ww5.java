// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class ww5 extends FrameLayout {
    public final RectF a;
    public boolean b;
    public Boolean c;
    public final /* synthetic */ lx5 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ww5(lx5 lx5Var, Context context) {
        super(context);
        this.d = lx5Var;
        this.a = new RectF();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int i;
        float f;
        lx5 lx5Var = this.d;
        int M = (lx5Var.P1 - lx5Var.r0) - ul.M(8.0f);
        int M2 = ul.M(36.0f) + getMeasuredHeight();
        int i2 = lx5Var.r0;
        int i3 = ul.m;
        int i4 = M + i3;
        int i5 = (M2 + i2) - i3;
        if (this.b) {
            int i6 = i3 << 1;
            if (i4 + i2 < i6) {
                int min = Math.min(i3, (i6 - i4) - i2);
                i4 -= min;
                i5 += min;
                f = 1.0f - Math.min(1.0f, (min << 1) / ul.m);
            } else {
                f = 1.0f;
            }
            int i7 = lx5Var.r0;
            int i8 = i4 + i7;
            int i9 = ul.m;
            i = i8 < i9 ? Math.min(i9, (i9 - i4) - i7) : 0;
        } else {
            i = 0;
            f = 1.0f;
        }
        lx5Var.q0.setBounds(0, i4, getMeasuredWidth(), ul.M(10.0f) + i5 + ul.n);
        lx5Var.q0.draw(canvas);
        if (f != 1.0f) {
            svb.s0.setColor(svb.x0(null, svb.h5, false));
            float f2 = lx5Var.s0;
            float f3 = lx5Var.r0 + i4;
            float measuredWidth = getMeasuredWidth() - lx5Var.s0;
            float M3 = ul.M(24.0f) + lx5Var.r0 + i4;
            RectF rectF = this.a;
            rectF.set(f2, f3, measuredWidth, M3);
            canvas.drawRoundRect(rectF, ul.M(12.0f) * f, ul.M(12.0f) * f, svb.s0);
        }
        if (i > 0) {
            svb.s0.setColor(svb.x0(null, svb.h5, false));
            canvas.drawRect(lx5Var.s0, ul.m - i, getMeasuredWidth() - lx5Var.s0, ul.m, svb.s0);
        }
        boolean z = i > ul.m / 2;
        Boolean bool = this.c;
        if (bool == null || bool.booleanValue() != z) {
            boolean z2 = ul.B(svb.w0(svb.h5, lx5Var.H0)) > 0.721f;
            boolean z3 = ul.B(svb.v(svb.w0(svb.s8, lx5Var.H0), 855638016)) > 0.721f;
            this.c = Boolean.valueOf(z);
            if (!z) {
                z2 = z3;
            }
            ul.p3(lx5Var.getWindow(), z2);
        }
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            lx5 lx5Var = this.d;
            if (lx5Var.P1 != 0 && motionEvent.getY() < lx5Var.P1) {
                lx5Var.dismiss();
                return true;
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.d.D0();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i2);
        lx5 lx5Var = this.d;
        lx5Var.Q1 = true;
        int i3 = lx5Var.s0;
        setPadding(i3, ul.m, i3, 0);
        lx5Var.Q1 = false;
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30));
        this.b = true;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return !this.d.I && super.onTouchEvent(motionEvent);
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.d.Q1) {
            return;
        }
        super.requestLayout();
    }
}
