// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class yfa {
    public final xga a;
    public final xga b;

    public yfa(xga xgaVar, xga xgaVar2) {
        xgaVar.getClass();
        xgaVar2.getClass();
        this.a = xgaVar;
        this.b = xgaVar2;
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
    public final Object b(ey2 ey2Var) {
        xfa xfaVar;
        int i;
        if (ey2Var instanceof xfa) {
            xfaVar = (xfa) ey2Var;
            int i2 = xfaVar.c;
            if ((i2 & TLObject.FLAG_31) != 0) {
                xfaVar.c = i2 - TLObject.FLAG_31;
                Object obj = xfaVar.a;
                i = xfaVar.c;
                zy2 zy2Var = zy2.a;
                if (i != 0) {
                    l3f.b(obj);
                    xfaVar.c = 1;
                } else {
                    if (i != 1) {
                        if (i == 2) {
                            l3f.b(obj);
                            return jec.a;
                        }
                        qmb.g("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    l3f.b(obj);
                }
                xfaVar.c = 2;
            }
        }
        xfaVar = new xfa(this, ey2Var);
        Object obj2 = xfaVar.a;
        i = xfaVar.c;
        zy2 zy2Var2 = zy2.a;
        if (i != 0) {
        }
        xfaVar.c = 2;
    }
}
