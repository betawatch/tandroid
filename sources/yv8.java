// default package

import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class yv8 implements rfc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ uw8 b;

    public /* synthetic */ yv8(uw8 uw8Var, byte b) {
        this.a = b;
        this.b = uw8Var;
    }

    @Override // rfc
    public final void a(Object obj) {
        byte b = this.a;
        uw8 uw8Var = this.b;
        switch (b) {
            case 0:
                uw8Var.f(true);
                wlc wlcVar = uw8Var.n;
                int i = ((TL_stars.TL_starGiftCollection) obj).collection_id;
                wlcVar.e(i, uw8Var.e.f(i) + 1);
                e eVar = uw8Var.a;
                if (eVar instanceof ProfileActivity) {
                    ((ProfileActivity) eVar).n3(true);
                }
                uw8Var.o();
                break;
            default:
                uw8Var.e.b(new yv8(uw8Var, (byte) 0), (String) obj);
                break;
        }
    }
}
