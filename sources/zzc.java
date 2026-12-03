// default package

import android.text.TextUtils;
import org.telegram.tgnet.tl.TL_wallet;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zzc implements jic {
    public final /* synthetic */ byte a;
    public final /* synthetic */ k0d b;

    public /* synthetic */ zzc(k0d k0dVar, byte b) {
        this.a = b;
        this.b = k0dVar;
    }

    @Override // jic
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        k0d k0dVar = this.b;
        switch (b) {
            case 0:
                k0dVar.q0((TL_wallet.walletUserAddress) obj);
                break;
            case 1:
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj;
                if (wallettransaction != null) {
                    k0dVar.f0 = wallettransaction.fee;
                    k0dVar.D0();
                    break;
                }
                break;
            case 2:
                TL_wallet.walletUserAddress walletuseraddress = (TL_wallet.walletUserAddress) obj;
                k0dVar.r = false;
                if (!TextUtils.equals((String) obj2, "WALLET_USER_UNAVAILABLE")) {
                    k0dVar.e = walletuseraddress;
                    if (walletuseraddress != null) {
                        k0dVar.h = walletuseraddress.address;
                    }
                    wa waVar = k0dVar.a;
                    if (waVar != null) {
                        waVar.g3.O(true);
                    }
                    k0dVar.C0();
                    k0dVar.s0();
                    szc szcVar = k0dVar.w;
                    if (szcVar != null) {
                        szcVar.a(k0dVar.h, k0dVar.f);
                        break;
                    }
                } else {
                    k0dVar.finishFragment();
                    break;
                }
                break;
            case 3:
                k0dVar.h0 = (String) obj;
                k0dVar.i0 = ((Boolean) obj2).booleanValue();
                k0dVar.Q.setText(k0dVar.h0);
                k0dVar.Q.setVisibility(TextUtils.isEmpty(k0dVar.h0) ? 8 : 0);
                k0dVar.E0();
                break;
            default:
                k0dVar.h0 = (String) obj;
                k0dVar.i0 = ((Boolean) obj2).booleanValue();
                k0dVar.Q.setText(k0dVar.h0);
                k0dVar.Q.setVisibility(TextUtils.isEmpty(k0dVar.h0) ? 8 : 0);
                k0dVar.E0();
                break;
        }
    }
}
