// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final class wba extends View {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yba b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ wba(yba ybaVar, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = ybaVar;
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        byte b = this.a;
        yba ybaVar = this.b;
        switch (b) {
            case 0:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(nm.M(ybaVar.d.e), TLObject.FLAG_30));
                break;
            default:
                cca ccaVar = ybaVar.d;
                int i3 = ccaVar.y.J;
                if (i3 >= ccaVar.r.getPaddingTop() && !ccaVar.V) {
                    i3 = 0;
                }
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(i3, TLObject.FLAG_30));
                break;
        }
    }
}
