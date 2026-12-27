// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final /* synthetic */ class xma implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xoa b;
    public final /* synthetic */ TLRPC.Message c;
    public final /* synthetic */ int d;

    public /* synthetic */ xma(xoa xoaVar, TLRPC.Message message, int i, byte b) {
        this.a = b;
        this.b = xoaVar;
        this.c = message;
        this.d = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.d;
        TLRPC.Message message = this.c;
        xoa xoaVar = this.b;
        switch (b) {
            case 0:
                message.send_state = 2;
                xoaVar.getNotificationCenter().k(23, Integer.valueOf(message.id));
                xoaVar.c0(message.id);
                xoaVar.h0(message.id, i != 0);
                break;
            default:
                message.send_state = 0;
                xoaVar.getNotificationCenter().k(20, Integer.valueOf(i));
                break;
        }
    }
}
