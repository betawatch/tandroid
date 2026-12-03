// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class z95 implements iic {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dd5 b;

    public /* synthetic */ z95(dd5 dd5Var, byte b) {
        this.a = b;
        this.b = dd5Var;
    }

    @Override // iic
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        dd5 dd5Var = this.b;
        TLRPC.Updates updates = (TLRPC.Updates) obj;
        switch (b) {
            case 0:
                if (updates != null) {
                    yg7.s1(dd5Var.j1.a).X3(updates, false);
                } else {
                    dd5Var.getClass();
                }
                ol.d3(new q95(dd5Var, (byte) 8));
                break;
            default:
                if (updates != null) {
                    yg7.s1(dd5Var.j1.a).X3(updates, false);
                    break;
                }
                break;
        }
    }
}
