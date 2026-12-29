// default package

import android.text.TextUtils;
import org.telegram.tgnet.tl.TL_wallet;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final /* synthetic */ class wuf implements nbf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gvf b;

    public /* synthetic */ wuf(gvf gvfVar, byte b) {
        this.a = b;
        this.b = gvfVar;
    }

    @Override // nbf
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        gvf gvfVar = this.b;
        switch (b) {
            case 0:
                gvfVar.y0((x4d) obj);
                break;
            case 1:
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj;
                if (wallettransaction != null) {
                    gvfVar.i0 = wallettransaction.fee;
                    gvfVar.L0();
                    break;
                }
                break;
            case 2:
                x4d x4dVar = (x4d) obj;
                gvfVar.r = false;
                if (!TextUtils.equals((String) obj2, "WALLET_USER_UNAVAILABLE")) {
                    gvfVar.e = x4dVar;
                    if (x4dVar != null) {
                        gvfVar.h = x4dVar.address;
                    }
                    xa xaVar = gvfVar.a;
                    if (xaVar != null) {
                        xaVar.j3.O(true);
                    }
                    gvfVar.K0();
                    gvfVar.A0();
                    puf pufVar = gvfVar.w;
                    if (pufVar != null) {
                        pufVar.a(gvfVar.f, gvfVar.h);
                        break;
                    }
                } else {
                    gvfVar.finishFragment();
                    break;
                }
                break;
            case 3:
                gvfVar.k0 = (String) obj;
                gvfVar.l0 = ((Boolean) obj2).booleanValue();
                gvfVar.T.setText(gvfVar.k0);
                gvfVar.T.setVisibility(TextUtils.isEmpty(gvfVar.k0) ? 8 : 0);
                gvfVar.M0();
                break;
            default:
                gvfVar.k0 = (String) obj;
                gvfVar.l0 = ((Boolean) obj2).booleanValue();
                gvfVar.T.setText(gvfVar.k0);
                gvfVar.T.setVisibility(TextUtils.isEmpty(gvfVar.k0) ? 8 : 0);
                gvfVar.M0();
                break;
        }
    }
}
