// default package

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_account;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class x31 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ y31 b;

    public /* synthetic */ x31(y31 y31Var, byte b) {
        this.a = b;
        this.b = y31Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        y31 y31Var = this.b;
        switch (b) {
            case 0:
                y31Var.b();
                break;
            case 1:
                TL_account.disablePeerConnectedBot disablepeerconnectedbot = new TL_account.disablePeerConnectedBot();
                int i = y31Var.a;
                disablepeerconnectedbot.peer = ef7.s1(i).j1(y31Var.s);
                ConnectionsManager.getInstance(i).sendRequest(disablepeerconnectedbot, null);
                ef7.s1(i).X3.edit().remove("dialog_botid" + y31Var.s).remove("dialog_boturl" + y31Var.s).remove("dialog_botflags" + y31Var.s).apply();
                lq7.f(i).k(80, Long.valueOf(y31Var.s));
                z31.a(i).f = false;
                break;
            default:
                n01.u(y31Var.getContext(), y31Var.y);
                break;
        }
    }
}
