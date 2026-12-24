// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.os.Build;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class zjc extends i6b {
    public boolean a0;
    public final Paint b0;
    public final /* synthetic */ qkc c0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zjc(qkc qkcVar, Context context) {
        super(context, null);
        this.c0 = qkcVar;
        setWillNotDraw(false);
        this.b0 = new Paint();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        qkc qkcVar = this.c0;
        lb5 lb5Var = qkcVar.n1;
        lb5 lb5Var2 = qkcVar.m1;
        qx3 qx3Var = qkcVar.l1;
        if (Build.VERSION.SDK_INT >= 31 && qx3Var != null) {
            qkcVar.G0();
            gq3 gq3Var = qkcVar.Q0;
            int measuredWidth = gq3Var != null ? gq3Var.fragmentView.getMeasuredWidth() : getMeasuredWidth();
            gq3 gq3Var2 = qkcVar.Q0;
            int measuredHeight = gq3Var2 != null ? gq3Var2.fragmentView.getMeasuredHeight() : getMeasuredHeight();
            if (lb5Var2 != null && !lb5Var2.r && lb5Var2.l(measuredWidth, measuredHeight)) {
                qx3Var.b(lb5Var2.j(measuredWidth, measuredHeight), -3);
                lb5Var2.k();
            }
            if (lb5Var != null && !lb5Var.r && lb5Var.l(measuredWidth, measuredHeight)) {
                qx3Var.b(lb5Var.j(measuredWidth, measuredHeight), -2);
                lb5Var.k();
            }
        }
        super.dispatchDraw(canvas);
        if (qkcVar.isInPreviewMode()) {
            int themedColor = qkcVar.getThemedColor(l8c.X5);
            Paint paint = this.b0;
            paint.setColor(themedColor);
            paint.setAlpha((int) (qkcVar.a0 * 255.0f));
            canvas2 = canvas;
            canvas2.drawRect(0.0f, 0.0f, getWidth(), cn.m, paint);
            canvas2.drawLine(0.0f, 0.0f, 0.0f, getHeight(), l8c.h0);
        } else {
            canvas2 = canvas;
        }
        if (qkcVar.Q0 == null) {
            cn.P(canvas2, this, qkcVar.getThemedColor(l8c.X5), qkcVar.k1, 1.0f);
        }
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        a aVar;
        a aVar2;
        a aVar3;
        qkc qkcVar = this.c0;
        aVar = ((e) qkcVar).actionBar;
        if (view == aVar && !qkcVar.isInPreviewMode()) {
            aVar2 = ((e) qkcVar).actionBar;
            float y = aVar2.getY();
            aVar3 = ((e) qkcVar).actionBar;
            float height = aVar3.getHeight();
            y5d y5dVar = qkcVar.e1;
            int measuredHeight = (int) (y + ((int) ((((y5dVar == null || y5dVar.getVisibility() == 8) ? 0.0f : qkcVar.e1.getMeasuredHeight()) * qkcVar.a0) + height)));
            ((ActionBarLayout) qkcVar.getParentLayout()).o(canvas, (int) ((1.0f - qkcVar.a0) * 255.0f), measuredHeight);
            float f = qkcVar.a0;
            if (f > 0.0f) {
                if (f < 1.0f) {
                    int alpha = l8c.h0.getAlpha();
                    l8c.h0.setAlpha((int) (alpha * qkcVar.a0));
                    float f2 = measuredHeight;
                    canvas.drawLine(0.0f, f2, getMeasuredWidth(), f2, l8c.h0);
                    l8c.h0.setAlpha(alpha);
                } else {
                    float f3 = measuredHeight;
                    canvas.drawLine(0.0f, f3, getMeasuredWidth(), f3, l8c.h0);
                }
            }
        }
        return super.drawChild(canvas, view, j);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0095  */
    @Override // i6b, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        a aVar;
        a aVar2;
        int childCount = getChildCount();
        int paddingLeft = getPaddingLeft();
        int paddingRight = (i3 - i) - getPaddingRight();
        int paddingTop = getPaddingTop();
        int paddingBottom = (i4 - i2) - getPaddingBottom();
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt = getChildAt(i11);
            if (childAt.getVisibility() != 8) {
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
                int measuredWidth = childAt.getMeasuredWidth();
                int measuredHeight = childAt.getMeasuredHeight();
                int i12 = layoutParams.gravity;
                if (i12 == -1) {
                    i12 = 0;
                }
                int absoluteGravity = Gravity.getAbsoluteGravity(i12, getLayoutDirection());
                int i13 = i12 & j38.w1;
                int i14 = absoluteGravity & 7;
                if (i14 == 1) {
                    i5 = (((paddingRight - paddingLeft) - measuredWidth) / 2) + paddingLeft + layoutParams.leftMargin;
                    i6 = layoutParams.rightMargin;
                } else if (i14 != 5) {
                    i7 = layoutParams.leftMargin + paddingLeft;
                    if (i13 != 16) {
                        i8 = (((paddingBottom - paddingTop) - measuredHeight) / 2) + paddingTop + layoutParams.topMargin;
                        i9 = layoutParams.bottomMargin;
                    } else if (i13 != 80) {
                        i10 = layoutParams.topMargin + paddingTop;
                        if (!(childAt instanceof a)) {
                            qkc qkcVar = this.c0;
                            if (!qkcVar.isInPreviewMode()) {
                                aVar = ((e) qkcVar).actionBar;
                                int top = aVar.getTop();
                                aVar2 = ((e) qkcVar).actionBar;
                                i10 += aVar2.getMeasuredHeight() + top;
                            }
                        }
                        childAt.layout(i7, i10, measuredWidth + i7, measuredHeight + i10);
                    } else {
                        i8 = paddingBottom - measuredHeight;
                        i9 = layoutParams.bottomMargin;
                    }
                    i10 = i8 - i9;
                    childAt.layout(i7, i10, measuredWidth + i7, measuredHeight + i10);
                } else {
                    i5 = paddingRight - measuredWidth;
                    i6 = layoutParams.rightMargin;
                }
                i7 = i5 - i6;
                if (i13 != 16) {
                }
                i10 = i8 - i9;
                childAt.layout(i7, i10, measuredWidth + i7, measuredHeight + i10);
            }
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3;
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        qkc qkcVar = this.c0;
        p89 p89Var = qkcVar.s0;
        if (p89Var != null) {
            this.a0 = true;
            ViewGroup.LayoutParams layoutParams = p89Var.getLayoutParams();
            int M = cn.M(51.0f);
            int i4 = qkcVar.k1;
            layoutParams.height = M + i4;
            qkcVar.s0.setPadding(0, 0, 0, i4);
            this.a0 = false;
        }
        int i5 = 0;
        for (int i6 = 0; i6 < getChildCount(); i6++) {
            View childAt = getChildAt(i6);
            if (childAt instanceof a) {
                childAt.measure(i, 0);
                i5 = childAt.getMeasuredHeight();
            }
        }
        int i7 = 0;
        while (i7 < getChildCount()) {
            View childAt2 = getChildAt(i7);
            if (!(childAt2 instanceof a)) {
                if (childAt2.getFitsSystemWindows()) {
                    measureChildWithMargins(childAt2, i, 0, i2, 0);
                } else {
                    i3 = i5;
                    measureChildWithMargins(childAt2, i, 0, i2, i3);
                    i7++;
                    i5 = i3;
                }
            }
            i3 = i5;
            i7++;
            i5 = i3;
        }
        setMeasuredDimension(size, size2);
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.a0) {
            return;
        }
        super.requestLayout();
    }
}
