// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public abstract class x8f {
    /* JADX WARN: Removed duplicated region for block: B:18:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object a(y9c y9cVar, yb3 yb3Var, Throwable th, v03 v03Var) {
        gu4 gu4Var;
        int i;
        try {
            if (v03Var instanceof gu4) {
                gu4Var = (gu4) v03Var;
                int i2 = gu4Var.c;
                if ((i2 & TLObject.FLAG_31) != 0) {
                    gu4Var.c = i2 - TLObject.FLAG_31;
                    Object obj = gu4Var.b;
                    i = gu4Var.c;
                    if (i != 0) {
                        wjf.b(obj);
                        gu4Var.a = th;
                        gu4Var.c = 1;
                        Object a = yb3Var.a(y9cVar, th, gu4Var);
                        Object obj2 = r13.a;
                        if (a == obj2) {
                            return obj2;
                        }
                    } else {
                        if (i != 1) {
                            wzb.b("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        th = gu4Var.a;
                        wjf.b(obj);
                    }
                    return fsc.a;
                }
            }
            if (i != 0) {
            }
            return fsc.a;
        } catch (Throwable th2) {
            if (th != null && th != th2) {
                v6f.a(th2, th);
            }
            throw th2;
        }
        gu4Var = new gu4(v03Var);
        Object obj3 = gu4Var.b;
        i = gu4Var.c;
    }
}
