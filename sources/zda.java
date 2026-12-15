// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final /* synthetic */ class zda implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nga b;
    public final /* synthetic */ TLRPC.Updates c;
    public final /* synthetic */ TLRPC.Message d;
    public final /* synthetic */ boolean e;

    public /* synthetic */ zda(nga ngaVar, TLRPC.Updates updates, TLRPC.Message message, boolean z, byte b) {
        this.a = b;
        this.b = ngaVar;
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
        nga ngaVar = this.b;
        switch (b) {
            case 0:
                ngaVar.getMessagesController().Z3(updates, false);
                bm.f3(new nea(ngaVar, message, z, (byte) 1));
                break;
            default:
                ngaVar.getMessagesController().Z3(updates, false);
                bm.f3(new nea(ngaVar, message, z, (byte) 0));
                break;
        }
    }
}
