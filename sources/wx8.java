// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final class wx8 extends FrameLayout {
    public final /* synthetic */ yx8 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wx8(yx8 yx8Var, Context context) {
        super(context);
        this.a = yx8Var;
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        yx8 yx8Var = this.a;
        zm3 zm3Var = yx8Var.M;
        RectF rectF = yx8Var.N;
        RectF rectF2 = yx8Var.O;
        auc aucVar = yx8Var.r;
        if (view == aucVar && yx8Var.K > 0.0f) {
            rectF2.set(0.0f, 0.0f, aucVar.getWidth(), aucVar.getHeight());
            aucVar.getMatrix().mapRect(rectF2);
            rectF2.offset(aucVar.getLeft(), aucVar.getTop());
            rectF2.inset(-gl.M(4.0f), -gl.M(4.0f));
            float M = gl.M(28.0f);
            if (rectF2.top < yx8Var.K + M && rectF2.intersect(0.0f, 0.0f, getWidth(), getHeight())) {
                int saveLayer = canvas.saveLayer(rectF2, null);
                boolean drawChild = super.drawChild(canvas, view, j);
                rectF.set(rectF2.left, rectF2.top, rectF2.right, Math.min(rectF2.bottom, yx8Var.K));
                if (rectF.height() > 0.0f) {
                    canvas.drawRect(rectF, zm3Var.w(1.0f, 1));
                }
                float f = rectF2.left;
                float f2 = yx8Var.K;
                rectF.set(f, f2, rectF2.right, M + f2);
                zm3Var.r(canvas, rectF, 1, 1.0f);
                canvas.restoreToCount(saveLayer);
                return drawChild;
            }
        }
        return super.drawChild(canvas, view, j);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        yx8 yx8Var = this.a;
        TextView textView = yx8Var.x;
        ot8 ot8Var = yx8Var.w;
        auc aucVar = yx8Var.r;
        getLocationOnScreen(yx8Var.W);
        int i5 = yx8Var.I.a;
        int width = getWidth();
        lr5 lr5Var = yx8Var.I;
        int g = km8.g(width - lr5Var.a, lr5Var.c, 2, i5);
        int height = ((getHeight() - yx8Var.I.d) - gl.M(16.0f)) - (yx8Var.c() ? ot8Var.getMeasuredHeight() : 0);
        ot8Var.layout(g - (ot8Var.getMeasuredWidth() / 2), height, ((ot8Var.getMeasuredWidth() + 1) / 2) + g, ot8Var.getMeasuredHeight() + height);
        int M = gl.M(36.0f) + Math.max(yx8Var.I.b, gl.m);
        textView.layout(g - (textView.getMeasuredWidth() / 2), M, ((textView.getMeasuredWidth() + 1) / 2) + g, textView.getMeasuredHeight() + M);
        yx8Var.d();
        int measuredHeight = (textView.getVisibility() == 0 ? textView.getMeasuredHeight() + gl.M(12.0f) : 0) + gl.M(24.0f) + Math.max(yx8Var.I.b, gl.m);
        int max = Math.max(measuredHeight, Math.min(Math.max(measuredHeight, (height - gl.M(24.0f)) - aucVar.getMeasuredHeight()), (getHeight() - aucVar.getMeasuredHeight()) / 2));
        int measuredWidth = g - (aucVar.getMeasuredWidth() / 2);
        aucVar.layout(measuredWidth, max, aucVar.getMeasuredWidth() + measuredWidth, aucVar.getMeasuredHeight() + max);
        yx8Var.s.layout(0, 0, getWidth(), getHeight());
        yx8Var.n.layout(0, 0, getWidth(), getHeight());
        uk0.c(yx8Var.F, this);
        yx8Var.e();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        setMeasuredDimension(size, size2);
        yx8 yx8Var = this.a;
        auc aucVar = yx8Var.r;
        lr5 lr5Var = yx8Var.I;
        int max = Math.max(1, (size - lr5Var.a) - lr5Var.c);
        yx8Var.w.measure(View.MeasureSpec.makeMeasureSpec(Math.max(1, max - gl.M(24.0f)), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(gl.M(60.0f), TLObject.FLAG_30));
        TextView textView = yx8Var.x;
        textView.measure(View.MeasureSpec.makeMeasureSpec(Math.max(1, max - gl.M(48.0f)), TLObject.FLAG_31), 0);
        int min = Math.min(gl.M(420.0f), Math.max(1, max - gl.M(24.0f)));
        int max2 = Math.max(1, (((size2 - Math.max(yx8Var.I.b, gl.m)) - yx8Var.I.d) - gl.M(yx8Var.c() ? 120.0f : 48.0f)) - (textView.getVisibility() == 0 ? textView.getMeasuredHeight() + gl.M(12.0f) : 0));
        aucVar.measure(View.MeasureSpec.makeMeasureSpec(min, TLObject.FLAG_30), 0);
        if (aucVar.getMeasuredHeight() > max2) {
            int paddingRight = aucVar.getPaddingRight() + aucVar.getPaddingLeft();
            int paddingBottom = aucVar.getPaddingBottom() + aucVar.getPaddingTop();
            aucVar.measure(View.MeasureSpec.makeMeasureSpec(Math.max(1, Math.round((Math.max(0, max2 - paddingBottom) * (min - paddingRight)) / Math.max(1, aucVar.getMeasuredHeight() - paddingBottom)) + paddingRight), TLObject.FLAG_30), 0);
        }
        yx8Var.s.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
        yx8Var.n.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
    }
}
