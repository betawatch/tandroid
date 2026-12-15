// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class z72 implements g62, vd, ul7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qmc b;

    public /* synthetic */ z72(qmc qmcVar, byte b) {
        this.a = b;
        this.b = qmcVar;
    }

    @Override // ul7
    public final void a(String str) {
        this.b.a(str);
    }

    @Override // g62
    public final void b(TLRPC.MessageMedia messageMedia, int i, boolean z, int i2, long j) {
        this.b.a(new xp8(messageMedia));
    }

    @Override // vd
    public final void o(de deVar, int i) {
        byte b = this.a;
        qmc qmcVar = this.b;
        switch (b) {
            case 1:
                if (qmcVar != null) {
                    qmcVar.a(Boolean.FALSE);
                    break;
                }
                break;
            default:
                qmcVar.a(deVar.h(i, true, true));
                break;
        }
    }
}
