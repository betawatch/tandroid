// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public final class y0d extends w1d {
    public final /* synthetic */ k1d m0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y0d(k1d k1dVar, Context context) {
        super(context);
        this.m0 = k1dVar;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, 0);
        k1d k1dVar = this.m0;
        if (k1dVar.r <= 0 || getMeasuredHeight() <= k1dVar.r) {
            return;
        }
        int paddingRight = getPaddingRight() + getPaddingLeft();
        int paddingBottom = getPaddingBottom() + getPaddingTop();
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(paddingRight + ((int) ((getMeasuredWidth() - paddingRight) * (Math.max(0, k1dVar.r - paddingBottom) / Math.max(1, getMeasuredHeight() - paddingBottom)))), TLObject.FLAG_30), 0);
    }

    @Override // w1d
    public final void setStickerStyle(float[] fArr) {
        super.setStickerStyle(fArr);
        k1d k1dVar = this.m0;
        k1dVar.d1(k1dVar.F0);
        k1dVar.e1(fArr);
    }
}
