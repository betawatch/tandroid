// default package

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tlgen.TLMethod_account_disablePeerConnectedBot;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class w61 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ x61 b;

    public /* synthetic */ w61(x61 x61Var, byte b) {
        this.a = b;
        this.b = x61Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        x61 x61Var = this.b;
        switch (b) {
            case 0:
                x61Var.b();
                break;
            case 1:
                TLMethod_account_disablePeerConnectedBot tLMethod_account_disablePeerConnectedBot = new TLMethod_account_disablePeerConnectedBot();
                int i = x61Var.a;
                tLMethod_account_disablePeerConnectedBot.peer = pq7.v1(i).m1(x61Var.s);
                ConnectionsManager.getInstance(i).sendRequest(tLMethod_account_disablePeerConnectedBot, null);
                pq7.v1(i).c4.edit().remove("dialog_botid" + x61Var.s).remove("dialog_boturl" + x61Var.s).remove("dialog_botflags" + x61Var.s).apply();
                j38.f(i).k(82, Long.valueOf(x61Var.s));
                y61.a(i).f = false;
                break;
            default:
                m31.u(x61Var.getContext(), x61Var.y);
                break;
        }
    }
}
