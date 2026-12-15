// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public final class y0d extends View {
    public final /* synthetic */ byte a;
    public final /* synthetic */ m1d b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ y0d(m1d m1dVar, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = m1dVar;
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        byte b = this.a;
        m1d m1dVar = this.b;
        switch (b) {
            case 0:
                int size = View.MeasureSpec.getSize(i);
                m1dVar.f0.measure(View.MeasureSpec.makeMeasureSpec(Math.max(0, size - bm.M(24.0f)), TLObject.FLAG_30), 0);
                setMeasuredDimension(size, bm.M(36.0f) + m1dVar.f0.getMeasuredHeight());
                break;
            default:
                m1dVar.e.measure(i, 0);
                setMeasuredDimension(View.MeasureSpec.getSize(i), m1dVar.e.getMeasuredHeight());
                break;
        }
    }
}
