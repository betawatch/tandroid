// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class yka extends View {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ala b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ yka(ala alaVar, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = alaVar;
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        byte b = this.a;
        ala alaVar = this.b;
        switch (b) {
            case 0:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(an.M(alaVar.d.e), TLObject.FLAG_30));
                break;
            default:
                ela elaVar = alaVar.d;
                int i3 = elaVar.y.J;
                if (i3 >= elaVar.r.getPaddingTop() && !elaVar.V) {
                    i3 = 0;
                }
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(i3, TLObject.FLAG_30));
                break;
        }
    }
}
