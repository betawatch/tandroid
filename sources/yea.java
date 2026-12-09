// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final /* synthetic */ class yea implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qfa b;
    public final /* synthetic */ TLRPC.TL_error c;
    public final /* synthetic */ e d;
    public final /* synthetic */ TLRPC.TL_messages_editMessage e;

    public /* synthetic */ yea(qfa qfaVar, TLRPC.TL_error tL_error, e eVar, TLRPC.TL_messages_editMessage tL_messages_editMessage, byte b) {
        this.a = b;
        this.b = qfaVar;
        this.c = tL_error;
        this.d = eVar;
        this.e = tL_messages_editMessage;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.TL_messages_editMessage tL_messages_editMessage = this.e;
        e eVar = this.d;
        TLRPC.TL_error tL_error = this.c;
        qfa qfaVar = this.b;
        switch (b) {
            case 0:
                dk.c0(qfaVar.currentAccount, tL_error, eVar, tL_messages_editMessage, new Object[0]);
                break;
            default:
                dk.c0(qfaVar.currentAccount, tL_error, eVar, tL_messages_editMessage, new Object[0]);
                break;
        }
    }
}
