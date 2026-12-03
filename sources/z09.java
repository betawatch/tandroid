// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final class z09 extends FrameLayout {
    public final /* synthetic */ b19 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z09(b19 b19Var, Context context) {
        super(context);
        this.a = b19Var;
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        b19 b19Var = this.a;
        no3 no3Var = b19Var.M;
        RectF rectF = b19Var.N;
        RectF rectF2 = b19Var.O;
        kxc kxcVar = b19Var.r;
        if (view == kxcVar && b19Var.K > 0.0f) {
            rectF2.set(0.0f, 0.0f, kxcVar.getWidth(), kxcVar.getHeight());
            kxcVar.getMatrix().mapRect(rectF2);
            rectF2.offset(kxcVar.getLeft(), kxcVar.getTop());
            rectF2.inset(-ol.M(4.0f), -ol.M(4.0f));
            float M = ol.M(28.0f);
            if (rectF2.top < b19Var.K + M && rectF2.intersect(0.0f, 0.0f, getWidth(), getHeight())) {
                int saveLayer = canvas.saveLayer(rectF2, null);
                boolean drawChild = super.drawChild(canvas, view, j);
                rectF.set(rectF2.left, rectF2.top, rectF2.right, Math.min(rectF2.bottom, b19Var.K));
                if (rectF.height() > 0.0f) {
                    canvas.drawRect(rectF, no3Var.w(1.0f, 1));
                }
                float f = rectF2.left;
                float f2 = b19Var.K;
                rectF.set(f, f2, rectF2.right, M + f2);
                no3Var.r(canvas, rectF, 1, 1.0f);
                canvas.restoreToCount(saveLayer);
                return drawChild;
            }
        }
        return super.drawChild(canvas, view, j);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        b19 b19Var = this.a;
        TextView textView = b19Var.x;
        rw8 rw8Var = b19Var.w;
        kxc kxcVar = b19Var.r;
        getLocationOnScreen(b19Var.W);
        int i5 = b19Var.I.a;
        int width = getWidth();
        eu5 eu5Var = b19Var.I;
        int g = np8.g(width - eu5Var.a, eu5Var.c, 2, i5);
        int height = ((getHeight() - b19Var.I.d) - ol.M(16.0f)) - (b19Var.c() ? rw8Var.getMeasuredHeight() : 0);
        rw8Var.layout(g - (rw8Var.getMeasuredWidth() / 2), height, ((rw8Var.getMeasuredWidth() + 1) / 2) + g, rw8Var.getMeasuredHeight() + height);
        int M = ol.M(36.0f) + Math.max(b19Var.I.b, ol.m);
        textView.layout(g - (textView.getMeasuredWidth() / 2), M, ((textView.getMeasuredWidth() + 1) / 2) + g, textView.getMeasuredHeight() + M);
        b19Var.d();
        int measuredHeight = (textView.getVisibility() == 0 ? textView.getMeasuredHeight() + ol.M(12.0f) : 0) + ol.M(24.0f) + Math.max(b19Var.I.b, ol.m);
        int max = Math.max(measuredHeight, Math.min(Math.max(measuredHeight, (height - ol.M(24.0f)) - kxcVar.getMeasuredHeight()), (getHeight() - kxcVar.getMeasuredHeight()) / 2));
        int measuredWidth = g - (kxcVar.getMeasuredWidth() / 2);
        kxcVar.layout(measuredWidth, max, kxcVar.getMeasuredWidth() + measuredWidth, kxcVar.getMeasuredHeight() + max);
        b19Var.s.layout(0, 0, getWidth(), getHeight());
        b19Var.n.layout(0, 0, getWidth(), getHeight());
        rl0.d(b19Var.F, this);
        b19Var.e();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        setMeasuredDimension(size, size2);
        b19 b19Var = this.a;
        kxc kxcVar = b19Var.r;
        eu5 eu5Var = b19Var.I;
        int max = Math.max(1, (size - eu5Var.a) - eu5Var.c);
        b19Var.w.measure(View.MeasureSpec.makeMeasureSpec(Math.max(1, max - ol.M(24.0f)), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(ol.M(60.0f), TLObject.FLAG_30));
        TextView textView = b19Var.x;
        textView.measure(View.MeasureSpec.makeMeasureSpec(Math.max(1, max - ol.M(48.0f)), TLObject.FLAG_31), 0);
        int min = Math.min(ol.M(420.0f), Math.max(1, max - ol.M(24.0f)));
        int max2 = Math.max(1, (((size2 - Math.max(b19Var.I.b, ol.m)) - b19Var.I.d) - ol.M(b19Var.c() ? 120.0f : 48.0f)) - (textView.getVisibility() == 0 ? textView.getMeasuredHeight() + ol.M(12.0f) : 0));
        kxcVar.measure(View.MeasureSpec.makeMeasureSpec(min, TLObject.FLAG_30), 0);
        if (kxcVar.getMeasuredHeight() > max2) {
            int paddingRight = kxcVar.getPaddingRight() + kxcVar.getPaddingLeft();
            int paddingBottom = kxcVar.getPaddingBottom() + kxcVar.getPaddingTop();
            kxcVar.measure(View.MeasureSpec.makeMeasureSpec(Math.max(1, Math.round((Math.max(0, max2 - paddingBottom) * (min - paddingRight)) / Math.max(1, kxcVar.getMeasuredHeight() - paddingBottom)) + paddingRight), TLObject.FLAG_30), 0);
        }
        b19Var.s.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
        b19Var.n.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
    }
}
