// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class we0 implements oy2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ we0(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // oy2
    public final void accept(Object obj) {
        boolean z;
        byte b = this.a;
        byte b2 = 0;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                xe0 xe0Var = (xe0) obj3;
                se0 se0Var = (se0) obj2;
                ye0[] ye0VarArr = se0Var.i;
                ue0 ue0Var = se0Var.j;
                if (!xe0Var.I) {
                    if (!(obj instanceof TLRPC.UserFull)) {
                        if (obj instanceof TLRPC.ChatFull) {
                            xe0Var.a(se0.a((TLRPC.Chat) ue0Var.c, (TLRPC.ChatFull) obj, ye0VarArr));
                            break;
                        }
                    } else {
                        xe0Var.a(se0.c((TLRPC.User) ue0Var.c, (TLRPC.UserFull) obj, ye0VarArr));
                        break;
                    }
                }
                break;
            case 1:
                kyc kycVar = (kyc) obj2;
                if (((bl0) obj3).a == 0) {
                    cn.g3(new iq0(kycVar, b2));
                    break;
                }
                break;
            case 2:
                sq0 sq0Var = (sq0) obj2;
                if (((bl0) obj3).a == 0) {
                    cn.g3(new h00(sq0Var, (byte) 19));
                    break;
                }
                break;
            case 3:
                ((xub) obj3).p0((vn8) obj2, (Integer) obj);
                break;
            case 4:
                g55 g55Var = (g55) obj2;
                int i = ((bl0) obj3).a;
                z = i == 0;
                cn.g3(new f57((Object) g55Var, z, (Object) (z ? null : yk0.i(i)), (byte) 28));
                break;
            default:
                ej2 ej2Var = (ej2) obj2;
                int i2 = ((bl0) obj3).a;
                z = i2 == 0;
                cn.g3(new f57((Object) ej2Var, z, (Object) (z ? null : yk0.i(i2)), (byte) 29));
                break;
        }
    }
}
