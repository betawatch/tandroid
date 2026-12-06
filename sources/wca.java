// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final /* synthetic */ class wca implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vea b;
    public final /* synthetic */ TLRPC.Message c;
    public final /* synthetic */ boolean d;

    public /* synthetic */ wca(vea veaVar, TLRPC.Message message, boolean z, byte b) {
        this.a = b;
        this.b = veaVar;
        this.c = message;
        this.d = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        boolean z = this.d;
        TLRPC.Message message = this.c;
        vea veaVar = this.b;
        switch (b) {
            case 0:
                veaVar.c0(message.id);
                veaVar.h0(message.id, z);
                break;
            case 1:
                veaVar.c0(message.id);
                veaVar.h0(message.id, z);
                break;
            default:
                veaVar.f0(message, z);
                break;
        }
    }
}
