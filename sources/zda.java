// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class zda implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vfa b;
    public final /* synthetic */ TLRPC.Message c;
    public final /* synthetic */ boolean d;

    public /* synthetic */ zda(vfa vfaVar, TLRPC.Message message, boolean z, byte b) {
        this.a = b;
        this.b = vfaVar;
        this.c = message;
        this.d = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        boolean z = this.d;
        TLRPC.Message message = this.c;
        vfa vfaVar = this.b;
        switch (b) {
            case 0:
                vfaVar.c0(message.id);
                vfaVar.h0(message.id, z);
                break;
            case 1:
                vfaVar.c0(message.id);
                vfaVar.h0(message.id, z);
                break;
            default:
                vfaVar.f0(message, z);
                break;
        }
    }
}
