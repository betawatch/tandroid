// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public abstract class xve {
    /* JADX WARN: Removed duplicated region for block: B:18:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object a(wzb wzbVar, ga3 ga3Var, Throwable th, gz2 gz2Var) {
        zp4 zp4Var;
        int i;
        try {
            if (gz2Var instanceof zp4) {
                zp4Var = (zp4) gz2Var;
                int i2 = zp4Var.c;
                if ((i2 & TLObject.FLAG_31) != 0) {
                    zp4Var.c = i2 - TLObject.FLAG_31;
                    Object obj = zp4Var.b;
                    i = zp4Var.c;
                    if (i != 0) {
                        f7f.b(obj);
                        zp4Var.a = th;
                        zp4Var.c = 1;
                        Object a = ga3Var.a(wzbVar, th, zp4Var);
                        Object obj2 = c03.a;
                        if (a == obj2) {
                            return obj2;
                        }
                    } else {
                        if (i != 1) {
                            bqb.d("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        th = zp4Var.a;
                        f7f.b(obj);
                    }
                    return whc.a;
                }
            }
            if (i != 0) {
            }
            return whc.a;
        } catch (Throwable th2) {
            if (th != null && th != th2) {
                ute.a(th2, th);
            }
            throw th2;
        }
        zp4Var = new zp4(gz2Var);
        Object obj3 = zp4Var.b;
        i = zp4Var.c;
    }
}
