// default package

import java.util.ArrayList;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final /* synthetic */ class wc4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fd4 b;
    public final /* synthetic */ gd4 c;

    public /* synthetic */ wc4(fd4 fd4Var, gd4 gd4Var, byte b) {
        this.a = b;
        this.b = fd4Var;
        this.c = gd4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                fd4 fd4Var = this.b;
                gd4 gd4Var = this.c;
                ArrayList arrayList = fd4Var.m;
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    fd4Var.m = arrayList;
                }
                if (gd4Var != null && !arrayList.contains(gd4Var)) {
                    fd4Var.m.add(gd4Var);
                }
                if (!fd4Var.m.isEmpty()) {
                    Utilities.d.a(fd4Var.f1);
                }
                if (gd4Var != null && fd4Var.Y != 1 && fd4Var.Y != 0) {
                    gd4Var.a();
                    break;
                }
                break;
            default:
                fd4 fd4Var2 = this.b;
                gd4 gd4Var2 = this.c;
                if (fd4Var2.m != null) {
                    ae4.d("FileLoadOperation " + fd4Var2.r + " removing stream listener " + gd4Var2);
                    fd4Var2.m.remove(gd4Var2);
                    break;
                }
                break;
        }
    }
}
