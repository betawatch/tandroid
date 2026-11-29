// default package

import org.telegram.tgnet.tl.TL_account;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class zd7 extends b81 {
    public final /* synthetic */ ye7 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zd7(ye7 ye7Var) {
        super(3600000);
        this.e = ye7Var;
    }

    @Override // b81
    public final void e(int i, Object obj, kfc kfcVar) {
        nh7.a0(i).a.c(new om3(i, kfcVar, (byte) 27));
    }

    @Override // b81
    public final void f(int i, Object obj, long j, a81 a81Var) {
        TL_account.getWebBrowserSettings getwebbrowsersettings = new TL_account.getWebBrowserSettings();
        getwebbrowsersettings.hash = j;
        this.e.getConnectionsManager().sendRequestTyped(getwebbrowsersettings, new lc((byte) 0), new iv4((Object) a81Var, (byte) 20));
    }

    @Override // b81
    public final void g(int i, Object obj, Object obj2) {
        nh7.a0(i).a.c(new om3(i, (TL_account.TL_webBrowserSettings) obj2, (byte) 28));
    }

    @Override // b81
    public final boolean j(Object obj) {
        return false;
    }
}
