// default package

import android.os.Build;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final /* synthetic */ class xi3 implements rz8 {
    public final /* synthetic */ ij3 a;
    public final /* synthetic */ dj3 b;

    public /* synthetic */ xi3(ij3 ij3Var, dj3 dj3Var) {
        this.a = ij3Var;
        this.b = dj3Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x0064, code lost:
    
        if (r7.b != false) goto L37;
     */
    @Override // rz8
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean apply(Object obj) {
        Boolean bool;
        y6b y6bVar;
        gx4 gx4Var = (gx4) obj;
        ij3 ij3Var = this.a;
        ij3Var.getClass();
        if (this.b.A0 && ((bool = ij3Var.k) == null || !bool.booleanValue())) {
            int i = gx4Var.N;
            if (i != -1 && i > 2) {
                String str = gx4Var.t;
                if (str != null) {
                    switch (str) {
                        case "audio/eac3-joc":
                        case "audio/ac3":
                        case "audio/ac4":
                        case "audio/eac3":
                            if (Build.VERSION.SDK_INT >= 32) {
                                y6b y6bVar2 = ij3Var.i;
                                if (y6bVar2 != null) {
                                    break;
                                }
                            }
                            break;
                        default:
                            if (Build.VERSION.SDK_INT >= 32 || (y6bVar = ij3Var.i) == null || !y6bVar.b || !y6bVar.c() || !ij3Var.i.d() || !ij3Var.i.a(ij3Var.j, gx4Var)) {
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
