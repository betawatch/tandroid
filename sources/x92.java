// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class x92 implements d82, we, os7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cxc b;

    public /* synthetic */ x92(cxc cxcVar, byte b) {
        this.a = b;
        this.b = cxcVar;
    }

    @Override // os7
    public final void a(String str) {
        this.b.a(str);
    }

    @Override // d82
    public final void b(TLRPC.MessageMedia messageMedia, int i, boolean z, int i2, long j) {
        this.b.a(new hx8(messageMedia));
    }

    @Override // we
    public final void y(ef efVar, int i) {
        byte b = this.a;
        cxc cxcVar = this.b;
        switch (b) {
            case 1:
                if (cxcVar != null) {
                    cxcVar.a(Boolean.FALSE);
                    break;
                }
                break;
            default:
                cxcVar.a(efVar.h(i, true, true));
                break;
        }
    }
}
