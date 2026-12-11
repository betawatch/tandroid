// default package

import android.content.Context;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class z6e extends k43 {
    public final zl7 b;

    public z6e(zl7 zl7Var) {
        super((byte) 4);
        this.b = zl7Var;
    }

    @Override // k43
    public final Object a(Object obj) {
        xr5 xr5Var = (xr5) obj;
        Context b = this.b.b();
        m55.b.getClass();
        return new xpe(xr5Var, f65.a(b) >= 204700000 ? new bxc(b, xr5Var) : new z41(b, xr5Var), zif.c());
    }
}
