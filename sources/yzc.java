// default package

import android.text.TextUtils;
import org.telegram.tgnet.tl.TL_wallet;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final /* synthetic */ class yzc implements iic {
    public final /* synthetic */ byte a;
    public final /* synthetic */ j0d b;

    public /* synthetic */ yzc(j0d j0dVar, byte b) {
        this.a = b;
        this.b = j0dVar;
    }

    @Override // iic
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        j0d j0dVar = this.b;
        switch (b) {
            case 0:
                j0dVar.q0((TL_wallet.walletUserAddress) obj);
                break;
            case 1:
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj;
                if (wallettransaction != null) {
                    j0dVar.f0 = wallettransaction.fee;
                    j0dVar.D0();
                    break;
                }
                break;
            case 2:
                TL_wallet.walletUserAddress walletuseraddress = (TL_wallet.walletUserAddress) obj;
                j0dVar.r = false;
                if (!TextUtils.equals((String) obj2, "WALLET_USER_UNAVAILABLE")) {
                    j0dVar.e = walletuseraddress;
                    if (walletuseraddress != null) {
                        j0dVar.h = walletuseraddress.address;
                    }
                    wa waVar = j0dVar.a;
                    if (waVar != null) {
                        waVar.g3.O(true);
                    }
                    j0dVar.C0();
                    j0dVar.s0();
                    rzc rzcVar = j0dVar.w;
                    if (rzcVar != null) {
                        rzcVar.a(j0dVar.h, j0dVar.f);
                        break;
                    }
                } else {
                    j0dVar.finishFragment();
                    break;
                }
                break;
            case 3:
                j0dVar.h0 = (String) obj;
                j0dVar.i0 = ((Boolean) obj2).booleanValue();
                j0dVar.Q.setText(j0dVar.h0);
                j0dVar.Q.setVisibility(TextUtils.isEmpty(j0dVar.h0) ? 8 : 0);
                j0dVar.E0();
                break;
            default:
                j0dVar.h0 = (String) obj;
                j0dVar.i0 = ((Boolean) obj2).booleanValue();
                j0dVar.Q.setText(j0dVar.h0);
                j0dVar.Q.setVisibility(TextUtils.isEmpty(j0dVar.h0) ? 8 : 0);
                j0dVar.E0();
                break;
        }
    }
}
