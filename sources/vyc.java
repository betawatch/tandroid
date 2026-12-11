// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final class vyc extends tzc {
    public final /* synthetic */ hzc m0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vyc(hzc hzcVar, Context context) {
        super(context);
        this.m0 = hzcVar;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, 0);
        hzc hzcVar = this.m0;
        if (hzcVar.r <= 0 || getMeasuredHeight() <= hzcVar.r) {
            return;
        }
        int paddingRight = getPaddingRight() + getPaddingLeft();
        int paddingBottom = getPaddingBottom() + getPaddingTop();
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(paddingRight + ((int) ((getMeasuredWidth() - paddingRight) * (Math.max(0, hzcVar.r - paddingBottom) / Math.max(1, getMeasuredHeight() - paddingBottom)))), TLObject.FLAG_30), 0);
    }

    @Override // tzc
    public final void setStickerStyle(float[] fArr) {
        super.setStickerStyle(fArr);
        hzc hzcVar = this.m0;
        hzcVar.d1(hzcVar.F0);
        hzcVar.e1(fArr);
    }
}
