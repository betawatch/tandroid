// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public abstract class yaf {
    /* JADX WARN: Removed duplicated region for block: B:18:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object a(fz8 fz8Var, yg4 yg4Var, oz2 oz2Var) {
        ez8 ez8Var;
        int i;
        try {
            if (oz2Var instanceof ez8) {
                ez8Var = (ez8) oz2Var;
                int i2 = ez8Var.c;
                if ((i2 & TLObject.FLAG_31) != 0) {
                    ez8Var.c = i2 - TLObject.FLAG_31;
                    Object obj = ez8Var.b;
                    i = ez8Var.c;
                    if (i != 0) {
                        jcf.b(obj);
                        if (ez8Var.getContext().get(nm5.c) != fz8Var) {
                            cub.b("awaitClose() can only be invoked from the producer context");
                            return null;
                        }
                        ez8Var.a = yg4Var;
                        ez8Var.c = 1;
                        gc1 gc1Var = new gc1(1, m4f.a(ez8Var));
                        gc1Var.s();
                        fz8Var.S(new v43(gc1Var, (byte) 1));
                        Object q = gc1Var.q();
                        j03 j03Var = j03.a;
                        if (q == j03Var) {
                            return j03Var;
                        }
                    } else {
                        if (i != 1) {
                            cub.b("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        yg4Var = ez8Var.a;
                        jcf.b(obj);
                    }
                    yg4Var.invoke();
                    return emc.a;
                }
            }
            if (i != 0) {
            }
            yg4Var.invoke();
            return emc.a;
        } catch (Throwable th) {
            yg4Var.invoke();
            throw th;
        }
        ez8Var = new ez8(oz2Var);
        Object obj2 = ez8Var.b;
        i = ez8Var.c;
    }
}
