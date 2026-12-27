// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final /* synthetic */ class wna implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wpa b;
    public final /* synthetic */ TLRPC.Message c;
    public final /* synthetic */ int d;

    public /* synthetic */ wna(wpa wpaVar, TLRPC.Message message, int i, byte b) {
        this.a = b;
        this.b = wpaVar;
        this.c = message;
        this.d = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.d;
        TLRPC.Message message = this.c;
        wpa wpaVar = this.b;
        switch (b) {
            case 0:
                message.send_state = 2;
                wpaVar.getNotificationCenter().k(23, Integer.valueOf(message.id));
                wpaVar.c0(message.id);
                wpaVar.h0(message.id, i != 0);
                break;
            default:
                message.send_state = 0;
                wpaVar.getNotificationCenter().k(20, Integer.valueOf(i));
                break;
        }
    }
}
