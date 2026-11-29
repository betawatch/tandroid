// default package

import java.util.ArrayList;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class x32 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ y32 b;
    public final /* synthetic */ String c;
    public final /* synthetic */ int d;

    public /* synthetic */ x32(y32 y32Var, String str, int i, byte b) {
        this.a = b;
        this.b = y32Var;
        this.c = str;
        this.d = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                y32 y32Var = this.b;
                String str = this.c;
                int i = this.d;
                y32Var.getClass();
                hm.c3(new x32(y32Var, str, i, (byte) 1));
                break;
            default:
                y32 y32Var2 = this.b;
                String str2 = this.c;
                int i2 = this.d;
                y32Var2.getClass();
                int i3 = aec.t0;
                Utilities.g.c(new i01(y32Var2, str2, new ArrayList(rw2.r(i3).Z.values()), new ArrayList(rw2.r(i3).f0), i3, i2));
                break;
        }
    }
}
