// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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
                ddaVar.getMessagesController().X3(updates, false);
                break;
            default:
                ddaVar.getMessagesController().X3(updates, false);
                break;
        }
    }
}
