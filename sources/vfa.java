// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final /* synthetic */ class vfa implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bga b;
    public final /* synthetic */ TLRPC.TL_encryptedChatDiscarded c;

    public /* synthetic */ vfa(bga bgaVar, TLRPC.TL_encryptedChatDiscarded tL_encryptedChatDiscarded, byte b) {
        this.a = b;
        this.b = bgaVar;
        this.c = tL_encryptedChatDiscarded;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.TL_encryptedChatDiscarded tL_encryptedChatDiscarded = this.c;
        bga bgaVar = this.b;
        switch (b) {
            case 0:
                bgaVar.getMessagesController().k4(tL_encryptedChatDiscarded, false);
                bgaVar.getNotificationCenter().k(38, tL_encryptedChatDiscarded);
                break;
            default:
                bgaVar.getMessagesController().k4(tL_encryptedChatDiscarded, false);
                bgaVar.getMessagesStorage().a2(tL_encryptedChatDiscarded);
                bgaVar.getNotificationCenter().k(38, tL_encryptedChatDiscarded);
                break;
        }
    }
}
