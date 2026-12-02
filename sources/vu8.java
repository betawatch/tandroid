// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vu8 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xu8 b;

    public /* synthetic */ vu8(xu8 xu8Var, byte b) {
        this.a = b;
        this.b = xu8Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        byte b2 = 1;
        xu8 xu8Var = this.b;
        switch (b) {
            case 0:
                TLRPC.TL_help_dismissSuggestion tL_help_dismissSuggestion = new TLRPC.TL_help_dismissSuggestion();
                tL_help_dismissSuggestion.suggestion = "VALIDATE_PASSWORD";
                tL_help_dismissSuggestion.peer = new TLRPC.TL_inputPeerEmpty();
                xu8Var.c.getConnectionsManager().sendRequest(tL_help_dismissSuggestion, new vu8(xu8Var, b2));
                break;
            default:
                xu8Var.c.getMessagesController().a3(true);
                break;
        }
    }
}
