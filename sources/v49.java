// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final class v49 extends FrameLayout {
    public final /* synthetic */ x49 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v49(x49 x49Var, Context context) {
        super(context);
        this.a = x49Var;
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        x49 x49Var = this.a;
        lp3 lp3Var = x49Var.M;
        RectF rectF = x49Var.N;
        RectF rectF2 = x49Var.O;
        u1d u1dVar = x49Var.r;
        if (view == u1dVar && x49Var.K > 0.0f) {
            rectF2.set(0.0f, 0.0f, u1dVar.getWidth(), u1dVar.getHeight());
            u1dVar.getMatrix().mapRect(rectF2);
            rectF2.offset(u1dVar.getLeft(), u1dVar.getTop());
            rectF2.inset(-bm.M(4.0f), -bm.M(4.0f));
            float M = bm.M(28.0f);
            if (rectF2.top < x49Var.K + M && rectF2.intersect(0.0f, 0.0f, getWidth(), getHeight())) {
                int saveLayer = canvas.saveLayer(rectF2, null);
                boolean drawChild = super.drawChild(canvas, view, j);
                rectF.set(rectF2.left, rectF2.top, rectF2.right, Math.min(rectF2.bottom, x49Var.K));
                if (rectF.height() > 0.0f) {
                    canvas.drawRect(rectF, lp3Var.v(1.0f, 1));
                }
                float f = rectF2.left;
                float f2 = x49Var.K;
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
        x49 x49Var = this.a;
        TextView textView = x49Var.x;
        j09 j09Var = x49Var.w;
        u1d u1dVar = x49Var.r;
        getLocationOnScreen(x49Var.W);
        int i5 = x49Var.I.a;
        int width = getWidth();
        uw5 uw5Var = x49Var.I;
        int g = ct8.g(width - uw5Var.a, uw5Var.c, 2, i5);
        int height = ((getHeight() - x49Var.I.d) - bm.M(16.0f)) - (x49Var.c() ? j09Var.getMeasuredHeight() : 0);
        j09Var.layout(g - (j09Var.getMeasuredWidth() / 2), height, ((j09Var.getMeasuredWidth() + 1) / 2) + g, j09Var.getMeasuredHeight() + height);
        int M = bm.M(36.0f) + Math.max(x49Var.I.b, bm.m);
        textView.layout(g - (textView.getMeasuredWidth() / 2), M, ((textView.getMeasuredWidth() + 1) / 2) + g, textView.getMeasuredHeight() + M);
        x49Var.d();
        int measuredHeight = (textView.getVisibility() == 0 ? textView.getMeasuredHeight() + bm.M(12.0f) : 0) + bm.M(24.0f) + Math.max(x49Var.I.b, bm.m);
        int max = Math.max(measuredHeight, Math.min(Math.max(measuredHeight, (height - bm.M(24.0f)) - u1dVar.getMeasuredHeight()), (getHeight() - u1dVar.getMeasuredHeight()) / 2));
        int measuredWidth = g - (u1dVar.getMeasuredWidth() / 2);
        u1dVar.layout(measuredWidth, max, u1dVar.getMeasuredWidth() + measuredWidth, u1dVar.getMeasuredHeight() + max);
        x49Var.s.layout(0, 0, getWidth(), getHeight());
        x49Var.n.layout(0, 0, getWidth(), getHeight());
        em0.d(x49Var.F, this);
        x49Var.e();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        setMeasuredDimension(size, size2);
        x49 x49Var = this.a;
        u1d u1dVar = x49Var.r;
        uw5 uw5Var = x49Var.I;
        int max = Math.max(1, (size - uw5Var.a) - uw5Var.c);
        x49Var.w.measure(View.MeasureSpec.makeMeasureSpec(Math.max(1, max - bm.M(24.0f)), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(bm.M(60.0f), TLObject.FLAG_30));
        TextView textView = x49Var.x;
        textView.measure(View.MeasureSpec.makeMeasureSpec(Math.max(1, max - bm.M(48.0f)), TLObject.FLAG_31), 0);
        int min = Math.min(bm.M(420.0f), Math.max(1, max - bm.M(24.0f)));
        int max2 = Math.max(1, (((size2 - Math.max(x49Var.I.b, bm.m)) - x49Var.I.d) - bm.M(x49Var.c() ? 120.0f : 48.0f)) - (textView.getVisibility() == 0 ? textView.getMeasuredHeight() + bm.M(12.0f) : 0));
        u1dVar.measure(View.MeasureSpec.makeMeasureSpec(min, TLObject.FLAG_30), 0);
        if (u1dVar.getMeasuredHeight() > max2) {
            int paddingRight = u1dVar.getPaddingRight() + u1dVar.getPaddingLeft();
            int paddingBottom = u1dVar.getPaddingBottom() + u1dVar.getPaddingTop();
            u1dVar.measure(View.MeasureSpec.makeMeasureSpec(Math.max(1, Math.round((Math.max(0, max2 - paddingBottom) * (min - paddingRight)) / Math.max(1, u1dVar.getMeasuredHeight() - paddingBottom)) + paddingRight), TLObject.FLAG_30), 0);
        }
        x49Var.s.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
        x49Var.n.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
    }
}
