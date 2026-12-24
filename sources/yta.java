// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class yta {
    public final yua a;
    public final yua b;

    public yta(yua yuaVar, yua yuaVar2) {
        yuaVar.getClass();
        yuaVar2.getClass();
        this.a = yuaVar;
        this.b = yuaVar2;
    }

    public final double a() {
        Double d = this.a.d();
        if (d != null) {
            double doubleValue = d.doubleValue();
            if (0.0d <= doubleValue && doubleValue <= 1.0d) {
                return doubleValue;
            }
        }
        Double d2 = this.b.d();
        if (d2 != null) {
            double doubleValue2 = d2.doubleValue();
            if (0.0d <= doubleValue2 && doubleValue2 <= 1.0d) {
                return doubleValue2;
            }
        }
        return 1.0d;
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x004a, code lost:
    
        if (r5.b.a(r0) != r4) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x004c, code lost:
    
        return r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0040, code lost:
    
        if (r5.a.a(r0) != r4) goto L18;
     */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(y13 y13Var) {
        xta xtaVar;
        int i;
        if (y13Var instanceof xta) {
            xtaVar = (xta) y13Var;
            int i2 = xtaVar.c;
            if ((i2 & TLObject.FLAG_31) != 0) {
                xtaVar.c = i2 - TLObject.FLAG_31;
                Object obj = xtaVar.a;
                i = xtaVar.c;
                t23 t23Var = t23.a;
                if (i != 0) {
                    jmf.b(obj);
                    xtaVar.c = 1;
                } else {
                    if (i != 1) {
                        if (i == 2) {
                            jmf.b(obj);
                            return nuc.a;
                        }
                        w5c.h("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    jmf.b(obj);
                }
                xtaVar.c = 2;
            }
        }
        xtaVar = new xta(this, y13Var);
        Object obj2 = xtaVar.a;
        i = xtaVar.c;
        t23 t23Var2 = t23.a;
        if (i != 0) {
        }
        xtaVar.c = 2;
    }
}
