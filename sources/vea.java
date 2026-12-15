// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final /* synthetic */ class vea implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rga b;
    public final /* synthetic */ TLRPC.Message c;
    public final /* synthetic */ int d;

    public /* synthetic */ vea(rga rgaVar, TLRPC.Message message, int i, byte b) {
        this.a = b;
        this.b = rgaVar;
        this.c = message;
        this.d = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.d;
        TLRPC.Message message = this.c;
        rga rgaVar = this.b;
        switch (b) {
            case 0:
                message.send_state = 2;
                rgaVar.getNotificationCenter().k(23, Integer.valueOf(message.id));
                rgaVar.c0(message.id);
                rgaVar.h0(message.id, i != 0);
                break;
            default:
                message.send_state = 0;
                rgaVar.getNotificationCenter().k(20, Integer.valueOf(i));
                break;
        }
    }
}
