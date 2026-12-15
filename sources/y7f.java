// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public abstract class y7f {
    /* JADX WARN: Removed duplicated region for block: B:18:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object a(nx8 nx8Var, ah4 ah4Var, rz2 rz2Var) {
        mx8 mx8Var;
        int i;
        try {
            if (rz2Var instanceof mx8) {
                mx8Var = (mx8) rz2Var;
                int i2 = mx8Var.c;
                if ((i2 & TLObject.FLAG_31) != 0) {
                    mx8Var.c = i2 - TLObject.FLAG_31;
                    Object obj = mx8Var.b;
                    i = mx8Var.c;
                    if (i != 0) {
                        a9f.b(obj);
                        if (mx8Var.getContext().get(zl5.c) != nx8Var) {
                            prb.b("awaitClose() can only be invoked from the producer context");
                            return null;
                        }
                        mx8Var.a = ah4Var;
                        mx8Var.c = 1;
                        jc1 jc1Var = new jc1(1, d1f.a(mx8Var));
                        jc1Var.s();
                        nx8Var.S(new z43(jc1Var, (byte) 1));
                        Object q = jc1Var.q();
                        m03 m03Var = m03.a;
                        if (q == m03Var) {
                            return m03Var;
                        }
                    } else {
                        if (i != 1) {
                            prb.b("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        ah4Var = mx8Var.a;
                        a9f.b(obj);
                    }
                    ah4Var.invoke();
                    return mjc.a;
                }
            }
            if (i != 0) {
            }
            ah4Var.invoke();
            return mjc.a;
        } catch (Throwable th) {
            ah4Var.invoke();
            throw th;
        }
        mx8Var = new mx8(rz2Var);
        Object obj2 = mx8Var.b;
        i = mx8Var.c;
    }
}
