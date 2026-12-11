// default package

import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class vsb implements ud {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xsb b;

    public /* synthetic */ vsb(xsb xsbVar, byte b) {
        this.a = b;
        this.b = xsbVar;
    }

    @Override // ud
    public final void p(ce ceVar, int i) {
        byte b = this.a;
        xsb xsbVar = this.b;
        switch (b) {
            case 0:
                xsbVar.a();
                break;
            case 1:
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(xsbVar.getContext());
                String M0 = jh6.M0(2131743550, null);
                ce ceVar2 = alertDialog$Builder.a;
                ceVar2.U = M0;
                ceVar2.S = jh6.M0(R.string.AppName, null);
                alertDialog$Builder.j(jh6.M0(2131751611, null), new vsb(xsbVar, (byte) 2));
                alertDialog$Builder.g(jh6.M0(2131752564, null), null);
                alertDialog$Builder.o();
                break;
            default:
                ce ceVar3 = new ce(3, null, xsbVar.getContext());
                ceVar3.j0 = false;
                TL_account.deleteAccount deleteaccount = new TL_account.deleteAccount();
                deleteaccount.reason = "Decline ToS update";
                ConnectionsManager.getInstance(xsbVar.d).sendRequest(deleteaccount, new g1b(xsbVar, ceVar3, (byte) 11));
                ceVar3.show();
                break;
        }
    }
}
