// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class vb6 extends sd0 {
    public final /* synthetic */ p91 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vb6(p91 p91Var, Context context) {
        super(context, false);
        this.e = p91Var;
    }

    @Override // sd0, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(bm.M(Math.min(3, ((xb6) this.e.d).x) == 0 ? 0 : ds1.l(r4, 1, 20, 32)), TLObject.FLAG_30), i2);
    }
}
