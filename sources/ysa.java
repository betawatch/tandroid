// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class ysa {
    public final yta a;
    public final yta b;

    public ysa(yta ytaVar, yta ytaVar2) {
        ytaVar.getClass();
        ytaVar2.getClass();
        this.a = ytaVar;
        this.b = ytaVar2;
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
    public final Object b(w13 w13Var) {
        xsa xsaVar;
        int i;
        if (w13Var instanceof xsa) {
            xsaVar = (xsa) w13Var;
            int i2 = xsaVar.c;
            if ((i2 & TLObject.FLAG_31) != 0) {
                xsaVar.c = i2 - TLObject.FLAG_31;
                Object obj = xsaVar.a;
                i = xsaVar.c;
                r23 r23Var = r23.a;
                if (i != 0) {
                    blf.b(obj);
                    xsaVar.c = 1;
                } else {
                    if (i != 1) {
                        if (i == 2) {
                            blf.b(obj);
                            return etc.a;
                        }
                        qac.g("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    blf.b(obj);
                }
                xsaVar.c = 2;
            }
        }
        xsaVar = new xsa(this, w13Var);
        Object obj2 = xsaVar.a;
        i = xsaVar.c;
        r23 r23Var2 = r23.a;
        if (i != 0) {
        }
        xsaVar.c = 2;
    }
}
