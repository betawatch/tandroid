// default package

import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xrb implements nd {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zrb b;

    public /* synthetic */ xrb(zrb zrbVar, byte b) {
        this.a = b;
        this.b = zrbVar;
    }

    @Override // nd
    public final void n(qd qdVar, int i) {
        byte b = this.a;
        zrb zrbVar = this.b;
        switch (b) {
            case 0:
                zrbVar.a();
                break;
            case 1:
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(zrbVar.getContext());
                String M0 = ag6.M0(2131743572, null);
                qd qdVar2 = alertDialog$Builder.a;
                qdVar2.U = M0;
                qdVar2.S = ag6.M0(R.string.AppName, null);
                alertDialog$Builder.j(ag6.M0(2131751609, null), new xrb(zrbVar, (byte) 2));
                alertDialog$Builder.g(ag6.M0(2131752562, null), null);
                alertDialog$Builder.o();
                break;
            default:
                qd qdVar3 = new qd(3, null, zrbVar.getContext());
                qdVar3.j0 = false;
                TL_account.deleteAccount deleteaccount = new TL_account.deleteAccount();
                deleteaccount.reason = "Decline ToS update";
                ConnectionsManager.getInstance(zrbVar.d).sendRequest(deleteaccount, new oza(zrbVar, qdVar3, (byte) 12));
                qdVar3.show();
                break;
        }
    }
}
