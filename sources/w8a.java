// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final /* synthetic */ class w8a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kba b;
    public final /* synthetic */ TLRPC.Updates c;
    public final /* synthetic */ TLRPC.Message d;
    public final /* synthetic */ boolean e;

    public /* synthetic */ w8a(kba kbaVar, TLRPC.Updates updates, TLRPC.Message message, boolean z, byte b) {
        this.a = b;
        this.b = kbaVar;
        this.c = updates;
        this.d = message;
        this.e = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        boolean z = this.e;
        TLRPC.Message message = this.d;
        TLRPC.Updates updates = this.c;
        kba kbaVar = this.b;
        switch (b) {
            case 0:
                kbaVar.getMessagesController().Y3(updates, false);
                hl.d3(new k9a(kbaVar, message, z, (byte) 1));
                break;
            default:
                kbaVar.getMessagesController().Y3(updates, false);
                hl.d3(new k9a(kbaVar, message, z, (byte) 0));
                break;
        }
    }
}
