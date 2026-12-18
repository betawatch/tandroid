// default package

import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class v99 implements yvc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ aa9 b;
    public final /* synthetic */ TL_stars.SavedStarGift c;

    public /* synthetic */ v99(aa9 aa9Var, TL_stars.SavedStarGift savedStarGift, byte b) {
        this.a = b;
        this.b = aa9Var;
        this.c = savedStarGift;
    }

    @Override // yvc
    public final void a(Object obj) {
        byte b = this.a;
        TL_stars.SavedStarGift savedStarGift = this.c;
        aa9 aa9Var = this.b;
        byte b2 = 1;
        switch (b) {
            case 0:
                aa9Var.a.e.b(new v99(aa9Var, savedStarGift, b2), (String) obj);
                break;
            default:
                TL_stars.TL_starGiftCollection tL_starGiftCollection = (TL_stars.TL_starGiftCollection) obj;
                mxa mxaVar = aa9Var.a;
                qeb qebVar = mxaVar.e;
                int i = tL_starGiftCollection.collection_id;
                qebVar.getClass();
                ArrayList arrayList = new ArrayList();
                arrayList.add(savedStarGift);
                qebVar.a(i, arrayList);
                mxaVar.f(true);
                o3d o3dVar = mxaVar.n;
                int i2 = tL_starGiftCollection.collection_id;
                o3dVar.f(i2, mxaVar.e.f(i2) + 1);
                e eVar = mxaVar.a;
                if (eVar instanceof ProfileActivity) {
                    ((ProfileActivity) eVar).C3(true);
                }
                mxaVar.r();
                d51.b0(eVar).R(savedStarGift.gift.getDocument(), cm.V2(on6.a0(null, null, 2131750320, pcb.q1(savedStarGift.gift), tL_starGiftCollection.title))).j();
                break;
        }
    }
}
