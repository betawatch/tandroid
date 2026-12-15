// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class z72 implements g62, vd, xl7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xmc b;

    public /* synthetic */ z72(xmc xmcVar, byte b) {
        this.a = b;
        this.b = xmcVar;
    }

    @Override // xl7
    public final void a(String str) {
        this.b.a(str);
    }

    @Override // g62
    public final void b(TLRPC.MessageMedia messageMedia, int i, boolean z, int i2, long j) {
        this.b.a(new aq8(messageMedia));
    }

    @Override // vd
    public final void o(de deVar, int i) {
        byte b = this.a;
        xmc xmcVar = this.b;
        switch (b) {
            case 1:
                if (xmcVar != null) {
                    xmcVar.a(Boolean.FALSE);
                    break;
                }
                break;
            default:
                xmcVar.a(deVar.h(i, true, true));
                break;
        }
    }
}
