// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_help_dismissSuggestion;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xb3 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ac3 b;

    public /* synthetic */ xb3(ac3 ac3Var, byte b) {
        this.a = b;
        this.b = ac3Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        byte b2 = 1;
        ac3 ac3Var = this.b;
        switch (b) {
            case 0:
                TLMethod_help_dismissSuggestion tLMethod_help_dismissSuggestion = new TLMethod_help_dismissSuggestion();
                tLMethod_help_dismissSuggestion.suggestion = "VALIDATE_PASSWORD";
                tLMethod_help_dismissSuggestion.peer = new TLRPC.TL_inputPeerEmpty();
                ac3Var.getConnectionsManager().sendRequest(tLMethod_help_dismissSuggestion, new xb3(ac3Var, b2));
                break;
            default:
                ac3Var.getMessagesController().b3(true);
                break;
        }
    }
}
