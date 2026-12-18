// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class z1c extends l4b {
    public final re3 a0;
    public final /* synthetic */ x1c b0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z1c(Context context, x1c x1cVar) {
        super(context, null);
        this.b0 = x1cVar;
        this.a0 = new re3((byte) 12);
    }

    @Override // l4b
    public final boolean H() {
        return false;
    }

    @Override // l4b
    public final boolean I() {
        return false;
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view != this.b0) {
            return super.drawChild(canvas, view, j);
        }
        canvas.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), v18.d4, 31);
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.save();
        RectF rectF = cm.P;
        rectF.set(0.0f, 0.0f, cm.M(45.0f), getHeight());
        this.a0.n(canvas, rectF, 0, 1.0f);
        canvas.restore();
        canvas.restore();
        return drawChild;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(cm.q.x, TLObject.FLAG_30);
        x1c x1cVar = this.b0;
        x1cVar.measure(makeMeasureSpec, i2);
        setMeasuredDimension(View.MeasureSpec.getSize(i), x1cVar.getMeasuredHeight() + cm.M(24.0f));
    }
}
