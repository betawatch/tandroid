// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public final class w49 extends FrameLayout {
    public final /* synthetic */ y49 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w49(y49 y49Var, Context context) {
        super(context);
        this.a = y49Var;
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        y49 y49Var = this.a;
        lp3 lp3Var = y49Var.M;
        RectF rectF = y49Var.N;
        RectF rectF2 = y49Var.O;
        w1d w1dVar = y49Var.r;
        if (view == w1dVar && y49Var.K > 0.0f) {
            rectF2.set(0.0f, 0.0f, w1dVar.getWidth(), w1dVar.getHeight());
            w1dVar.getMatrix().mapRect(rectF2);
            rectF2.offset(w1dVar.getLeft(), w1dVar.getTop());
            rectF2.inset(-bm.M(4.0f), -bm.M(4.0f));
            float M = bm.M(28.0f);
            if (rectF2.top < y49Var.K + M && rectF2.intersect(0.0f, 0.0f, getWidth(), getHeight())) {
                int saveLayer = canvas.saveLayer(rectF2, null);
                boolean drawChild = super.drawChild(canvas, view, j);
                rectF.set(rectF2.left, rectF2.top, rectF2.right, Math.min(rectF2.bottom, y49Var.K));
                if (rectF.height() > 0.0f) {
                    canvas.drawRect(rectF, lp3Var.v(1.0f, 1));
                }
                float f = rectF2.left;
                float f2 = y49Var.K;
                rectF.set(f, f2, rectF2.right, M + f2);
                lp3Var.q(canvas, rectF, 1, 1.0f);
                canvas.restoreToCount(saveLayer);
                return drawChild;
            }
        }
        return super.drawChild(canvas, view, j);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        y49 y49Var = this.a;
        TextView textView = y49Var.x;
        k09 k09Var = y49Var.w;
        w1d w1dVar = y49Var.r;
        getLocationOnScreen(y49Var.W);
        int i5 = y49Var.I.a;
        int width = getWidth();
        vw5 vw5Var = y49Var.I;
        int g = dt8.g(width - vw5Var.a, vw5Var.c, 2, i5);
        int height = ((getHeight() - y49Var.I.d) - bm.M(16.0f)) - (y49Var.c() ? k09Var.getMeasuredHeight() : 0);
        k09Var.layout(g - (k09Var.getMeasuredWidth() / 2), height, ((k09Var.getMeasuredWidth() + 1) / 2) + g, k09Var.getMeasuredHeight() + height);
        int M = bm.M(36.0f) + Math.max(y49Var.I.b, bm.m);
        textView.layout(g - (textView.getMeasuredWidth() / 2), M, ((textView.getMeasuredWidth() + 1) / 2) + g, textView.getMeasuredHeight() + M);
        y49Var.d();
        int measuredHeight = (textView.getVisibility() == 0 ? textView.getMeasuredHeight() + bm.M(12.0f) : 0) + bm.M(24.0f) + Math.max(y49Var.I.b, bm.m);
        int max = Math.max(measuredHeight, Math.min(Math.max(measuredHeight, (height - bm.M(24.0f)) - w1dVar.getMeasuredHeight()), (getHeight() - w1dVar.getMeasuredHeight()) / 2));
        int measuredWidth = g - (w1dVar.getMeasuredWidth() / 2);
        w1dVar.layout(measuredWidth, max, w1dVar.getMeasuredWidth() + measuredWidth, w1dVar.getMeasuredHeight() + max);
        y49Var.s.layout(0, 0, getWidth(), getHeight());
        y49Var.n.layout(0, 0, getWidth(), getHeight());
        em0.d(y49Var.F, this);
        y49Var.e();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        setMeasuredDimension(size, size2);
        y49 y49Var = this.a;
        w1d w1dVar = y49Var.r;
        vw5 vw5Var = y49Var.I;
        int max = Math.max(1, (size - vw5Var.a) - vw5Var.c);
        y49Var.w.measure(View.MeasureSpec.makeMeasureSpec(Math.max(1, max - bm.M(24.0f)), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(bm.M(60.0f), TLObject.FLAG_30));
        TextView textView = y49Var.x;
        textView.measure(View.MeasureSpec.makeMeasureSpec(Math.max(1, max - bm.M(48.0f)), TLObject.FLAG_31), 0);
        int min = Math.min(bm.M(420.0f), Math.max(1, max - bm.M(24.0f)));
        int max2 = Math.max(1, (((size2 - Math.max(y49Var.I.b, bm.m)) - y49Var.I.d) - bm.M(y49Var.c() ? 120.0f : 48.0f)) - (textView.getVisibility() == 0 ? textView.getMeasuredHeight() + bm.M(12.0f) : 0));
        w1dVar.measure(View.MeasureSpec.makeMeasureSpec(min, TLObject.FLAG_30), 0);
        if (w1dVar.getMeasuredHeight() > max2) {
            int paddingRight = w1dVar.getPaddingRight() + w1dVar.getPaddingLeft();
            int paddingBottom = w1dVar.getPaddingBottom() + w1dVar.getPaddingTop();
            w1dVar.measure(View.MeasureSpec.makeMeasureSpec(Math.max(1, Math.round((Math.max(0, max2 - paddingBottom) * (min - paddingRight)) / Math.max(1, w1dVar.getMeasuredHeight() - paddingBottom)) + paddingRight), TLObject.FLAG_30), 0);
        }
        y49Var.s.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
        y49Var.n.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
    }
}
