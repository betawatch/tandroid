// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class ytb extends pwa {
    public final lp3 U;
    public final /* synthetic */ wtb V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ytb(Context context, wtb wtbVar) {
        super(context, null);
        this.V = wtbVar;
        this.U = new lp3((byte) 8);
    }

    @Override // pwa
    public final boolean H() {
        return false;
    }

    @Override // pwa
    public final boolean I() {
        return false;
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view != this.V) {
            return super.drawChild(canvas, view, j);
        }
        canvas.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), uv7.d4, 31);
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
        wtb wtbVar = this.V;
        wtbVar.measure(makeMeasureSpec, i2);
        setMeasuredDimension(View.MeasureSpec.getSize(i), wtbVar.getMeasuredHeight() + bm.M(24.0f));
    }
}
