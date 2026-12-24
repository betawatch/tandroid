// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class y86 extends FrameLayout {
    public final /* synthetic */ d96 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y86(d96 d96Var, Context context) {
        super(context);
        this.a = d96Var;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        d96 d96Var = this.a;
        Drawable drawable = d96Var.k1;
        drawable.setBounds(0, d96Var.t1 - d96Var.u0, getMeasuredWidth(), getMeasuredHeight());
        drawable.draw(canvas);
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            d96 d96Var = this.a;
            if (d96Var.t1 != 0 && motionEvent.getY() < d96Var.t1) {
                d96Var.dismiss();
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
        d96 d96Var = this.a;
        TextView textView = d96Var.q1;
        measureChildWithMargins(textView, i, 0, i2, 0);
        int measuredHeight = textView.getMeasuredHeight();
        z86 z86Var = d96Var.o1;
        ((FrameLayout.LayoutParams) z86Var.getLayoutParams()).topMargin = cn.M(65.0f) + measuredHeight;
        getMeasuredWidth();
        int w = dg9.w(55.0f, dg9.y(58.0f, d96Var.r1.size(), cn.M(80.0f)) + d96Var.u0, measuredHeight);
        int i3 = size / 5;
        int i4 = w < i3 * 3 ? size - w : i3 << 1;
        if (z86Var.getPaddingTop() != i4) {
            d96Var.s1 = true;
            z86Var.setPadding(0, i4, 0, 0);
            d96Var.s1 = false;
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
