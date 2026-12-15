// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class vtb extends nwa {
    public final lp3 U;
    public final /* synthetic */ ttb V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vtb(Context context, ttb ttbVar) {
        super(context, null);
        this.V = ttbVar;
        this.U = new lp3((byte) 8);
    }

    @Override // nwa
    public final boolean H() {
        return false;
    }

    @Override // nwa
    public final boolean I() {
        return false;
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view != this.V) {
            return super.drawChild(canvas, view, j);
        }
        canvas.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), sv7.d4, 31);
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.save();
        RectF rectF = bm.P;
        rectF.set(0.0f, 0.0f, bm.M(45.0f), getHeight());
        this.U.q(canvas, rectF, 0, 1.0f);
        canvas.restore();
        canvas.restore();
        return drawChild;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(bm.q.x, TLObject.FLAG_30);
        ttb ttbVar = this.V;
        ttbVar.measure(makeMeasureSpec, i2);
        setMeasuredDimension(View.MeasureSpec.getSize(i), ttbVar.getMeasuredHeight() + bm.M(24.0f));
    }
}
