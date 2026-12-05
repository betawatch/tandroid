// default package

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_account;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final /* synthetic */ class wfb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ agb b;

    public /* synthetic */ wfb(agb agbVar, byte b) {
        this.a = b;
        this.b = agbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        agb agbVar = this.b;
        switch (b) {
            case 0:
                TL_account.getWebPagePreview getwebpagepreview = new TL_account.getWebPagePreview();
                getwebpagepreview.message = agbVar.P1.d.getText().toString();
                agbVar.Z1 = ConnectionsManager.getInstance(agbVar.a).sendRequest(getwebpagepreview, new lt9(agbVar, (byte) 15));
                break;
            case 1:
                agbVar.X0();
                break;
            default:
                dw3 dw3Var = agbVar.P1;
                if (agbVar.isShowing()) {
                    dw3Var.d.requestFocus();
                    pl.G3(dw3Var.d);
                    break;
                }
                break;
        }
    }
}
