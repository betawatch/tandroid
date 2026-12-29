// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final class z59 extends FrameLayout {
    public final /* synthetic */ b69 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z59(b69 b69Var, Context context) {
        super(context);
        this.a = b69Var;
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        b69 b69Var = this.a;
        cl2 cl2Var = b69Var.P;
        RectF rectF = b69Var.Q;
        RectF rectF2 = b69Var.R;
        isf isfVar = b69Var.r;
        if (view == isfVar && b69Var.N > 0.0f) {
            rectF2.set(0.0f, 0.0f, isfVar.getWidth(), isfVar.getHeight());
            isfVar.getMatrix().mapRect(rectF2);
            rectF2.offset(isfVar.getLeft(), isfVar.getTop());
            rectF2.inset(-nm.M(4.0f), -nm.M(4.0f));
            float M = nm.M(28.0f);
            if (rectF2.top < b69Var.N + M && rectF2.intersect(0.0f, 0.0f, getWidth(), getHeight())) {
                int saveLayer = canvas.saveLayer(rectF2, null);
                boolean drawChild = super.drawChild(canvas, view, j);
                rectF.set(rectF2.left, rectF2.top, rectF2.right, Math.min(rectF2.bottom, b69Var.N));
                if (rectF.height() > 0.0f) {
                    canvas.drawRect(rectF, cl2Var.w(1.0f, 1));
                }
                float f = rectF2.left;
                float f2 = b69Var.N;
                rectF.set(f, f2, rectF2.right, M + f2);
                cl2Var.l(canvas, rectF, 1, 1.0f);
                canvas.restoreToCount(saveLayer);
                return drawChild;
            }
        }
        return super.drawChild(canvas, view, j);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        b69 b69Var = this.a;
        TextView textView = b69Var.x;
        sn8 sn8Var = b69Var.w;
        isf isfVar = b69Var.r;
        getLocationOnScreen(b69Var.Z);
        int i5 = b69Var.L.a;
        int width = getWidth();
        ex5 ex5Var = b69Var.L;
        int h = nu8.h(width - ex5Var.a, ex5Var.c, 2, i5);
        int height = ((getHeight() - b69Var.L.d) - nm.M(16.0f)) - (b69Var.c() ? sn8Var.getMeasuredHeight() : 0);
        sn8Var.layout(h - (sn8Var.getMeasuredWidth() / 2), height, ((sn8Var.getMeasuredWidth() + 1) / 2) + h, sn8Var.getMeasuredHeight() + height);
        int M = nm.M(36.0f) + Math.max(b69Var.L.b, nm.m);
        textView.layout(h - (textView.getMeasuredWidth() / 2), M, ((textView.getMeasuredWidth() + 1) / 2) + h, textView.getMeasuredHeight() + M);
        b69Var.d();
        int measuredHeight = (textView.getVisibility() == 0 ? textView.getMeasuredHeight() + nm.M(12.0f) : 0) + nm.M(24.0f) + Math.max(b69Var.L.b, nm.m);
        int max = Math.max(measuredHeight, Math.min(Math.max(measuredHeight, (height - nm.M(24.0f)) - isfVar.getMeasuredHeight()), (getHeight() - isfVar.getMeasuredHeight()) / 2));
        int measuredWidth = h - (isfVar.getMeasuredWidth() / 2);
        isfVar.layout(measuredWidth, max, isfVar.getMeasuredWidth() + measuredWidth, isfVar.getMeasuredHeight() + max);
        b69Var.s.layout(0, 0, getWidth(), getHeight());
        b69Var.n.layout(0, 0, getWidth(), getHeight());
        vm0.d(b69Var.I, this);
        b69Var.e();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        setMeasuredDimension(size, size2);
        b69 b69Var = this.a;
        isf isfVar = b69Var.r;
        ex5 ex5Var = b69Var.L;
        int max = Math.max(1, (size - ex5Var.a) - ex5Var.c);
        b69Var.w.measure(View.MeasureSpec.makeMeasureSpec(Math.max(1, max - nm.M(24.0f)), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(nm.M(60.0f), TLObject.FLAG_30));
        TextView textView = b69Var.x;
        textView.measure(View.MeasureSpec.makeMeasureSpec(Math.max(1, max - nm.M(48.0f)), TLObject.FLAG_31), 0);
        int min = Math.min(nm.M(420.0f), Math.max(1, max - nm.M(24.0f)));
        int max2 = Math.max(1, (((size2 - Math.max(b69Var.L.b, nm.m)) - b69Var.L.d) - nm.M(b69Var.c() ? 120.0f : 48.0f)) - (textView.getVisibility() == 0 ? textView.getMeasuredHeight() + nm.M(12.0f) : 0));
        isfVar.measure(View.MeasureSpec.makeMeasureSpec(min, TLObject.FLAG_30), 0);
        if (isfVar.getMeasuredHeight() > max2) {
            int paddingRight = isfVar.getPaddingRight() + isfVar.getPaddingLeft();
            int paddingBottom = isfVar.getPaddingBottom() + isfVar.getPaddingTop();
            isfVar.measure(View.MeasureSpec.makeMeasureSpec(Math.max(1, Math.round((Math.max(0, max2 - paddingBottom) * (min - paddingRight)) / Math.max(1, isfVar.getMeasuredHeight() - paddingBottom)) + paddingRight), TLObject.FLAG_30), 0);
        }
        b69Var.s.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
        b69Var.n.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
    }
}
