// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public abstract class x4f {
    /* JADX WARN: Removed duplicated region for block: B:18:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object a(ov8 ov8Var, hg4 hg4Var, cz2 cz2Var) {
        nv8 nv8Var;
        int i;
        try {
            if (cz2Var instanceof nv8) {
                nv8Var = (nv8) cz2Var;
                int i2 = nv8Var.c;
                if ((i2 & TLObject.FLAG_31) != 0) {
                    nv8Var.c = i2 - TLObject.FLAG_31;
                    Object obj = nv8Var.b;
                    i = nv8Var.c;
                    if (i != 0) {
                        i6f.b(obj);
                        if (nv8Var.getContext().get(zj5.c) != ov8Var) {
                            fpb.c("awaitClose() can only be invoked from the producer context");
                            return null;
                        }
                        nv8Var.a = hg4Var;
                        nv8Var.c = 1;
                        bc1 bc1Var = new bc1(1, lye.a(nv8Var));
                        bc1Var.s();
                        ov8Var.S(new i43(bc1Var, (byte) 1));
                        Object q = bc1Var.q();
                        xz2 xz2Var = xz2.a;
                        if (q == xz2Var) {
                            return xz2Var;
                        }
                    } else {
                        if (i != 1) {
                            fpb.c("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        hg4Var = nv8Var.a;
                        i6f.b(obj);
                    }
                    hg4Var.invoke();
                    return chc.a;
                }
            }
            if (i != 0) {
            }
            hg4Var.invoke();
            return chc.a;
        } catch (Throwable th) {
            hg4Var.invoke();
            throw th;
        }
        nv8Var = new nv8(cz2Var);
        Object obj2 = nv8Var.b;
        i = nv8Var.c;
    }
}
