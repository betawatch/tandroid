// default package

import android.os.Build;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final /* synthetic */ class wf3 implements js8 {
    public final /* synthetic */ hg3 a;
    public final /* synthetic */ cg3 b;

    public /* synthetic */ wf3(hg3 hg3Var, cg3 cg3Var) {
        this.a = hg3Var;
        this.b = cg3Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x0064, code lost:
    
        if (r7.b != false) goto L37;
     */
    @Override // js8
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean apply(Object obj) {
        Boolean bool;
        cya cyaVar;
        hs4 hs4Var = (hs4) obj;
        hg3 hg3Var = this.a;
        hg3Var.getClass();
        if (this.b.A0 && ((bool = hg3Var.k) == null || !bool.booleanValue())) {
            int i = hs4Var.N;
            if (i != -1 && i > 2) {
                String str = hs4Var.t;
                if (str != null) {
                    switch (str) {
                        case "audio/eac3-joc":
                        case "audio/ac3":
                        case "audio/ac4":
                        case "audio/eac3":
                            if (Build.VERSION.SDK_INT >= 32) {
                                cya cyaVar2 = hg3Var.i;
                                if (cyaVar2 != null) {
                                    break;
                                }
                            }
                            break;
                        default:
                            if (Build.VERSION.SDK_INT >= 32 || (cyaVar = hg3Var.i) == null || !cyaVar.b || !cyaVar.c() || !hg3Var.i.d() || !hg3Var.i.a(hg3Var.j, hs4Var)) {
                                return false;
                            }
                            break;
                    }
                }
                if (Build.VERSION.SDK_INT >= 32) {
                }
                return false;
            }
        }
        return true;
    }
}
