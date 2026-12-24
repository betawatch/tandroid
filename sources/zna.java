// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final /* synthetic */ class zna implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ eqa b;
    public final /* synthetic */ TLRPC.Updates c;

    public /* synthetic */ zna(eqa eqaVar, TLRPC.Updates updates, byte b) {
        this.a = b;
        this.b = eqaVar;
        this.c = updates;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.Updates updates = this.c;
        eqa eqaVar = this.b;
        switch (b) {
            case 0:
                eqaVar.getMessagesController().d4(updates, false);
                break;
            default:
                eqaVar.getMessagesController().d4(updates, false);
                break;
        }
    }
}
