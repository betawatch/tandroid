// default package

import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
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
                r0e r0eVar = new r0e();
                r0eVar.message = zgbVar.S1.d.getText().toString();
                zgbVar.c2 = ConnectionsManager.getInstance(zgbVar.a).sendRequest(r0eVar, new kpa(zgbVar, (byte) 11));
                break;
            case 1:
                zgbVar.Y0();
                break;
            default:
                px3 px3Var = zgbVar.S1;
                if (zgbVar.isShowing()) {
                    px3Var.d.requestFocus();
                    nm.J3(px3Var.d);
                    break;
                }
                break;
        }
    }
}
