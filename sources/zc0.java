// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
                qic qicVar = (qic) obj2;
                if (((ej0) obj3).a == 0) {
                    ol.d3(new go0(qicVar, b2));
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
                ((sgb) obj3).x0((ac8) obj2, (Integer) obj);
                break;
            case 4:
                ry4 ry4Var = (ry4) obj2;
                int i = ((ej0) obj3).a;
                z = i == 0;
                ol.d3(new sv6((Object) ry4Var, z, (Object) (z ? null : aj0.i(i)), (byte) 24));
                break;
            default:
                gg2 gg2Var = (gg2) obj2;
                int i2 = ((ej0) obj3).a;
                z = i2 == 0;
                ol.d3(new sv6((Object) gg2Var, z, (Object) (z ? null : aj0.i(i2)), (byte) 25));
                break;
        }
    }
}
