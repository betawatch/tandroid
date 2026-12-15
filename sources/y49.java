// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public final class y49 extends FrameLayout {
    public final /* synthetic */ a59 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y49(a59 a59Var, Context context) {
        super(context);
        this.a = a59Var;
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        a59 a59Var = this.a;
        lp3 lp3Var = a59Var.M;
        RectF rectF = a59Var.N;
        RectF rectF2 = a59Var.O;
        y1d y1dVar = a59Var.r;
        if (view == y1dVar && a59Var.K > 0.0f) {
            rectF2.set(0.0f, 0.0f, y1dVar.getWidth(), y1dVar.getHeight());
            y1dVar.getMatrix().mapRect(rectF2);
            rectF2.offset(y1dVar.getLeft(), y1dVar.getTop());
            rectF2.inset(-bm.M(4.0f), -bm.M(4.0f));
            float M = bm.M(28.0f);
            if (rectF2.top < a59Var.K + M && rectF2.intersect(0.0f, 0.0f, getWidth(), getHeight())) {
                int saveLayer = canvas.saveLayer(rectF2, null);
                boolean drawChild = super.drawChild(canvas, view, j);
                rectF.set(rectF2.left, rectF2.top, rectF2.right, Math.min(rectF2.bottom, a59Var.K));
                if (rectF.height() > 0.0f) {
                    canvas.drawRect(rectF, lp3Var.v(1.0f, 1));
                }
                float f = rectF2.left;
                float f2 = a59Var.K;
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
        a59 a59Var = this.a;
        TextView textView = a59Var.x;
        m09 m09Var = a59Var.w;
        y1d y1dVar = a59Var.r;
        getLocationOnScreen(a59Var.W);
        int i5 = a59Var.I.a;
        int width = getWidth();
        xw5 xw5Var = a59Var.I;
        int g = ft8.g(width - xw5Var.a, xw5Var.c, 2, i5);
        int height = ((getHeight() - a59Var.I.d) - bm.M(16.0f)) - (a59Var.c() ? m09Var.getMeasuredHeight() : 0);
        m09Var.layout(g - (m09Var.getMeasuredWidth() / 2), height, ((m09Var.getMeasuredWidth() + 1) / 2) + g, m09Var.getMeasuredHeight() + height);
        int M = bm.M(36.0f) + Math.max(a59Var.I.b, bm.m);
        textView.layout(g - (textView.getMeasuredWidth() / 2), M, ((textView.getMeasuredWidth() + 1) / 2) + g, textView.getMeasuredHeight() + M);
        a59Var.d();
        int measuredHeight = (textView.getVisibility() == 0 ? textView.getMeasuredHeight() + bm.M(12.0f) : 0) + bm.M(24.0f) + Math.max(a59Var.I.b, bm.m);
        int max = Math.max(measuredHeight, Math.min(Math.max(measuredHeight, (height - bm.M(24.0f)) - y1dVar.getMeasuredHeight()), (getHeight() - y1dVar.getMeasuredHeight()) / 2));
        int measuredWidth = g - (y1dVar.getMeasuredWidth() / 2);
        y1dVar.layout(measuredWidth, max, y1dVar.getMeasuredWidth() + measuredWidth, y1dVar.getMeasuredHeight() + max);
        a59Var.s.layout(0, 0, getWidth(), getHeight());
        a59Var.n.layout(0, 0, getWidth(), getHeight());
        em0.d(a59Var.F, this);
        a59Var.e();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        setMeasuredDimension(size, size2);
        a59 a59Var = this.a;
        y1d y1dVar = a59Var.r;
        xw5 xw5Var = a59Var.I;
        int max = Math.max(1, (size - xw5Var.a) - xw5Var.c);
        a59Var.w.measure(View.MeasureSpec.makeMeasureSpec(Math.max(1, max - bm.M(24.0f)), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(bm.M(60.0f), TLObject.FLAG_30));
        TextView textView = a59Var.x;
        textView.measure(View.MeasureSpec.makeMeasureSpec(Math.max(1, max - bm.M(48.0f)), TLObject.FLAG_31), 0);
        int min = Math.min(bm.M(420.0f), Math.max(1, max - bm.M(24.0f)));
        int max2 = Math.max(1, (((size2 - Math.max(a59Var.I.b, bm.m)) - a59Var.I.d) - bm.M(a59Var.c() ? 120.0f : 48.0f)) - (textView.getVisibility() == 0 ? textView.getMeasuredHeight() + bm.M(12.0f) : 0));
        y1dVar.measure(View.MeasureSpec.makeMeasureSpec(min, TLObject.FLAG_30), 0);
        if (y1dVar.getMeasuredHeight() > max2) {
            int paddingRight = y1dVar.getPaddingRight() + y1dVar.getPaddingLeft();
            int paddingBottom = y1dVar.getPaddingBottom() + y1dVar.getPaddingTop();
            y1dVar.measure(View.MeasureSpec.makeMeasureSpec(Math.max(1, Math.round((Math.max(0, max2 - paddingBottom) * (min - paddingRight)) / Math.max(1, y1dVar.getMeasuredHeight() - paddingBottom)) + paddingRight), TLObject.FLAG_30), 0);
        }
        a59Var.s.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
        a59Var.n.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
    }
}
