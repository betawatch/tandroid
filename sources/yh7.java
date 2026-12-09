// default package

import org.telegram.tgnet.tl.TL_account;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class yh7 extends k81 {
    public final /* synthetic */ xi7 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yh7(xi7 xi7Var) {
        super(3600000);
        this.e = xi7Var;
    }

    @Override // k81
    public final void e(int i, Object obj, zkc zkcVar) {
        ml7.a0(i).a.b(new v23(i, zkcVar, (byte) 29));
    }

    @Override // k81
    public final void f(int i, Object obj, long j, j81 j81Var) {
        TL_account.getWebBrowserSettings getwebbrowsersettings = new TL_account.getWebBrowserSettings();
        getwebbrowsersettings.hash = j;
        this.e.getConnectionsManager().sendRequestTyped(getwebbrowsersettings, new tc((byte) 0), new sx4((Object) j81Var, (byte) 21));
    }

    @Override // k81
    public final void g(int i, Object obj, Object obj2) {
        ml7.a0(i).a.b(new xh7(i, (TL_account.TL_webBrowserSettings) obj2, (byte) 0));
    }

    @Override // k81
    public final boolean j(Object obj) {
        return false;
    }
}
