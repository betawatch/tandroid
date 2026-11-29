// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class wd7 extends b81 {
    public final /* synthetic */ ye7 e;

    public wd7(ye7 ye7Var) {
        this.e = ye7Var;
    }

    @Override // b81
    public final void e(int i, Object obj, kfc kfcVar) {
        this.e.getMessagesStorage().a.c(new ud7(i, (f) kfcVar, (byte) 0));
    }

    @Override // b81
    public final void f(int i, Object obj, long j, a81 a81Var) {
        TLRPC.TL_help_getAppConfig tL_help_getAppConfig = new TLRPC.TL_help_getAppConfig();
        tL_help_getAppConfig.hash = (int) j;
        this.e.getConnectionsManager().sendRequest(tL_help_getAppConfig, new vd7(a81Var, (byte) 0));
    }

    @Override // b81
    public final void g(int i, Object obj, Object obj2) {
        nh7.a0(i).a.c(new om3(i, (TLRPC.TL_help_appConfig) obj2, (byte) 25));
    }

    @Override // b81
    public final boolean j(Object obj) {
        return false;
    }
}
