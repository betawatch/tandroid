// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class z92 implements f82, we, ct7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kyc b;

    public /* synthetic */ z92(kyc kycVar, byte b) {
        this.a = b;
        this.b = kycVar;
    }

    @Override // ct7
    public final void a(String str) {
        this.b.a(str);
    }

    @Override // f82
    public final void b(TLRPC.MessageMedia messageMedia, int i, boolean z, int i2, long j) {
        this.b.a(new hy8(messageMedia));
    }

    @Override // we
    public final void y(ef efVar, int i) {
        byte b = this.a;
        kyc kycVar = this.b;
        switch (b) {
            case 1:
                if (kycVar != null) {
                    kycVar.a(Boolean.FALSE);
                    break;
                }
                break;
            default:
                kycVar.a(efVar.h(i, true, true));
                break;
        }
    }
}
