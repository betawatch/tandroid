// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wd0 implements lx2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ wd0(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // lx2
    public final void accept(Object obj) {
        boolean z;
        byte b = this.a;
        byte b2 = 0;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                xd0 xd0Var = (xd0) obj3;
                sd0 sd0Var = (sd0) obj2;
                yd0[] yd0VarArr = sd0Var.i;
                ud0 ud0Var = sd0Var.j;
                if (!xd0Var.I) {
                    if (!(obj instanceof TLRPC.UserFull)) {
                        if (obj instanceof TLRPC.ChatFull) {
                            xd0Var.a(sd0.a((TLRPC.Chat) ud0Var.c, (TLRPC.ChatFull) obj, yd0VarArr));
                            break;
                        }
                    } else {
                        xd0Var.a(sd0.c((TLRPC.User) ud0Var.c, (TLRPC.UserFull) obj, yd0VarArr));
                        break;
                    }
                }
                break;
            case 1:
                yvc yvcVar = (yvc) obj2;
                if (((bk0) obj3).a == 0) {
                    cm.f3(new ip0(yvcVar, b2));
                    break;
                }
                break;
            case 2:
                sp0 sp0Var = (sp0) obj2;
                if (((bk0) obj3).a == 0) {
                    cm.f3(new a00(sp0Var, (byte) 17));
                    break;
                }
                break;
            case 3:
                ((vsb) obj3).p0((jm8) obj2, (Integer) obj);
                break;
            case 4:
                c45 c45Var = (c45) obj2;
                int i = ((bk0) obj3).a;
                z = i == 0;
                cm.f3(new w37((Object) c45Var, z, (Object) (z ? null : yj0.i(i)), (byte) 27));
                break;
            default:
                ai2 ai2Var = (ai2) obj2;
                int i2 = ((bk0) obj3).a;
                z = i2 == 0;
                cm.f3(new w37((Object) ai2Var, z, (Object) (z ? null : yj0.i(i2)), (byte) 28));
                break;
        }
    }
}
