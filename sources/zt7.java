// default package

import java.util.ArrayList;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zt7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ au7 b;
    public final /* synthetic */ String c;

    public /* synthetic */ zt7(au7 au7Var, String str, byte b) {
        this.a = b;
        this.b = au7Var;
        this.c = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                au7 au7Var = this.b;
                String str = this.c;
                au7Var.getClass();
                gl.d3(new zt7(au7Var, str, r1));
                break;
            default:
                au7 au7Var2 = this.b;
                String str2 = this.c;
                m0a m0aVar = au7Var2.h;
                int i = au7Var2.n.s;
                m0aVar.g(str2, true, (i == 1 || i == 3) ? (byte) 0 : (byte) 1, true, false, 0L, false, 0, 0);
                Utilities.g.c(new ah7(au7Var2, str2, new ArrayList(au7Var2.n.x), (byte) 17));
                break;
        }
    }
}
