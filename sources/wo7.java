// default package

import org.telegram.tgnet.tl.TL_account;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class wo7 extends y91 {
    public final /* synthetic */ wp7 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wo7(wp7 wp7Var) {
        super(3600000);
        this.e = wp7Var;
    }

    @Override // y91
    public final void e(int i, Object obj, xfe xfeVar) {
        ms7.b0(i).a.b(new e53(i, xfeVar, (byte) 28));
    }

    @Override // y91
    public final void f(int i, Object obj, long j, x91 x91Var) {
        vrc vrcVar = new vrc();
        vrcVar.hash = j;
        this.e.getConnectionsManager().sendRequestTyped(vrcVar, new oc((byte) 0), new i35(x91Var, (byte) 21));
    }

    @Override // y91
    public final void g(int i, Object obj, Object obj2) {
        ms7.b0(i).a.b(new e53(i, (TL_account.TL_webBrowserSettings) obj2, (byte) 29));
    }

    @Override // y91
    public final boolean j(Object obj) {
        return false;
    }
}
