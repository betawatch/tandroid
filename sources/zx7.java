// default package

import java.util.ArrayList;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zx7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ay7 b;
    public final /* synthetic */ String c;

    public /* synthetic */ zx7(ay7 ay7Var, String str, byte b) {
        this.a = b;
        this.b = ay7Var;
        this.c = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                ay7 ay7Var = this.b;
                String str = this.c;
                ay7Var.getClass();
                bm.f3(new zx7(ay7Var, str, r1));
                break;
            default:
                ay7 ay7Var2 = this.b;
                String str2 = this.c;
                q4a q4aVar = ay7Var2.h;
                int i = ay7Var2.n.s;
                q4aVar.g(str2, true, (i == 1 || i == 3) ? (byte) 0 : (byte) 1, true, false, 0L, false, 0, 0);
                Utilities.g.b(new gj7(ay7Var2, str2, new ArrayList(ay7Var2.n.x), (byte) 19));
                break;
        }
    }
}
