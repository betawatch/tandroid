// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
import android.widget.HorizontalScrollView;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class zw9 extends HorizontalScrollView {
    public final s63 a;
    public final go b;
    public final go c;
    public final /* synthetic */ fx9 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zw9(fx9 fx9Var, Context context) {
        super(context);
        this.d = fx9Var;
        this.a = new s63((byte) 13);
        c93 c93Var = c93.h;
        this.b = new go(300L, this, c93Var);
        this.c = new go(300L, this, c93Var);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        float e = this.b.e(canScrollHorizontally(-1));
        float e2 = this.c.e(canScrollHorizontally(1));
        if (e > 0.0f || e2 > 0.0f) {
            canvas2 = canvas;
            canvas2.saveLayerAlpha(getScrollX(), 0.0f, getWidth() + getScrollX(), getHeight(), q28.d4, 31);
        } else {
            canvas2 = canvas;
        }
        super.dispatchDraw(canvas2);
        if (e > 0.0f || e2 > 0.0f) {
            canvas2.save();
            s63 s63Var = this.a;
            if (e > 0.0f) {
                RectF rectF = an.P;
                rectF.set(getScrollX(), 0.0f, an.M(48.0f) + getScrollX(), getHeight());
                s63Var.l(canvas2, rectF, 0, e);
            }
            if (e2 > 0.0f) {
                RectF rectF2 = an.P;
                rectF2.set((getWidth() + getScrollX()) - an.M(48.0f), 0.0f, getWidth() + getScrollX(), getHeight());
                s63Var.l(canvas2, rectF2, 2, e2);
            }
            canvas2.restore();
        }
    }

    @Override // android.widget.HorizontalScrollView, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int mode = View.MeasureSpec.getMode(i);
        if (mode == 1073741824) {
            super.onMeasure(i, i2);
            return;
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 0), i2);
        int measuredWidth = getMeasuredWidth();
        int i3 = this.d.o0;
        if (mode == Integer.MIN_VALUE) {
            i3 = Math.min(i3, View.MeasureSpec.getSize(i));
        }
        setMeasuredDimension(Math.min(measuredWidth, i3), getMeasuredHeight());
    }
}
