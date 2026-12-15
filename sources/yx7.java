// default package

import java.util.ArrayList;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class yx7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zx7 b;
    public final /* synthetic */ String c;

    public /* synthetic */ yx7(zx7 zx7Var, String str, byte b) {
        this.a = b;
        this.b = zx7Var;
        this.c = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                zx7 zx7Var = this.b;
                String str = this.c;
                zx7Var.getClass();
                bm.f3(new yx7(zx7Var, str, r1));
                break;
            default:
                zx7 zx7Var2 = this.b;
                String str2 = this.c;
                p4a p4aVar = zx7Var2.h;
                int i = zx7Var2.n.s;
                p4aVar.g(str2, true, (i == 1 || i == 3) ? (byte) 0 : (byte) 1, true, false, 0L, false, 0, 0);
                Utilities.g.b(new fj7(zx7Var2, str2, new ArrayList(zx7Var2.n.x), (byte) 19));
                break;
        }
    }
}
