// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final /* synthetic */ class zma implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ epa b;
    public final /* synthetic */ TLRPC.Updates c;

    public /* synthetic */ zma(epa epaVar, TLRPC.Updates updates, byte b) {
        this.a = b;
        this.b = epaVar;
        this.c = updates;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.Updates updates = this.c;
        epa epaVar = this.b;
        switch (b) {
            case 0:
                epaVar.getMessagesController().e4(updates, false);
                break;
            default:
                epaVar.getMessagesController().e4(updates, false);
                break;
        }
    }
}
