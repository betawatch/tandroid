// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class yf7 extends a81 {
    public final /* synthetic */ ah7 e;

    public yf7(ah7 ah7Var) {
        this.e = ah7Var;
    }

    @Override // a81
    public final void e(int i, Object obj, jic jicVar) {
        this.e.getMessagesStorage().a.b(new wf7(i, (f) jicVar, (byte) 0));
    }

    @Override // a81
    public final void f(int i, Object obj, long j, z71 z71Var) {
        TLRPC.TL_help_getAppConfig tL_help_getAppConfig = new TLRPC.TL_help_getAppConfig();
        tL_help_getAppConfig.hash = (int) j;
        this.e.getConnectionsManager().sendRequest(tL_help_getAppConfig, new xf7(z71Var, (byte) 0));
    }

    @Override // a81
    public final void g(int i, Object obj, Object obj2) {
        pj7.a0(i).a.b(new fn3(i, (TLRPC.TL_help_appConfig) obj2, (byte) 26));
    }

    @Override // a81
    public final boolean j(Object obj) {
        return false;
    }
}
