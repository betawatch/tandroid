// default package

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class zd7 implements Runnable {
    public final /* synthetic */ String a;
    public final /* synthetic */ String b;
    public final /* synthetic */ wp7 c;
    public final /* synthetic */ ms7 d;
    public final /* synthetic */ ge7 e;

    public zd7(ge7 ge7Var, String str, String str2, wp7 wp7Var, ms7 ms7Var) {
        this.e = ge7Var;
        this.a = str;
        this.b = str2;
        this.c = wp7Var;
        this.d = ms7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ge7 ge7Var = this.e;
        if (ge7Var.C0 == this) {
            ge7Var.C0 = null;
            TLRPC.User user = ge7Var.A0;
            if (user != null || ge7Var.z0) {
                if (ge7Var.z0) {
                    return;
                }
                ge7Var.T(true, user, this.a, "");
                return;
            }
            String str = this.b;
            ge7Var.u0 = str;
            wp7 wp7Var = this.c;
            TLObject g2 = wp7Var.g2(str);
            if (g2 instanceof TLRPC.User) {
                ge7Var.R((TLRPC.User) g2);
                return;
            }
            f0d f0dVar = new f0d();
            f0dVar.username = ge7Var.u0;
            ge7Var.x0 = ConnectionsManager.getInstance(ge7Var.f).sendRequest(f0dVar, new rw0((Object) this, str, (Object) wp7Var, (Object) this.d, (byte) 9));
        }
    }
}
