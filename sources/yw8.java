// default package

import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class yw8 implements ngc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tx8 b;

    public /* synthetic */ yw8(tx8 tx8Var, byte b) {
        this.a = b;
        this.b = tx8Var;
    }

    @Override // ngc
    public final void a(Object obj) {
        byte b = this.a;
        tx8 tx8Var = this.b;
        switch (b) {
            case 0:
                tx8Var.f(true);
                tmc tmcVar = tx8Var.n;
                int i = ((TL_stars.TL_starGiftCollection) obj).collection_id;
                tmcVar.e(i, tx8Var.e.f(i) + 1);
                e eVar = tx8Var.a;
                if (eVar instanceof ProfileActivity) {
                    ((ProfileActivity) eVar).j3(true);
                }
                tx8Var.o();
                break;
            default:
                tx8Var.e.b(new yw8(tx8Var, (byte) 0), (String) obj);
                break;
        }
    }
}
