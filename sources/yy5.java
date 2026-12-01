// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class yy5 extends FrameLayout {
    public final /* synthetic */ dz5 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yy5(dz5 dz5Var, Context context) {
        super(context);
        this.a = dz5Var;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        dz5 dz5Var = this.a;
        Drawable drawable = dz5Var.h1;
        drawable.setBounds(0, dz5Var.q1 - dz5Var.r0, getMeasuredWidth(), getMeasuredHeight());
        drawable.draw(canvas);
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            dz5 dz5Var = this.a;
            if (dz5Var.q1 != 0 && motionEvent.getY() < dz5Var.q1) {
                dz5Var.dismiss();
                return true;
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.a.C0();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i2) - gl.m;
        dz5 dz5Var = this.a;
        TextView textView = dz5Var.n1;
        measureChildWithMargins(textView, i, 0, i2, 0);
        int measuredHeight = textView.getMeasuredHeight();
        zy5 zy5Var = dz5Var.l1;
        ((FrameLayout.LayoutParams) zy5Var.getLayoutParams()).topMargin = gl.M(65.0f) + measuredHeight;
        getMeasuredWidth();
        int v = nm9.v(55.0f, nm9.y(58.0f, dz5Var.o1.size(), gl.M(80.0f)) + dz5Var.r0, measuredHeight);
        int i3 = size / 5;
        int i4 = v < i3 * 3 ? size - v : i3 << 1;
        if (zy5Var.getPaddingTop() != i4) {
            dz5Var.p1 = true;
            zy5Var.setPadding(0, i4, 0, 0);
            dz5Var.p1 = false;
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30));
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return !this.a.I && super.onTouchEvent(motionEvent);
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.a.p1) {
            return;
        }
        super.requestLayout();
    }
}
