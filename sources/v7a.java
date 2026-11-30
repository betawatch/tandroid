// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final /* synthetic */ class v7a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ eaa b;
    public final /* synthetic */ TLRPC.Updates c;

    public /* synthetic */ v7a(eaa eaaVar, TLRPC.Updates updates, byte b) {
        this.a = b;
        this.b = eaaVar;
        this.c = updates;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.Updates updates = this.c;
        eaa eaaVar = this.b;
        switch (b) {
            case 0:
                eaaVar.getMessagesController().Y3(updates, false);
                break;
            default:
                eaaVar.getMessagesController().Y3(updates, false);
                break;
        }
    }
}
