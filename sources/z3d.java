// default package

import android.text.TextUtils;
import org.telegram.tgnet.tl.TL_wallet;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes3.dex */
public final /* synthetic */ class z3d implements jmc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ j4d b;

    public /* synthetic */ z3d(j4d j4dVar, byte b) {
        this.a = b;
        this.b = j4dVar;
    }

    @Override // jmc
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        j4d j4dVar = this.b;
        switch (b) {
            case 0:
                j4dVar.r0((TL_wallet.walletUserAddress) obj);
                break;
            case 1:
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj;
                if (wallettransaction != null) {
                    j4dVar.f0 = wallettransaction.fee;
                    j4dVar.E0();
                    break;
                }
                break;
            case 2:
                TL_wallet.walletUserAddress walletuseraddress = (TL_wallet.walletUserAddress) obj;
                j4dVar.r = false;
                if (!TextUtils.equals((String) obj2, "WALLET_USER_UNAVAILABLE")) {
                    j4dVar.e = walletuseraddress;
                    if (walletuseraddress != null) {
                        j4dVar.h = walletuseraddress.address;
                    }
                    za zaVar = j4dVar.a;
                    if (zaVar != null) {
                        zaVar.h3.O(true);
                    }
                    j4dVar.D0();
                    j4dVar.t0();
                    r3d r3dVar = j4dVar.w;
                    if (r3dVar != null) {
                        r3dVar.a(j4dVar.h, j4dVar.f);
                        break;
                    }
                } else {
                    j4dVar.finishFragment();
                    break;
                }
                break;
            case 3:
                j4dVar.h0 = (String) obj;
                j4dVar.i0 = ((Boolean) obj2).booleanValue();
                j4dVar.Q.setText(j4dVar.h0);
                j4dVar.Q.setVisibility(TextUtils.isEmpty(j4dVar.h0) ? 8 : 0);
                j4dVar.F0();
                break;
            default:
                j4dVar.h0 = (String) obj;
                j4dVar.i0 = ((Boolean) obj2).booleanValue();
                j4dVar.Q.setText(j4dVar.h0);
                j4dVar.Q.setVisibility(TextUtils.isEmpty(j4dVar.h0) ? 8 : 0);
                j4dVar.F0();
                break;
        }
    }
}
