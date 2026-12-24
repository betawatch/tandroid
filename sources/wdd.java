// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final class wdd extends ved {
    public final /* synthetic */ ied q0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wdd(ied iedVar, Context context) {
        super(context);
        this.q0 = iedVar;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, 0);
        ied iedVar = this.q0;
        if (iedVar.r <= 0 || getMeasuredHeight() <= iedVar.r) {
            return;
        }
        int paddingRight = getPaddingRight() + getPaddingLeft();
        int paddingBottom = getPaddingBottom() + getPaddingTop();
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(paddingRight + ((int) ((getMeasuredWidth() - paddingRight) * (Math.max(0, iedVar.r - paddingBottom) / Math.max(1, getMeasuredHeight() - paddingBottom)))), TLObject.FLAG_30), 0);
    }

    @Override // ved
    public final void setStickerStyle(float[] fArr) {
        super.setStickerStyle(fArr);
        ied iedVar = this.q0;
        iedVar.k1(iedVar.I0);
        iedVar.l1(fArr);
    }
}
