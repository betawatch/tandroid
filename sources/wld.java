// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class wld extends c5b {
    public final s63 a0;
    public final /* synthetic */ uld b0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wld(Context context, uld uldVar) {
        super(context, null);
        this.b0 = uldVar;
        this.a0 = new s63((byte) 13);
    }

    @Override // c5b
    public final boolean H() {
        return false;
    }

    @Override // c5b
    public final boolean I() {
        return false;
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view != this.b0) {
            return super.drawChild(canvas, view, j);
        }
        canvas.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), q28.d4, 31);
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.save();
        RectF rectF = an.P;
        rectF.set(0.0f, 0.0f, an.M(45.0f), getHeight());
        this.a0.l(canvas, rectF, 0, 1.0f);
        canvas.restore();
        canvas.restore();
        return drawChild;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(an.q.x, TLObject.FLAG_30);
        uld uldVar = this.b0;
        uldVar.measure(makeMeasureSpec, i2);
        setMeasuredDimension(View.MeasureSpec.getSize(i), uldVar.getMeasuredHeight() + an.M(24.0f));
    }
}
