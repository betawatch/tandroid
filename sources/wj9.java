// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class wj9 extends xfc {
    static {
        xfc.h(new wj9());
    }

    public static yfc i(String str) {
        yfc L = yfc.L(wj9.class);
        L.m = str;
        return L;
    }

    @Override // xfc
    public final void b(View view, yfc yfcVar, boolean z, hhc hhcVar, mhc mhcVar) {
        ((xj9) view).set(yfcVar.m);
    }

    @Override // xfc
    public final View d(Context context, ce9 ce9Var, int i, nvb nvbVar) {
        return new xj9(context, nvbVar);
    }
}
