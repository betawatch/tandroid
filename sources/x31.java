// default package

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_account;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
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
                disablepeerconnectedbot.peer = ce7.s1(i).j1(y31Var.s);
                ConnectionsManager.getInstance(i).sendRequest(disablepeerconnectedbot, null);
                ce7.s1(i).X3.edit().remove("dialog_botid" + y31Var.s).remove("dialog_boturl" + y31Var.s).remove("dialog_botflags" + y31Var.s).apply();
                ep7.f(i).k(80, Long.valueOf(y31Var.s));
                z31.a(i).f = false;
                break;
            default:
                n01.u(y31Var.getContext(), y31Var.y);
                break;
        }
    }
}
