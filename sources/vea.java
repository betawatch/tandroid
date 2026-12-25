// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final /* synthetic */ class vea implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bfa b;
    public final /* synthetic */ TLRPC.TL_encryptedChatDiscarded c;

    public /* synthetic */ vea(bfa bfaVar, TLRPC.TL_encryptedChatDiscarded tL_encryptedChatDiscarded, byte b) {
        this.a = b;
        this.b = bfaVar;
        this.c = tL_encryptedChatDiscarded;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.TL_encryptedChatDiscarded tL_encryptedChatDiscarded = this.c;
        bfa bfaVar = this.b;
        switch (b) {
            case 0:
                bfaVar.getMessagesController().l4(tL_encryptedChatDiscarded, false);
                bfaVar.getNotificationCenter().k(38, tL_encryptedChatDiscarded);
                break;
            default:
                bfaVar.getMessagesController().l4(tL_encryptedChatDiscarded, false);
                bfaVar.getMessagesStorage().a2(tL_encryptedChatDiscarded);
                bfaVar.getNotificationCenter().k(38, tL_encryptedChatDiscarded);
                break;
        }
    }
}
