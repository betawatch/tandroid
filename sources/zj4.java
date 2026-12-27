// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final /* synthetic */ class zj4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gk4 b;

    public /* synthetic */ zj4(gk4 gk4Var, byte b) {
        this.a = b;
        this.b = gk4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        gk4 gk4Var = this.b;
        switch (b) {
            case 0:
                ik4[] ik4VarArr = gk4Var.c;
                ik4[] ik4VarArr2 = gk4Var.b;
                for (int i = 0; i < ik4VarArr2.length; i++) {
                    if (((ArrayList) ik4VarArr2[i].d).size() > 0 || ((ArrayList) ik4VarArr[i].d).size() > 0) {
                        lk4.b("download queue: dc" + (i + 1) + " account=" + gk4Var.currentAccount + " small_operations=" + ((ArrayList) ik4VarArr2[i].d).size() + " large_operations=" + ((ArrayList) ik4VarArr[i].d).size());
                    }
                }
                if (z31.a) {
                    gk4.N.a(gk4Var.L);
                    gk4.N.c(gk4Var.L, 10000L);
                    break;
                }
                break;
            default:
                gk4Var.getNotificationCenter().k(q28.k5, new Object[0]);
                break;
        }
    }
}
