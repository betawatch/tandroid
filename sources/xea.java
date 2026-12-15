// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final /* synthetic */ class xea implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tga b;
    public final /* synthetic */ TLRPC.Message c;
    public final /* synthetic */ int d;

    public /* synthetic */ xea(tga tgaVar, TLRPC.Message message, int i, byte b) {
        this.a = b;
        this.b = tgaVar;
        this.c = message;
        this.d = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.d;
        TLRPC.Message message = this.c;
        tga tgaVar = this.b;
        switch (b) {
            case 0:
                message.send_state = 2;
                tgaVar.getNotificationCenter().k(23, Integer.valueOf(message.id));
                tgaVar.c0(message.id);
                tgaVar.h0(message.id, i != 0);
                break;
            default:
                message.send_state = 0;
                tgaVar.getNotificationCenter().k(20, Integer.valueOf(i));
                break;
        }
    }
}
