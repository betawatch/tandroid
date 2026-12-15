// default package

import android.os.Build;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final /* synthetic */ class wf3 implements ms8 {
    public final /* synthetic */ hg3 a;
    public final /* synthetic */ cg3 b;

    public /* synthetic */ wf3(hg3 hg3Var, cg3 cg3Var) {
        this.a = hg3Var;
        this.b = cg3Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x0064, code lost:
    
        if (r7.b != false) goto L37;
     */
    @Override // ms8
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean apply(Object obj) {
        Boolean bool;
        fya fyaVar;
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
                                fya fyaVar2 = hg3Var.i;
                                if (fyaVar2 != null) {
                                    break;
                                }
                            }
                            break;
                        default:
                            if (Build.VERSION.SDK_INT >= 32 || (fyaVar = hg3Var.i) == null || !fyaVar.b || !fyaVar.c() || !hg3Var.i.d() || !hg3Var.i.a(hg3Var.j, is4Var)) {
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
