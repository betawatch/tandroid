// default package

import java.util.ArrayList;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class y48 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ z48 b;
    public final /* synthetic */ String c;

    public /* synthetic */ y48(z48 z48Var, String str, byte b) {
        this.a = b;
        this.b = z48Var;
        this.c = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                z48 z48Var = this.b;
                String str = this.c;
                z48Var.getClass();
                an.h3(new y48(z48Var, str, r1));
                break;
            default:
                z48 z48Var2 = this.b;
                String str2 = this.c;
                pca pcaVar = z48Var2.h;
                int i = z48Var2.n.s;
                pcaVar.g(str2, true, (i == 1 || i == 3) ? (byte) 0 : (byte) 1, true, false, 0L, false, 0, 0);
                Utilities.g.b(new cn7(z48Var2, str2, new ArrayList(z48Var2.n.x), (byte) 24));
                break;
        }
    }
}
