// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class vx6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ci4 b;
    public final /* synthetic */ cx6 c;
    public final /* synthetic */ ArrayList d;
    public final /* synthetic */ xx6 e;

    public /* synthetic */ vx6(xx6 xx6Var, ci4 ci4Var, cx6 cx6Var, ArrayList arrayList, byte b) {
        this.a = b;
        this.e = xx6Var;
        this.b = ci4Var;
        this.c = cx6Var;
        this.d = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ArrayList arrayList = this.d;
        cx6 cx6Var = this.c;
        xx6 xx6Var = this.e;
        ci4 ci4Var = this.b;
        switch (b) {
            case 0:
                ci4Var.Q(xx6Var, cx6Var, arrayList);
                break;
            default:
                ci4Var.Q(xx6Var, cx6Var, arrayList);
                break;
        }
    }
}
