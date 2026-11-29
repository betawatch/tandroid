// default package

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_account;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class w41 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ x41 b;

    public /* synthetic */ w41(x41 x41Var, byte b) {
        this.a = b;
        this.b = x41Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        x41 x41Var = this.b;
        switch (b) {
            case 0:
                x41Var.b();
                break;
            case 1:
                TL_account.disablePeerConnectedBot disablepeerconnectedbot = new TL_account.disablePeerConnectedBot();
                int i = x41Var.a;
                disablepeerconnectedbot.peer = ye7.t1(i).k1(x41Var.s);
                ConnectionsManager.getInstance(i).sendRequest(disablepeerconnectedbot, null);
                ye7.t1(i).X3.edit().remove("dialog_botid" + x41Var.s).remove("dialog_boturl" + x41Var.s).remove("dialog_botflags" + x41Var.s).apply();
                op7.f(i).k(80, Long.valueOf(x41Var.s));
                y41.a(i).f = false;
                break;
            default:
                m11.u(x41Var.getContext(), x41Var.y);
                break;
        }
    }
}
