// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class wf8 extends FrameLayout {
    public final RectF a;
    public boolean b;
    public final /* synthetic */ Activity c;
    public final /* synthetic */ eg8 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wf8(eg8 eg8Var, Activity activity, Activity activity2) {
        super(activity);
        this.d = eg8Var;
        this.c = activity2;
        this.a = new RectF();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        eg8 eg8Var = this.d;
        Paint paint = eg8Var.q1;
        int i = eg8Var.r1 - eg8Var.r0;
        int M = bm.M(30.0f) + getMeasuredHeight() + eg8Var.r0;
        float M2 = bm.M(12.0f);
        int i2 = eg8Var.r0;
        float min = ((float) (i + i2)) < M2 ? 1.0f - Math.min(1.0f, ((M2 - i) - i2) / M2) : 1.0f;
        int i3 = bm.m;
        int i4 = i + i3;
        eg8Var.q0.setBounds(0, i4, getMeasuredWidth(), M - i3);
        eg8Var.q0.draw(canvas);
        if (min != 1.0f) {
            paint.setColor(vxb.u0(vxb.b5, eg8Var.H0));
            float f = eg8Var.s0;
            float f2 = eg8Var.r0 + i4;
            float measuredWidth = getMeasuredWidth() - eg8Var.s0;
            float M3 = bm.M(24.0f) + eg8Var.r0 + i4;
            RectF rectF = this.a;
            rectF.set(f, f2, measuredWidth, M3);
            float f3 = M2 * min;
            canvas.drawRoundRect(rectF, f3, f3, paint);
        }
        int u0 = vxb.u0(vxb.b5, eg8Var.H0);
        paint.setColor(Color.argb((int) (eg8Var.k1.getAlpha() * 255.0f), (int) (Color.red(u0) * 0.8f), (int) (Color.green(u0) * 0.8f), (int) (Color.blue(u0) * 0.8f)));
        canvas.drawRect(eg8Var.s0, 0.0f, getMeasuredWidth() - eg8Var.s0, bm.m, paint);
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            eg8 eg8Var = this.d;
            if (eg8Var.r1 != 0 && motionEvent.getY() < eg8Var.r1 && eg8Var.k1.getAlpha() == 0.0f) {
                eg8Var.dismiss();
                return true;
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        eg8 eg8Var = this.d;
        eg8Var.p1 = true;
        super.onLayout(z, i, i2, i3, i4);
        eg8Var.p1 = false;
        eg8Var.z0(false);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i2);
        this.b = true;
        eg8 eg8Var = this.d;
        xf8 xf8Var = eg8Var.i1;
        int i3 = eg8Var.s0;
        setPadding(i3, bm.m, i3, 0);
        this.b = false;
        int paddingTop = size - getPaddingTop();
        View.MeasureSpec.getSize(i);
        ((FrameLayout.LayoutParams) eg8Var.l1.getLayoutParams()).topMargin = a.getCurrentActionBarHeight();
        this.b = true;
        int M = bm.M(80.0f);
        t64 t64Var = eg8Var.h1;
        int i4 = ((eg8) t64Var.a).u1;
        for (int i5 = 0; i5 < i4; i5++) {
            ViewGroup l0 = t64Var.l0(this.c, i5);
            l0.measure(i, 0);
            M += l0.getMeasuredHeight();
        }
        int i6 = M < paddingTop ? paddingTop - M : paddingTop / 5;
        if (xf8Var.getPaddingTop() != i6) {
            xf8Var.getPaddingTop();
            xf8Var.setPadding(0, i6, 0, 0);
        }
        this.b = false;
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30));
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return !this.d.I && super.onTouchEvent(motionEvent);
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.b) {
            return;
        }
        super.requestLayout();
    }
}
