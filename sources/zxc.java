// default package

import org.telegram.tgnet.tl.TL_wallet;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zxc implements ngc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kyc b;

    public /* synthetic */ zxc(kyc kycVar, byte b) {
        this.a = b;
        this.b = kycVar;
    }

    @Override // ngc
    public final void a(Object obj) {
        byte b = this.a;
        kyc kycVar = this.b;
        switch (b) {
            case 0:
                kycVar.q0((String) obj);
                break;
            case 1:
                kycVar.r0 = (TL_wallet.walletTransaction) obj;
                break;
            case 2:
                kycVar.r0 = (TL_wallet.walletTransaction) obj;
                break;
            default:
                kycVar.r0 = (TL_wallet.walletTransaction) obj;
                break;
        }
    }
}
