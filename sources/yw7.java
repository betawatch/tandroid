// default package

import java.util.ArrayList;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class yw7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zw7 b;
    public final /* synthetic */ String c;

    public /* synthetic */ yw7(zw7 zw7Var, String str, byte b) {
        this.a = b;
        this.b = zw7Var;
        this.c = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                zw7 zw7Var = this.b;
                String str = this.c;
                zw7Var.getClass();
                am.f3(new yw7(zw7Var, str, r1));
                break;
            default:
                zw7 zw7Var2 = this.b;
                String str2 = this.c;
                g3a g3aVar = zw7Var2.h;
                int i = zw7Var2.n.s;
                g3aVar.g(str2, true, (i == 1 || i == 3) ? (byte) 0 : (byte) 1, true, false, 0L, false, 0, 0);
                Utilities.g.b(new fi7(zw7Var2, str2, new ArrayList(zw7Var2.n.x), (byte) 19));
                break;
        }
    }
}
