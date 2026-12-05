// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public abstract class zue {
    /* JADX WARN: Removed duplicated region for block: B:18:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object a(vyb vybVar, w93 w93Var, Throwable th, wy2 wy2Var) {
        rp4 rp4Var;
        int i;
        try {
            if (wy2Var instanceof rp4) {
                rp4Var = (rp4) wy2Var;
                int i2 = rp4Var.c;
                if ((i2 & TLObject.FLAG_31) != 0) {
                    rp4Var.c = i2 - TLObject.FLAG_31;
                    Object obj = rp4Var.b;
                    i = rp4Var.c;
                    if (i != 0) {
                        e6f.b(obj);
                        rp4Var.a = th;
                        rp4Var.c = 1;
                        Object a = w93Var.a(vybVar, th, rp4Var);
                        Object obj2 = sz2.a;
                        if (a == obj2) {
                            return obj2;
                        }
                    } else {
                        if (i != 1) {
                            xob.c("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        th = rp4Var.a;
                        e6f.b(obj);
                    }
                    return vgc.a;
                }
            }
            if (i != 0) {
            }
            return vgc.a;
        } catch (Throwable th2) {
            if (th != null && th != th2) {
                wse.a(th2, th);
            }
            throw th2;
        }
        rp4Var = new rp4(wy2Var);
        Object obj3 = rp4Var.b;
        i = rp4Var.c;
    }
}
