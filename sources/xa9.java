// default package

import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xa9 implements kyc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sb9 b;

    public /* synthetic */ xa9(sb9 sb9Var, byte b) {
        this.a = b;
        this.b = sb9Var;
    }

    @Override // kyc
    public final void a(Object obj) {
        byte b = this.a;
        sb9 sb9Var = this.b;
        switch (b) {
            case 0:
                sb9Var.f(true);
                y5d y5dVar = sb9Var.n;
                int i = ((TL_stars.TL_starGiftCollection) obj).collection_id;
                y5dVar.f(i, sb9Var.e.f(i) + 1);
                e eVar = sb9Var.a;
                if (eVar instanceof ProfileActivity) {
                    ((ProfileActivity) eVar).H3(true);
                }
                sb9Var.r();
                break;
            default:
                sb9Var.e.b(new xa9(sb9Var, (byte) 0), (String) obj);
                break;
        }
    }
}
