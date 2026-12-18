// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class x59 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ z59 b;

    public /* synthetic */ x59(z59 z59Var, byte b) {
        this.a = b;
        this.b = z59Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        byte b2 = 1;
        z59 z59Var = this.b;
        switch (b) {
            case 0:
                TLRPC.TL_help_dismissSuggestion tL_help_dismissSuggestion = new TLRPC.TL_help_dismissSuggestion();
                tL_help_dismissSuggestion.suggestion = "VALIDATE_PASSWORD";
                tL_help_dismissSuggestion.peer = new TLRPC.TL_inputPeerEmpty();
                z59Var.c.getConnectionsManager().sendRequest(tL_help_dismissSuggestion, new x59(z59Var, b2));
                break;
            default:
                z59Var.c.getMessagesController().a3(true);
                break;
        }
    }
}
