// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public abstract class z0f {
    /* JADX WARN: Removed duplicated region for block: B:18:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object a(hs8 hs8Var, ce4 ce4Var, lx2 lx2Var) {
        gs8 gs8Var;
        int i;
        try {
            if (lx2Var instanceof gs8) {
                gs8Var = (gs8) lx2Var;
                int i2 = gs8Var.c;
                if ((i2 & TLObject.FLAG_31) != 0) {
                    gs8Var.c = i2 - TLObject.FLAG_31;
                    Object obj = gs8Var.b;
                    i = gs8Var.c;
                    if (i != 0) {
                        e2f.b(obj);
                        if (gs8Var.getContext().get(sh5.c) != hs8Var) {
                            llb.g("awaitClose() can only be invoked from the producer context");
                            return null;
                        }
                        gs8Var.a = ce4Var;
                        gs8Var.c = 1;
                        xa1 xa1Var = new xa1(1, pue.a(gs8Var));
                        xa1Var.s();
                        hs8Var.S(new q23(xa1Var, (byte) 1));
                        Object q = xa1Var.q();
                        gy2 gy2Var = gy2.a;
                        if (q == gy2Var) {
                            return gy2Var;
                        }
                    } else {
                        if (i != 1) {
                            llb.g("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        ce4Var = gs8Var.a;
                        e2f.b(obj);
                    }
                    ce4Var.invoke();
                    return edc.a;
                }
            }
            if (i != 0) {
            }
            ce4Var.invoke();
            return edc.a;
        } catch (Throwable th) {
            ce4Var.invoke();
            throw th;
        }
        gs8Var = new gs8(lx2Var);
        Object obj2 = gs8Var.b;
        i = gs8Var.c;
    }
}
