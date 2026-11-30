// default package

import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zv8 implements gfc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gw8 b;
    public final /* synthetic */ TL_stars.SavedStarGift c;

    public /* synthetic */ zv8(gw8 gw8Var, TL_stars.SavedStarGift savedStarGift, byte b) {
        this.a = b;
        this.b = gw8Var;
        this.c = savedStarGift;
    }

    @Override // gfc
    public final void a(Object obj) {
        byte b = this.a;
        TL_stars.SavedStarGift savedStarGift = this.c;
        gw8 gw8Var = this.b;
        byte b2 = 1;
        switch (b) {
            case 0:
                gw8Var.a.e.b(new zv8(gw8Var, savedStarGift, b2), (String) obj);
                break;
            default:
                TL_stars.TL_starGiftCollection tL_starGiftCollection = (TL_stars.TL_starGiftCollection) obj;
                pia piaVar = gw8Var.a;
                mza mzaVar = piaVar.e;
                int i = tL_starGiftCollection.collection_id;
                mzaVar.getClass();
                ArrayList arrayList = new ArrayList();
                arrayList.add(savedStarGift);
                mzaVar.a(i, arrayList);
                piaVar.f(true);
                llc llcVar = piaVar.n;
                int i2 = tL_starGiftCollection.collection_id;
                llcVar.e(i2, piaVar.e.f(i2) + 1);
                e eVar = piaVar.a;
                if (eVar instanceof ProfileActivity) {
                    ((ProfileActivity) eVar).j3(true);
                }
                piaVar.o();
                e31.b0(eVar).R(savedStarGift.gift.getDocument(), gl.T2(sc6.a0(null, null, 2131750346, kxa.u1(savedStarGift.gift), tL_starGiftCollection.title))).j();
                break;
        }
    }
}
