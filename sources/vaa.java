// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final /* synthetic */ class vaa implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dda b;
    public final /* synthetic */ TLRPC.Updates c;

    public /* synthetic */ vaa(dda ddaVar, TLRPC.Updates updates, byte b) {
        this.a = b;
        this.b = ddaVar;
        this.c = updates;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.Updates updates = this.c;
        dda ddaVar = this.b;
        switch (b) {
            case 0:
                ddaVar.getMessagesController().Z3(updates, false);
                break;
            default:
                ddaVar.getMessagesController().Z3(updates, false);
                break;
        }
    }
}
