// default package

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_account;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final /* synthetic */ class vgb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zgb b;

    public /* synthetic */ vgb(zgb zgbVar, byte b) {
        this.a = b;
        this.b = zgbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        zgb zgbVar = this.b;
        switch (b) {
            case 0:
                TL_account.getWebPagePreview getwebpagepreview = new TL_account.getWebPagePreview();
                getwebpagepreview.message = zgbVar.P1.d.getText().toString();
                zgbVar.Z1 = ConnectionsManager.getInstance(zgbVar.a).sendRequest(getwebpagepreview, new lu9(zgbVar, (byte) 14));
                break;
            case 1:
                zgbVar.X0();
                break;
            default:
                jw3 jw3Var = zgbVar.P1;
                if (zgbVar.isShowing()) {
                    jw3Var.d.requestFocus();
                    am.H3(jw3Var.d);
                    break;
                }
                break;
        }
    }
}
