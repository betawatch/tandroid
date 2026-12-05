// default package

import java.util.ArrayList;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zv7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ aw7 b;
    public final /* synthetic */ String c;

    public /* synthetic */ zv7(aw7 aw7Var, String str, byte b) {
        this.a = b;
        this.b = aw7Var;
        this.c = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                aw7 aw7Var = this.b;
                String str = this.c;
                aw7Var.getClass();
                pl.e3(new zv7(aw7Var, str, r1));
                break;
            default:
                aw7 aw7Var2 = this.b;
                String str2 = this.c;
                j2a j2aVar = aw7Var2.h;
                int i = aw7Var2.n.s;
                j2aVar.g(str2, true, (i == 1 || i == 3) ? (byte) 0 : (byte) 1, true, false, 0L, false, 0, 0);
                Utilities.g.b(new wh7((Object) aw7Var2, (Object) str2, new ArrayList(aw7Var2.n.x), (byte) 18));
                break;
        }
    }
}
