// default package

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_account;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zgb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ehb b;

    public /* synthetic */ zgb(ehb ehbVar, byte b) {
        this.a = b;
        this.b = ehbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ehb ehbVar = this.b;
        switch (b) {
            case 0:
                TL_account.getWebPagePreview getwebpagepreview = new TL_account.getWebPagePreview();
                getwebpagepreview.message = ehbVar.P1.d.getText().toString();
                ehbVar.Z1 = ConnectionsManager.getInstance(ehbVar.a).sendRequest(getwebpagepreview, new uu9(ehbVar, (byte) 14));
                break;
            case 1:
                ehbVar.X0();
                break;
            default:
                lw3 lw3Var = ehbVar.P1;
                if (ehbVar.isShowing()) {
                    lw3Var.d.requestFocus();
                    bm.H3(lw3Var.d);
                    break;
                }
                break;
        }
    }
}
