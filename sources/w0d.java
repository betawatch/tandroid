// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public final class w0d extends View {
    public final /* synthetic */ byte a;
    public final /* synthetic */ k1d b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ w0d(k1d k1dVar, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = k1dVar;
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        byte b = this.a;
        k1d k1dVar = this.b;
        switch (b) {
            case 0:
                int size = View.MeasureSpec.getSize(i);
                k1dVar.f0.measure(View.MeasureSpec.makeMeasureSpec(Math.max(0, size - bm.M(24.0f)), TLObject.FLAG_30), 0);
                setMeasuredDimension(size, bm.M(36.0f) + k1dVar.f0.getMeasuredHeight());
                break;
            default:
                k1dVar.e.measure(i, 0);
                setMeasuredDimension(View.MeasureSpec.getSize(i), k1dVar.e.getMeasuredHeight());
                break;
        }
    }
}
