// default package

import java.util.ArrayList;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final /* synthetic */ class ve4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ef4 b;
    public final /* synthetic */ ff4 c;

    public /* synthetic */ ve4(ef4 ef4Var, ff4 ff4Var, byte b) {
        this.a = b;
        this.b = ef4Var;
        this.c = ff4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                ef4 ef4Var = this.b;
                ff4 ff4Var = this.c;
                ArrayList arrayList = ef4Var.n;
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    ef4Var.n = arrayList;
                }
                if (ff4Var != null && !arrayList.contains(ff4Var)) {
                    ef4Var.n.add(ff4Var);
                }
                if (!ef4Var.n.isEmpty()) {
                    Utilities.d.a(ef4Var.g1);
                }
                if (ff4Var != null && ef4Var.Z != 1 && ef4Var.Z != 0) {
                    ff4Var.a();
                    break;
                }
                break;
            default:
                ef4 ef4Var2 = this.b;
                ff4 ff4Var2 = this.c;
                if (ef4Var2.n != null) {
                    zf4.d("FileLoadOperation " + ef4Var2.s + " removing stream listener " + ff4Var2);
                    ef4Var2.n.remove(ff4Var2);
                    break;
                }
                break;
        }
    }
}
