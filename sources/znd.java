// default package

import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class znd implements ve {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bod b;

    public /* synthetic */ znd(bod bodVar, byte b) {
        this.a = b;
        this.b = bodVar;
    }

    @Override // ve
    public final void o(df dfVar, int i) {
        byte b = this.a;
        bod bodVar = this.b;
        switch (b) {
            case 0:
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(bodVar.getContext());
                String M0 = qo6.M0(2131743425, null);
                df dfVar2 = alertDialog$Builder.a;
                dfVar2.X = M0;
                dfVar2.V = qo6.M0(R.string.AppName, null);
                alertDialog$Builder.j(qo6.M0(2131751575, null), new znd(bodVar, (byte) 2));
                alertDialog$Builder.g(qo6.M0(2131752532, null), null);
                alertDialog$Builder.o();
                break;
            case 1:
                bodVar.a();
                break;
            default:
                df dfVar3 = new df(3, null, bodVar.getContext());
                dfVar3.m0 = false;
                trc trcVar = new trc();
                trcVar.reason = "Decline ToS update";
                ConnectionsManager.getInstance(bodVar.e).sendRequest(trcVar, new x3b(bodVar, dfVar3, (byte) 16));
                dfVar3.show();
                break;
        }
    }
}
