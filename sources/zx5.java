// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class zx5 extends FrameLayout {
    public final RectF a;
    public boolean b;
    public Boolean c;
    public final /* synthetic */ ny5 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zx5(ny5 ny5Var, Context context) {
        super(context);
        this.d = ny5Var;
        this.a = new RectF();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int i;
        float f;
        ny5 ny5Var = this.d;
        int M = (ny5Var.P1 - ny5Var.r0) - am.M(8.0f);
        int M2 = am.M(36.0f) + getMeasuredHeight();
        int i2 = ny5Var.r0;
        int i3 = am.m;
        int i4 = M + i3;
        int i5 = (M2 + i2) - i3;
        if (this.b) {
            int i6 = i3 << 1;
            if (i4 + i2 < i6) {
                int min = Math.min(i3, (i6 - i4) - i2);
                i4 -= min;
                i5 += min;
                f = 1.0f - Math.min(1.0f, (min << 1) / am.m);
            } else {
                f = 1.0f;
            }
            int i7 = ny5Var.r0;
            int i8 = i4 + i7;
            int i9 = am.m;
            i = i8 < i9 ? Math.min(i9, (i9 - i4) - i7) : 0;
        } else {
            i = 0;
            f = 1.0f;
        }
        ny5Var.q0.setBounds(0, i4, getMeasuredWidth(), am.M(10.0f) + i5 + am.n);
        ny5Var.q0.draw(canvas);
        if (f != 1.0f) {
            jwb.s0.setColor(jwb.x0(null, jwb.h5, false));
            float f2 = ny5Var.s0;
            float f3 = ny5Var.r0 + i4;
            float measuredWidth = getMeasuredWidth() - ny5Var.s0;
            float M3 = am.M(24.0f) + ny5Var.r0 + i4;
            RectF rectF = this.a;
            rectF.set(f2, f3, measuredWidth, M3);
            canvas.drawRoundRect(rectF, am.M(12.0f) * f, am.M(12.0f) * f, jwb.s0);
        }
        if (i > 0) {
            jwb.s0.setColor(jwb.x0(null, jwb.h5, false));
            canvas.drawRect(ny5Var.s0, am.m - i, getMeasuredWidth() - ny5Var.s0, am.m, jwb.s0);
        }
        boolean z = i > am.m / 2;
        Boolean bool = this.c;
        if (bool == null || bool.booleanValue() != z) {
            boolean z2 = am.B(jwb.w0(jwb.h5, ny5Var.H0)) > 0.721f;
            boolean z3 = am.B(jwb.v(jwb.w0(jwb.s8, ny5Var.H0), 855638016)) > 0.721f;
            this.c = Boolean.valueOf(z);
            if (!z) {
                z2 = z3;
            }
            am.q3(ny5Var.getWindow(), z2);
        }
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            ny5 ny5Var = this.d;
            if (ny5Var.P1 != 0 && motionEvent.getY() < ny5Var.P1) {
                ny5Var.dismiss();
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
        ny5 ny5Var = this.d;
        ny5Var.Q1 = true;
        int i3 = ny5Var.s0;
        setPadding(i3, am.m, i3, 0);
        ny5Var.Q1 = false;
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
