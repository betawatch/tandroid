// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class vda implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vfa b;
    public final /* synthetic */ TLRPC.Message c;
    public final /* synthetic */ int d;

    public /* synthetic */ vda(vfa vfaVar, TLRPC.Message message, int i, byte b) {
        this.a = b;
        this.b = vfaVar;
        this.c = message;
        this.d = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.d;
        TLRPC.Message message = this.c;
        vfa vfaVar = this.b;
        switch (b) {
            case 0:
                message.send_state = 2;
                vfaVar.getNotificationCenter().k(23, Integer.valueOf(message.id));
                vfaVar.c0(message.id);
                vfaVar.h0(message.id, i != 0);
                break;
            default:
                message.send_state = 0;
                vfaVar.getNotificationCenter().k(20, Integer.valueOf(i));
                break;
        }
    }
}
