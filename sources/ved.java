// default package

import android.text.TextUtils;
import org.telegram.tgnet.tl.TL_wallet;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ved implements rvc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ffd b;

    public /* synthetic */ ved(ffd ffdVar, byte b) {
        this.a = b;
        this.b = ffdVar;
    }

    @Override // rvc
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        ffd ffdVar = this.b;
        switch (b) {
            case 0:
                ffdVar.x0((TL_wallet.walletUserAddress) obj);
                break;
            case 1:
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj;
                if (wallettransaction != null) {
                    ffdVar.i0 = wallettransaction.fee;
                    ffdVar.L0();
                    break;
                }
                break;
            case 2:
                TL_wallet.walletUserAddress walletuseraddress = (TL_wallet.walletUserAddress) obj;
                ffdVar.r = false;
                if (!TextUtils.equals((String) obj2, "WALLET_USER_UNAVAILABLE")) {
                    ffdVar.e = walletuseraddress;
                    if (walletuseraddress != null) {
                        ffdVar.h = walletuseraddress.address;
                    }
                    za zaVar = ffdVar.a;
                    if (zaVar != null) {
                        zaVar.k3.O(true);
                    }
                    ffdVar.K0();
                    ffdVar.A0();
                    ned nedVar = ffdVar.w;
                    if (nedVar != null) {
                        nedVar.a(ffdVar.h, ffdVar.f);
                        break;
                    }
                } else {
                    ffdVar.finishFragment();
                    break;
                }
                break;
            case 3:
                ffdVar.k0 = (String) obj;
                ffdVar.l0 = ((Boolean) obj2).booleanValue();
                ffdVar.T.setText(ffdVar.k0);
                ffdVar.T.setVisibility(TextUtils.isEmpty(ffdVar.k0) ? 8 : 0);
                ffdVar.M0();
                break;
            default:
                ffdVar.k0 = (String) obj;
                ffdVar.l0 = ((Boolean) obj2).booleanValue();
                ffdVar.T.setText(ffdVar.k0);
                ffdVar.T.setVisibility(TextUtils.isEmpty(ffdVar.k0) ? 8 : 0);
                ffdVar.M0();
                break;
        }
    }
}
