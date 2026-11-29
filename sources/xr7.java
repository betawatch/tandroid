// default package

import java.util.ArrayList;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xr7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yr7 b;
    public final /* synthetic */ String c;

    public /* synthetic */ xr7(yr7 yr7Var, String str, byte b) {
        this.a = b;
        this.b = yr7Var;
        this.c = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                yr7 yr7Var = this.b;
                String str = this.c;
                yr7Var.getClass();
                hm.c3(new xr7(yr7Var, str, r1));
                break;
            default:
                yr7 yr7Var2 = this.b;
                String str2 = this.c;
                ky9 ky9Var = yr7Var2.h;
                int i = yr7Var2.n.s;
                ky9Var.g(str2, true, (i == 1 || i == 3) ? (byte) 0 : (byte) 1, true, false, 0L, false, 0, 0);
                Utilities.g.c(new kf7((Object) yr7Var2, (Object) str2, new ArrayList(yr7Var2.n.x), (byte) 12));
                break;
        }
    }
}
