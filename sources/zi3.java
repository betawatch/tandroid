// default package

import android.os.Build;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final /* synthetic */ class zi3 implements q09 {
    public final /* synthetic */ kj3 a;
    public final /* synthetic */ fj3 b;

    public /* synthetic */ zi3(kj3 kj3Var, fj3 fj3Var) {
        this.a = kj3Var;
        this.b = fj3Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x0064, code lost:
    
        if (r7.b != false) goto L37;
     */
    @Override // q09
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean apply(Object obj) {
        Boolean bool;
        x7b x7bVar;
        ix4 ix4Var = (ix4) obj;
        kj3 kj3Var = this.a;
        kj3Var.getClass();
        if (this.b.A0 && ((bool = kj3Var.k) == null || !bool.booleanValue())) {
            int i = ix4Var.N;
            if (i != -1 && i > 2) {
                String str = ix4Var.t;
                if (str != null) {
                    switch (str) {
                        case "audio/eac3-joc":
                        case "audio/ac3":
                        case "audio/ac4":
                        case "audio/eac3":
                            if (Build.VERSION.SDK_INT >= 32) {
                                x7b x7bVar2 = kj3Var.i;
                                if (x7bVar2 != null) {
                                    break;
                                }
                            }
                            break;
                        default:
                            if (Build.VERSION.SDK_INT >= 32 || (x7bVar = kj3Var.i) == null || !x7bVar.b || !x7bVar.c() || !kj3Var.i.d() || !kj3Var.i.a(kj3Var.j, ix4Var)) {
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
