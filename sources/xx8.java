// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class xx8 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zx8 b;

    public /* synthetic */ xx8(zx8 zx8Var, byte b) {
        this.a = b;
        this.b = zx8Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        byte b2 = 1;
        zx8 zx8Var = this.b;
        switch (b) {
            case 0:
                TLRPC.TL_help_dismissSuggestion tL_help_dismissSuggestion = new TLRPC.TL_help_dismissSuggestion();
                tL_help_dismissSuggestion.suggestion = "VALIDATE_PASSWORD";
                tL_help_dismissSuggestion.peer = new TLRPC.TL_inputPeerEmpty();
                zx8Var.c.getConnectionsManager().sendRequest(tL_help_dismissSuggestion, new xx8(zx8Var, b2));
                break;
            default:
                zx8Var.c.getMessagesController().a3(true);
                break;
        }
    }
}
