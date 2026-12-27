// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final class yla extends View {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ama b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ yla(ama amaVar, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = amaVar;
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        byte b = this.a;
        ama amaVar = this.b;
        switch (b) {
            case 0:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(an.M(amaVar.d.e), TLObject.FLAG_30));
                break;
            default:
                ema emaVar = amaVar.d;
                int i3 = emaVar.y.J;
                if (i3 >= emaVar.r.getPaddingTop() && !emaVar.V) {
                    i3 = 0;
                }
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(i3, TLObject.FLAG_30));
                break;
        }
    }
}
