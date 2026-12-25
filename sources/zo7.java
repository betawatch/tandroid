// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_help_getAppConfig;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class zo7 extends da1 {
    public final /* synthetic */ cq7 e;

    public zo7(cq7 cq7Var) {
        this.e = cq7Var;
    }

    @Override // da1
    public final void e(int i, Object obj, vwc vwcVar) {
        this.e.getMessagesStorage().a.b(new xo7(i, (e) vwcVar, (byte) 0));
    }

    @Override // da1
    public final void f(int i, Object obj, long j, ca1 ca1Var) {
        TLMethod_help_getAppConfig tLMethod_help_getAppConfig = new TLMethod_help_getAppConfig();
        tLMethod_help_getAppConfig.hash = (int) j;
        this.e.getConnectionsManager().sendRequest(tLMethod_help_getAppConfig, new yo7(ca1Var, (byte) 0));
    }

    @Override // da1
    public final void g(int i, Object obj, Object obj2) {
        qs7.a0(i).a.b(new l53(i, (TLRPC.TL_help_appConfig) obj2, (byte) 26));
    }

    @Override // da1
    public final boolean j(Object obj) {
        return false;
    }
}
