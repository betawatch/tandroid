// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final class waa extends View {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yaa b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ waa(yaa yaaVar, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = yaaVar;
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        byte b = this.a;
        yaa yaaVar = this.b;
        switch (b) {
            case 0:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(ul.M(yaaVar.d.e), TLObject.FLAG_30));
                break;
            default:
                cba cbaVar = yaaVar.d;
                int i3 = cbaVar.y.J;
                if (i3 >= cbaVar.r.getPaddingTop() && !cbaVar.S) {
                    i3 = 0;
                }
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(i3, TLObject.FLAG_30));
                break;
        }
    }
}
