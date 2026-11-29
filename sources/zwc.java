// default package

import android.text.TextUtils;
import org.telegram.tgnet.tl.TL_wallet;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zwc implements kfc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jxc b;

    public /* synthetic */ zwc(jxc jxcVar, byte b) {
        this.a = b;
        this.b = jxcVar;
    }

    @Override // kfc
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        jxc jxcVar = this.b;
        switch (b) {
            case 0:
                jxcVar.q0((TL_wallet.walletUserAddress) obj);
                break;
            case 1:
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj;
                if (wallettransaction != null) {
                    jxcVar.f0 = wallettransaction.fee;
                    jxcVar.D0();
                    break;
                }
                break;
            case 2:
                TL_wallet.walletUserAddress walletuseraddress = (TL_wallet.walletUserAddress) obj;
                jxcVar.r = false;
                if (!TextUtils.equals((String) obj2, "WALLET_USER_UNAVAILABLE")) {
                    jxcVar.e = walletuseraddress;
                    if (walletuseraddress != null) {
                        jxcVar.h = walletuseraddress.address;
                    }
                    wa waVar = jxcVar.a;
                    if (waVar != null) {
                        waVar.g3.O(true);
                    }
                    jxcVar.C0();
                    jxcVar.s0();
                    qwc qwcVar = jxcVar.w;
                    if (qwcVar != null) {
                        qwcVar.a(jxcVar.h, jxcVar.f);
                        break;
                    }
                } else {
                    jxcVar.finishFragment();
                    break;
                }
                break;
            case 3:
                jxcVar.h0 = (String) obj;
                jxcVar.i0 = ((Boolean) obj2).booleanValue();
                jxcVar.Q.setText(jxcVar.h0);
                jxcVar.Q.setVisibility(TextUtils.isEmpty(jxcVar.h0) ? 8 : 0);
                jxcVar.E0();
                break;
            default:
                jxcVar.h0 = (String) obj;
                jxcVar.i0 = ((Boolean) obj2).booleanValue();
                jxcVar.Q.setText(jxcVar.h0);
                jxcVar.Q.setVisibility(TextUtils.isEmpty(jxcVar.h0) ? 8 : 0);
                jxcVar.E0();
                break;
        }
    }
}
