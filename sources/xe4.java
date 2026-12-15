// default package

import java.util.ArrayList;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final /* synthetic */ class xe4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gf4 b;
    public final /* synthetic */ hf4 c;

    public /* synthetic */ xe4(gf4 gf4Var, hf4 hf4Var, byte b) {
        this.a = b;
        this.b = gf4Var;
        this.c = hf4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                gf4 gf4Var = this.b;
                hf4 hf4Var = this.c;
                ArrayList arrayList = gf4Var.m;
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    gf4Var.m = arrayList;
                }
                if (hf4Var != null && !arrayList.contains(hf4Var)) {
                    gf4Var.m.add(hf4Var);
                }
                if (!gf4Var.m.isEmpty()) {
                    Utilities.d.a(gf4Var.f1);
                }
                if (hf4Var != null && gf4Var.Y != 1 && gf4Var.Y != 0) {
                    hf4Var.a();
                    break;
                }
                break;
            default:
                gf4 gf4Var2 = this.b;
                hf4 hf4Var2 = this.c;
                if (gf4Var2.m != null) {
                    bg4.d("FileLoadOperation " + gf4Var2.r + " removing stream listener " + hf4Var2);
                    gf4Var2.m.remove(hf4Var2);
                    break;
                }
                break;
        }
    }
}
