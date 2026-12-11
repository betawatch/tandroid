// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class zrb extends bva {
    public final wo3 T;
    public final /* synthetic */ xrb U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zrb(Context context, xrb xrbVar) {
        super(context, null);
        this.U = xrbVar;
        this.T = new wo3((byte) 8);
    }

    @Override // bva
    public final boolean H() {
        return false;
    }

    @Override // bva
    public final boolean I() {
        return false;
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view != this.U) {
            return super.drawChild(canvas, view, j);
        }
        canvas.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), ru7.d4, 31);
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.save();
        RectF rectF = am.P;
        rectF.set(0.0f, 0.0f, am.M(45.0f), getHeight());
        this.T.r(canvas, rectF, 0, 1.0f);
        canvas.restore();
        canvas.restore();
        return drawChild;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(am.q.x, TLObject.FLAG_30);
        xrb xrbVar = this.U;
        xrbVar.measure(makeMeasureSpec, i2);
        setMeasuredDimension(View.MeasureSpec.getSize(i), xrbVar.getMeasuredHeight() + am.M(24.0f));
    }
}
