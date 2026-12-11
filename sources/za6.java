// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class za6 extends rd0 {
    public final /* synthetic */ m91 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public za6(m91 m91Var, Context context) {
        super(context, false);
        this.e = m91Var;
    }

    @Override // rd0, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(am.M(Math.min(3, ((bb6) this.e.d).x) == 0 ? 0 : kq1.j(r4, 1, 20, 32)), TLObject.FLAG_30), i2);
    }
}
