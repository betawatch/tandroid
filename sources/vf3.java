// default package

import android.os.Build;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class vf3 implements cs8 {
    public final /* synthetic */ gg3 a;
    public final /* synthetic */ bg3 b;

    public /* synthetic */ vf3(gg3 gg3Var, bg3 bg3Var) {
        this.a = gg3Var;
        this.b = bg3Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x0064, code lost:
    
        if (r7.b != false) goto L37;
     */
    @Override // cs8
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean apply(Object obj) {
        Boolean bool;
        owa owaVar;
        dt4 dt4Var = (dt4) obj;
        gg3 gg3Var = this.a;
        gg3Var.getClass();
        if (this.b.A0 && ((bool = gg3Var.k) == null || !bool.booleanValue())) {
            int i = dt4Var.N;
            if (i != -1 && i > 2) {
                String str = dt4Var.t;
                if (str != null) {
                    switch (str) {
                        case "audio/eac3-joc":
                        case "audio/ac3":
                        case "audio/ac4":
                        case "audio/eac3":
                            if (Build.VERSION.SDK_INT >= 32) {
                                owa owaVar2 = gg3Var.i;
                                if (owaVar2 != null) {
                                    break;
                                }
                            }
                            break;
                        default:
                            if (Build.VERSION.SDK_INT >= 32 || (owaVar = gg3Var.i) == null || !owaVar.b || !owaVar.c() || !gg3Var.i.d() || !gg3Var.i.a(gg3Var.j, dt4Var)) {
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
