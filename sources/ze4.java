// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final /* synthetic */ class ze4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gf4 b;

    public /* synthetic */ ze4(gf4 gf4Var, byte b) {
        this.a = b;
        this.b = gf4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        gf4 gf4Var = this.b;
        switch (b) {
            case 0:
                if4[] if4VarArr = gf4Var.c;
                if4[] if4VarArr2 = gf4Var.b;
                for (int i = 0; i < if4VarArr2.length; i++) {
                    if (((ArrayList) if4VarArr2[i].d).size() > 0 || ((ArrayList) if4VarArr[i].d).size() > 0) {
                        lf4.b("download queue: dc" + (i + 1) + " account=" + gf4Var.currentAccount + " small_operations=" + ((ArrayList) if4VarArr2[i].d).size() + " large_operations=" + ((ArrayList) if4VarArr[i].d).size());
                    }
                }
                if (o21.a) {
                    gf4.K.a(gf4Var.I);
                    gf4.K.c(gf4Var.I, 10000L);
                    break;
                }
                break;
            default:
                gf4Var.getNotificationCenter().k(ru7.g5, new Object[0]);
                break;
        }
    }
}
