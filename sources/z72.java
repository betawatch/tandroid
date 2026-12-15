// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class z72 implements g62, vd, am7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cnc b;

    public /* synthetic */ z72(cnc cncVar, byte b) {
        this.a = b;
        this.b = cncVar;
    }

    @Override // am7
    public final void a(String str) {
        this.b.a(str);
    }

    @Override // g62
    public final void b(TLRPC.MessageMedia messageMedia, int i, boolean z, int i2, long j) {
        this.b.a(new dq8(messageMedia));
    }

    @Override // vd
    public final void o(de deVar, int i) {
        byte b = this.a;
        cnc cncVar = this.b;
        switch (b) {
            case 1:
                if (cncVar != null) {
                    cncVar.a(Boolean.FALSE);
                    break;
                }
                break;
            default:
                cncVar.a(deVar.h(i, true, true));
                break;
        }
    }
}
