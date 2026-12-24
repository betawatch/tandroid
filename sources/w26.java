// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class w26 extends FrameLayout {
    public final /* synthetic */ b36 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w26(b36 b36Var, Context context) {
        super(context);
        this.a = b36Var;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        b36 b36Var = this.a;
        Drawable drawable = b36Var.h1;
        drawable.setBounds(0, b36Var.q1 - b36Var.r0, getMeasuredWidth(), getMeasuredHeight());
        drawable.draw(canvas);
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            b36 b36Var = this.a;
            if (b36Var.q1 != 0 && motionEvent.getY() < b36Var.q1) {
                b36Var.dismiss();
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
        int size = View.MeasureSpec.getSize(i2) - bm.m;
        b36 b36Var = this.a;
        TextView textView = b36Var.n1;
        measureChildWithMargins(textView, i, 0, i2, 0);
        int measuredHeight = textView.getMeasuredHeight();
        x26 x26Var = b36Var.l1;
        ((FrameLayout.LayoutParams) x26Var.getLayoutParams()).topMargin = bm.M(65.0f) + measuredHeight;
        getMeasuredWidth();
        int w = nu9.w(55.0f, nu9.y(58.0f, b36Var.o1.size(), bm.M(80.0f)) + b36Var.r0, measuredHeight);
        int i3 = size / 5;
        int i4 = w < i3 * 3 ? size - w : i3 << 1;
        if (x26Var.getPaddingTop() != i4) {
            b36Var.p1 = true;
            x26Var.setPadding(0, i4, 0, 0);
            b36Var.p1 = false;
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
