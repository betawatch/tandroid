// default package

import android.text.TextUtils;
import org.telegram.tgnet.tl.TL_wallet;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class yxc implements ggc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kyc b;

    public /* synthetic */ yxc(kyc kycVar, byte b) {
        this.a = b;
        this.b = kycVar;
    }

    @Override // ggc
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        kyc kycVar = this.b;
        switch (b) {
            case 0:
                kycVar.p0((TL_wallet.walletUserAddress) obj);
                break;
            case 1:
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj;
                if (wallettransaction != null) {
                    kycVar.f0 = wallettransaction.fee;
                    kycVar.C0();
                    break;
                }
                break;
            case 2:
                TL_wallet.walletUserAddress walletuseraddress = (TL_wallet.walletUserAddress) obj;
                kycVar.r = false;
                if (!TextUtils.equals((String) obj2, "WALLET_USER_UNAVAILABLE")) {
                    kycVar.e = walletuseraddress;
                    if (walletuseraddress != null) {
                        kycVar.h = walletuseraddress.address;
                    }
                    wa waVar = kycVar.a;
                    if (waVar != null) {
                        waVar.g3.O(true);
                    }
                    kycVar.B0();
                    kycVar.r0();
                    rxc rxcVar = kycVar.w;
                    if (rxcVar != null) {
                        rxcVar.a(kycVar.h, kycVar.f);
                        break;
                    }
                } else {
                    kycVar.finishFragment();
                    break;
                }
                break;
            case 3:
                kycVar.h0 = (String) obj;
                kycVar.i0 = ((Boolean) obj2).booleanValue();
                kycVar.Q.setText(kycVar.h0);
                kycVar.Q.setVisibility(TextUtils.isEmpty(kycVar.h0) ? 8 : 0);
                kycVar.D0();
                break;
            default:
                kycVar.h0 = (String) obj;
                kycVar.i0 = ((Boolean) obj2).booleanValue();
                kycVar.Q.setText(kycVar.h0);
                kycVar.Q.setVisibility(TextUtils.isEmpty(kycVar.h0) ? 8 : 0);
                kycVar.D0();
                break;
        }
    }
}
