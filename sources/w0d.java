// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final class w0d extends u1d {
    public final /* synthetic */ i1d m0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w0d(i1d i1dVar, Context context) {
        super(context);
        this.m0 = i1dVar;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, 0);
        i1d i1dVar = this.m0;
        if (i1dVar.r <= 0 || getMeasuredHeight() <= i1dVar.r) {
            return;
        }
        int paddingRight = getPaddingRight() + getPaddingLeft();
        int paddingBottom = getPaddingBottom() + getPaddingTop();
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(paddingRight + ((int) ((getMeasuredWidth() - paddingRight) * (Math.max(0, i1dVar.r - paddingBottom) / Math.max(1, getMeasuredHeight() - paddingBottom)))), TLObject.FLAG_30), 0);
    }

    @Override // u1d
    public final void setStickerStyle(float[] fArr) {
        super.setStickerStyle(fArr);
        i1d i1dVar = this.m0;
        i1dVar.d1(i1dVar.F0);
        i1dVar.e1(fArr);
    }
}
