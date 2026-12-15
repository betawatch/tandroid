// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xy8 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zy8 b;

    public /* synthetic */ xy8(zy8 zy8Var, byte b) {
        this.a = b;
        this.b = zy8Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        byte b2 = 1;
        zy8 zy8Var = this.b;
        switch (b) {
            case 0:
                TLRPC.TL_help_dismissSuggestion tL_help_dismissSuggestion = new TLRPC.TL_help_dismissSuggestion();
                tL_help_dismissSuggestion.suggestion = "VALIDATE_PASSWORD";
                tL_help_dismissSuggestion.peer = new TLRPC.TL_inputPeerEmpty();
                zy8Var.c.getConnectionsManager().sendRequest(tL_help_dismissSuggestion, new xy8(zy8Var, b2));
                break;
            default:
                zy8Var.c.getMessagesController().a3(true);
                break;
        }
    }
}
