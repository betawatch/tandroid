// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class xb6 extends sd0 {
    public final /* synthetic */ p91 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xb6(p91 p91Var, Context context) {
        super(context, false);
        this.e = p91Var;
    }

    @Override // sd0, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(bm.M(Math.min(3, ((zb6) this.e.d).x) == 0 ? 0 : ds1.l(r4, 1, 20, 32)), TLObject.FLAG_30), i2);
    }
}
