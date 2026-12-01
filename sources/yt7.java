// default package

import java.util.ArrayList;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class yt7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zt7 b;
    public final /* synthetic */ String c;

    public /* synthetic */ yt7(zt7 zt7Var, String str, byte b) {
        this.a = b;
        this.b = zt7Var;
        this.c = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                zt7 zt7Var = this.b;
                String str = this.c;
                zt7Var.getClass();
                gl.d3(new yt7(zt7Var, str, r1));
                break;
            default:
                zt7 zt7Var2 = this.b;
                String str2 = this.c;
                l0a l0aVar = zt7Var2.h;
                int i = zt7Var2.n.s;
                l0aVar.g(str2, true, (i == 1 || i == 3) ? (byte) 0 : (byte) 1, true, false, 0L, false, 0, 0);
                Utilities.g.c(new zg7(zt7Var2, str2, new ArrayList(zt7Var2.n.x), (byte) 16));
                break;
        }
    }
}
