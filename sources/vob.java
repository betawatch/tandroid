// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class vob extends wra {
    public final un3 m0;
    public final /* synthetic */ atb n0;
    public final /* synthetic */ tob o0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vob(Context context, atb atbVar, tob tobVar) {
        super(context, null);
        this.n0 = atbVar;
        this.o0 = tobVar;
        this.m0 = new un3((byte) 8);
    }

    @Override // wra
    public final boolean O() {
        return false;
    }

    @Override // wra
    public final boolean P() {
        return false;
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view != this.o0) {
            return super.drawChild(canvas, view, j);
        }
        canvas.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), or7.d4, 31);
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.save();
        RectF rectF = gl.P;
        rectF.set(0.0f, 0.0f, gl.M(45.0f), getHeight());
        this.m0.s(canvas, rectF, 0, 1.0f);
        canvas.restore();
        canvas.restore();
        return drawChild;
    }

    @Override // wra
    public final atb getResourceProvider() {
        return this.n0;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(gl.q.x, TLObject.FLAG_30);
        tob tobVar = this.o0;
        tobVar.measure(makeMeasureSpec, i2);
        setMeasuredDimension(View.MeasureSpec.getSize(i), tobVar.getMeasuredHeight() + gl.M(24.0f));
    }
}
