// default package

import java.util.ArrayList;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vx7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wx7 b;
    public final /* synthetic */ String c;

    public /* synthetic */ vx7(wx7 wx7Var, String str, byte b) {
        this.a = b;
        this.b = wx7Var;
        this.c = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                wx7 wx7Var = this.b;
                String str = this.c;
                wx7Var.getClass();
                bm.f3(new vx7(wx7Var, str, r1));
                break;
            default:
                wx7 wx7Var2 = this.b;
                String str2 = this.c;
                m4a m4aVar = wx7Var2.h;
                int i = wx7Var2.n.s;
                m4aVar.g(str2, true, (i == 1 || i == 3) ? (byte) 0 : (byte) 1, true, false, 0L, false, 0, 0);
                Utilities.g.b(new cj7(wx7Var2, str2, new ArrayList(wx7Var2.n.x), (byte) 19));
                break;
        }
    }
}
