// default package

import android.os.Build;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final /* synthetic */ class wf3 implements gs8 {
    public final /* synthetic */ hg3 a;
    public final /* synthetic */ cg3 b;

    public /* synthetic */ wf3(hg3 hg3Var, cg3 cg3Var) {
        this.a = hg3Var;
        this.b = cg3Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x0064, code lost:
    
        if (r7.b != false) goto L37;
     */
    @Override // gs8
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean apply(Object obj) {
        Boolean bool;
        zxa zxaVar;
        fs4 fs4Var = (fs4) obj;
        hg3 hg3Var = this.a;
        hg3Var.getClass();
        if (this.b.A0 && ((bool = hg3Var.k) == null || !bool.booleanValue())) {
            int i = fs4Var.N;
            if (i != -1 && i > 2) {
                String str = fs4Var.t;
                if (str != null) {
                    switch (str) {
                        case "audio/eac3-joc":
                        case "audio/ac3":
                        case "audio/ac4":
                        case "audio/eac3":
                            if (Build.VERSION.SDK_INT >= 32) {
                                zxa zxaVar2 = hg3Var.i;
                                if (zxaVar2 != null) {
                                    break;
                                }
                            }
                            break;
                        default:
                            if (Build.VERSION.SDK_INT >= 32 || (zxaVar = hg3Var.i) == null || !zxaVar.b || !zxaVar.c() || !hg3Var.i.d() || !hg3Var.i.a(hg3Var.j, fs4Var)) {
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
