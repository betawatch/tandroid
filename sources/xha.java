// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final /* synthetic */ class xha implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pia b;
    public final /* synthetic */ TLRPC.Updates c;
    public final /* synthetic */ TLRPC.Message d;
    public final /* synthetic */ boolean e;

    public /* synthetic */ xha(pia piaVar, TLRPC.Updates updates, TLRPC.Message message, boolean z, byte b) {
        this.a = b;
        this.b = piaVar;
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
        pia piaVar = this.b;
        switch (b) {
            case 0:
                piaVar.getMessagesController().b4(updates, false);
                bm.g3(new sga(piaVar, message, z, (byte) 1));
                break;
            default:
                piaVar.getMessagesController().b4(updates, false);
                bm.g3(new sga(piaVar, message, z, (byte) 0));
                break;
        }
    }
}
