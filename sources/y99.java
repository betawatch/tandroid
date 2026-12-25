// default package

import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class y99 implements cxc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ta9 b;

    public /* synthetic */ y99(ta9 ta9Var, byte b) {
        this.a = b;
        this.b = ta9Var;
    }

    @Override // cxc
    public final void a(Object obj) {
        byte b = this.a;
        ta9 ta9Var = this.b;
        switch (b) {
            case 0:
                ta9Var.f(true);
                n4d n4dVar = ta9Var.n;
                int i = ((TL_stars.TL_starGiftCollection) obj).collection_id;
                n4dVar.f(i, ta9Var.e.f(i) + 1);
                e eVar = ta9Var.a;
                if (eVar instanceof ProfileActivity) {
                    ((ProfileActivity) eVar).H3(true);
                }
                ta9Var.r();
                break;
            default:
                ta9Var.e.b(new y99(ta9Var, (byte) 0), (String) obj);
                break;
        }
    }
}
