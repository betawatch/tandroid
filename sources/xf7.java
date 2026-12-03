// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class xf7 extends z71 {
    public final /* synthetic */ zg7 e;

    public xf7(zg7 zg7Var) {
        this.e = zg7Var;
    }

    @Override // z71
    public final void e(int i, Object obj, jic jicVar) {
        this.e.getMessagesStorage().a.c(new vf7(i, (f) jicVar, (byte) 0));
    }

    @Override // z71
    public final void f(int i, Object obj, long j, y71 y71Var) {
        TLRPC.TL_help_getAppConfig tL_help_getAppConfig = new TLRPC.TL_help_getAppConfig();
        tL_help_getAppConfig.hash = (int) j;
        this.e.getConnectionsManager().sendRequest(tL_help_getAppConfig, new wf7(y71Var, (byte) 0));
    }

    @Override // z71
    public final void g(int i, Object obj, Object obj2) {
        pj7.a0(i).a.c(new en3(i, (TLRPC.TL_help_appConfig) obj2, (byte) 26));
    }

    @Override // z71
    public final boolean j(Object obj) {
        return false;
    }
}
