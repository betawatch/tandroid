// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class v86 extends FrameLayout {
    public final /* synthetic */ a96 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v86(a96 a96Var, Context context) {
        super(context);
        this.a = a96Var;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        a96 a96Var = this.a;
        Drawable drawable = a96Var.k1;
        drawable.setBounds(0, a96Var.t1 - a96Var.u0, getMeasuredWidth(), getMeasuredHeight());
        drawable.draw(canvas);
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            a96 a96Var = this.a;
            if (a96Var.t1 != 0 && motionEvent.getY() < a96Var.t1) {
                a96Var.dismiss();
                return true;
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.a.D0();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i2) - cn.m;
        a96 a96Var = this.a;
        TextView textView = a96Var.q1;
        measureChildWithMargins(textView, i, 0, i2, 0);
        int measuredHeight = textView.getMeasuredHeight();
        w86 w86Var = a96Var.o1;
        ((FrameLayout.LayoutParams) w86Var.getLayoutParams()).topMargin = cn.M(65.0f) + measuredHeight;
        getMeasuredWidth();
        int v = hd9.v(55.0f, hd9.x(58.0f, a96Var.r1.size(), cn.M(80.0f)) + a96Var.u0, measuredHeight);
        int i3 = size / 5;
        int i4 = v < i3 * 3 ? size - v : i3 << 1;
        if (w86Var.getPaddingTop() != i4) {
            a96Var.s1 = true;
            w86Var.setPadding(0, i4, 0, 0);
            a96Var.s1 = false;
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30));
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return !this.a.L && super.onTouchEvent(motionEvent);
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.a.s1) {
            return;
        }
        super.requestLayout();
    }
}
