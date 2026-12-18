// default package

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_account;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class w51 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ x51 b;

    public /* synthetic */ w51(x51 x51Var, byte b) {
        this.a = b;
        this.b = x51Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        x51 x51Var = this.b;
        switch (b) {
            case 0:
                x51Var.b();
                break;
            case 1:
                TL_account.disablePeerConnectedBot disablepeerconnectedbot = new TL_account.disablePeerConnectedBot();
                int i = x51Var.a;
                disablepeerconnectedbot.peer = ep7.s1(i).j1(x51Var.s);
                ConnectionsManager.getInstance(i).sendRequest(disablepeerconnectedbot, null);
                ep7.s1(i).c4.edit().remove("dialog_botid" + x51Var.s).remove("dialog_boturl" + x51Var.s).remove("dialog_botflags" + x51Var.s).apply();
                v18.f(i).k(82, Long.valueOf(x51Var.s));
                y51.a(i).f = false;
                break;
            default:
                l21.u(x51Var.getContext(), x51Var.y);
                break;
        }
    }
}
