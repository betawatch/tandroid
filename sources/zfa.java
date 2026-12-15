// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final /* synthetic */ class zfa implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rga b;
    public final /* synthetic */ TLRPC.TL_error c;
    public final /* synthetic */ e d;
    public final /* synthetic */ TLRPC.TL_messages_editMessage e;

    public /* synthetic */ zfa(rga rgaVar, TLRPC.TL_error tL_error, e eVar, TLRPC.TL_messages_editMessage tL_messages_editMessage, byte b) {
        this.a = b;
        this.b = rgaVar;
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
        rga rgaVar = this.b;
        switch (b) {
            case 0:
                dk.c0(rgaVar.currentAccount, tL_error, eVar, tL_messages_editMessage, new Object[0]);
                break;
            default:
                dk.c0(rgaVar.currentAccount, tL_error, eVar, tL_messages_editMessage, new Object[0]);
                break;
        }
    }
}
