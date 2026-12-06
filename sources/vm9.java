// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final class vm9 extends xfc {
    public static final /* synthetic */ int b = 0;

    static {
        xfc.h(new vm9());
    }

    @Override // xfc
    public final void b(View view, yfc yfcVar, boolean z, hhc hhcVar, mhc mhcVar) {
        wm9 wm9Var = (wm9) view;
        ql0 ql0Var = (ql0) yfcVar.H;
        no9 no9Var = (no9) yfcVar.I;
        wm9Var.a = ql0Var;
        wm9Var.w = no9Var;
        wm9Var.x = fg6.a0;
        wm9Var.c(ql0Var);
    }

    @Override // xfc
    public final View d(Context context, ce9 ce9Var, int i, nvb nvbVar) {
        return new wm9(context, nvbVar);
    }

    @Override // xfc
    public final boolean f() {
        return false;
    }
}
