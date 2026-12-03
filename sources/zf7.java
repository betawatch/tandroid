// default package

import org.telegram.tgnet.tl.TL_account;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class zf7 extends z71 {
    public final /* synthetic */ yg7 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zf7(yg7 yg7Var) {
        super(3600000);
        this.e = yg7Var;
    }

    @Override // z71
    public final void e(int i, Object obj, iic iicVar) {
        oj7.a0(i).a.c(new en3(i, iicVar, (byte) 28));
    }

    @Override // z71
    public final void f(int i, Object obj, long j, y71 y71Var) {
        TL_account.getWebBrowserSettings getwebbrowsersettings = new TL_account.getWebBrowserSettings();
        getwebbrowsersettings.hash = j;
        this.e.getConnectionsManager().sendRequestTyped(getwebbrowsersettings, new pc((byte) 0), new yw4((Object) y71Var, (byte) 21));
    }

    @Override // z71
    public final void g(int i, Object obj, Object obj2) {
        oj7.a0(i).a.c(new en3(i, (TL_account.TL_webBrowserSettings) obj2, (byte) 29));
    }

    @Override // z71
    public final boolean j(Object obj) {
        return false;
    }
}
