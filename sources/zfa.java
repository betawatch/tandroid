// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class zfa {
    public final yga a;
    public final yga b;

    public zfa(yga ygaVar, yga ygaVar2) {
        ygaVar.getClass();
        ygaVar2.getClass();
        this.a = ygaVar;
        this.b = ygaVar2;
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
        yfa yfaVar;
        int i;
        if (ey2Var instanceof yfa) {
            yfaVar = (yfa) ey2Var;
            int i2 = yfaVar.c;
            if ((i2 & TLObject.FLAG_31) != 0) {
                yfaVar.c = i2 - TLObject.FLAG_31;
                Object obj = yfaVar.a;
                i = yfaVar.c;
                zy2 zy2Var = zy2.a;
                if (i != 0) {
                    m3f.b(obj);
                    yfaVar.c = 1;
                } else {
                    if (i != 1) {
                        if (i == 2) {
                            m3f.b(obj);
                            return lec.a;
                        }
                        rmb.g("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    m3f.b(obj);
                }
                yfaVar.c = 2;
            }
        }
        yfaVar = new yfa(this, ey2Var);
        Object obj2 = yfaVar.a;
        i = yfaVar.c;
        zy2 zy2Var2 = zy2.a;
        if (i != 0) {
        }
        yfaVar.c = 2;
    }
}
