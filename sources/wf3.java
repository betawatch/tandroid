// default package

import android.os.Build;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final /* synthetic */ class wf3 implements ks8 {
    public final /* synthetic */ hg3 a;
    public final /* synthetic */ cg3 b;

    public /* synthetic */ wf3(hg3 hg3Var, cg3 cg3Var) {
        this.a = hg3Var;
        this.b = cg3Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x0064, code lost:
    
        if (r7.b != false) goto L37;
     */
    @Override // ks8
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean apply(Object obj) {
        Boolean bool;
        dya dyaVar;
        is4 is4Var = (is4) obj;
        hg3 hg3Var = this.a;
        hg3Var.getClass();
        if (this.b.A0 && ((bool = hg3Var.k) == null || !bool.booleanValue())) {
            int i = is4Var.N;
            if (i != -1 && i > 2) {
                String str = is4Var.t;
                if (str != null) {
                    switch (str) {
                        case "audio/eac3-joc":
                        case "audio/ac3":
                        case "audio/ac4":
                        case "audio/eac3":
                            if (Build.VERSION.SDK_INT >= 32) {
                                dya dyaVar2 = hg3Var.i;
                                if (dyaVar2 != null) {
                                    break;
                                }
                            }
                            break;
                        default:
                            if (Build.VERSION.SDK_INT >= 32 || (dyaVar = hg3Var.i) == null || !dyaVar.b || !dyaVar.c() || !hg3Var.i.d() || !hg3Var.i.a(hg3Var.j, is4Var)) {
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
