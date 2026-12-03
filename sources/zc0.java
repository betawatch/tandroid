// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zc0 implements lv2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ zc0(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // lv2
    public final void accept(Object obj) {
        boolean z;
        byte b = this.a;
        byte b2 = 0;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                ad0 ad0Var = (ad0) obj3;
                vc0 vc0Var = (vc0) obj2;
                bd0[] bd0VarArr = vc0Var.i;
                xc0 xc0Var = vc0Var.j;
                if (!ad0Var.F) {
                    if (!(obj instanceof TLRPC.UserFull)) {
                        if (obj instanceof TLRPC.ChatFull) {
                            ad0Var.a(vc0.a((TLRPC.Chat) xc0Var.c, (TLRPC.ChatFull) obj, bd0VarArr));
                            break;
                        }
                    } else {
                        ad0Var.a(vc0.c((TLRPC.User) xc0Var.c, (TLRPC.UserFull) obj, bd0VarArr));
                        break;
                    }
                }
                break;
            case 1:
                pic picVar = (pic) obj2;
                if (((ej0) obj3).a == 0) {
                    ol.d3(new go0(picVar, b2));
                    break;
                }
                break;
            case 2:
                qo0 qo0Var = (qo0) obj2;
                if (((ej0) obj3).a == 0) {
                    ol.d3(new e00(qo0Var, (byte) 17));
                    break;
                }
                break;
            case 3:
                ((rgb) obj3).x0((zb8) obj2, (Integer) obj);
                break;
            case 4:
                qy4 qy4Var = (qy4) obj2;
                int i = ((ej0) obj3).a;
                z = i == 0;
                ol.d3(new rv6((Object) qy4Var, z, (Object) (z ? null : aj0.i(i)), (byte) 24));
                break;
            default:
                gg2 gg2Var = (gg2) obj2;
                int i2 = ((ej0) obj3).a;
                z = i2 == 0;
                ol.d3(new rv6((Object) gg2Var, z, (Object) (z ? null : aj0.i(i2)), (byte) 25));
                break;
        }
    }
}
