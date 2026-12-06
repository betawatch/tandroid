// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final class xd6 extends xfc {
    public static final /* synthetic */ int b = 0;

    static {
        xfc.h(new xd6());
    }

    @Override // xfc
    public final void b(View view, yfc yfcVar, boolean z, hhc hhcVar, mhc mhcVar) {
        ((yd6) view).set((de6) yfcVar.H);
    }

    @Override // xfc
    public final View d(Context context, ce9 ce9Var, int i, nvb nvbVar) {
        yd6 yd6Var = new yd6(i, context, false);
        yd6Var.setLayoutParams(new qe9(-2, -2));
        return yd6Var;
    }

    @Override // xfc
    public final boolean e(yfc yfcVar, yfc yfcVar2) {
        return yfcVar.H == yfcVar2.H;
    }
}
