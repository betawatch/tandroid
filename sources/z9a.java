// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final /* synthetic */ class z9a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nca b;
    public final /* synthetic */ TLRPC.Updates c;
    public final /* synthetic */ TLRPC.Message d;
    public final /* synthetic */ boolean e;

    public /* synthetic */ z9a(nca ncaVar, TLRPC.Updates updates, TLRPC.Message message, boolean z, byte b) {
        this.a = b;
        this.b = ncaVar;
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
        nca ncaVar = this.b;
        switch (b) {
            case 0:
                ncaVar.getMessagesController().Y3(updates, false);
                gl.d3(new naa(ncaVar, message, z, (byte) 1));
                break;
            default:
                ncaVar.getMessagesController().Y3(updates, false);
                gl.d3(new naa(ncaVar, message, z, (byte) 0));
                break;
        }
    }
}
