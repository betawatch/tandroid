// default package

import java.util.ArrayList;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final /* synthetic */ class xe4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hf4 b;
    public final /* synthetic */ String c;

    public /* synthetic */ xe4(hf4 hf4Var, String str, byte b) {
        this.a = b;
        this.b = hf4Var;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = 7;
        switch (this.a) {
            case 0:
                hf4 hf4Var = this.b;
                re4 re4Var = (re4) hf4Var.w.remove(this.c);
                if (re4Var != null && ((ArrayList) re4Var.e1.d).remove(re4Var)) {
                    Utilities.d.b(new he4(re4Var, b));
                    break;
                }
                break;
            default:
                hf4 hf4Var2 = this.b;
                re4 re4Var2 = (re4) hf4Var2.w.remove(this.c);
                if (re4Var2 != null && ((ArrayList) re4Var2.e1.d).remove(re4Var2)) {
                    Utilities.d.b(new he4(re4Var2, b));
                    break;
                }
                break;
        }
    }
}
