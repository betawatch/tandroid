// default package

import android.os.Build;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class wf3 implements ut8 {
    public final /* synthetic */ hg3 a;
    public final /* synthetic */ cg3 b;

    public /* synthetic */ wf3(hg3 hg3Var, cg3 cg3Var) {
        this.a = hg3Var;
        this.b = cg3Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x0064, code lost:
    
        if (r7.b != false) goto L37;
     */
    @Override // ut8
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean apply(Object obj) {
        Boolean bool;
        jya jyaVar;
        et4 et4Var = (et4) obj;
        hg3 hg3Var = this.a;
        hg3Var.getClass();
        if (this.b.A0 && ((bool = hg3Var.k) == null || !bool.booleanValue())) {
            int i = et4Var.N;
            if (i != -1 && i > 2) {
                String str = et4Var.t;
                if (str != null) {
                    switch (str) {
                        case "audio/eac3-joc":
                        case "audio/ac3":
                        case "audio/ac4":
                        case "audio/eac3":
                            if (Build.VERSION.SDK_INT >= 32) {
                                jya jyaVar2 = hg3Var.i;
                                if (jyaVar2 != null) {
                                    break;
                                }
                            }
                            break;
                        default:
                            if (Build.VERSION.SDK_INT >= 32 || (jyaVar = hg3Var.i) == null || !jyaVar.b || !jyaVar.c() || !hg3Var.i.d() || !hg3Var.i.a(hg3Var.j, et4Var)) {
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
