// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vh7 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ FrameLayout c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ vh7(FrameLayout frameLayout, boolean z, Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = frameLayout;
        this.b = z;
        this.d = obj;
        this.e = obj2;
        this.f = obj3;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        Object obj = this.f;
        Object obj2 = this.e;
        Object obj3 = this.d;
        boolean z = this.b;
        FrameLayout frameLayout = this.c;
        byte b2 = 0;
        switch (b) {
            case 0:
                di7 di7Var = (di7) frameLayout;
                Context context = (Context) obj3;
                ii7 ii7Var = (ii7) obj2;
                ii7 ii7Var2 = (ii7) obj;
                ji7 ji7Var = di7Var.g0;
                lh7 lh7Var = ji7Var.d;
                if (!z) {
                    new w51(ji7Var, ji7Var.J).Q(R.raw.star_premium_2, 36, an.S2(oo6.M0(2131750501, null), -1, 0, new th7(di7Var, context, b2), null)).j();
                    break;
                } else {
                    boolean z2 = lh7Var.k;
                    lh7Var.k = !z2;
                    ji7Var.y = false;
                    if (z2) {
                        lh7Var.l = false;
                        if (ii7Var != null) {
                            ii7Var.a(false, true);
                        }
                    }
                    ii7Var2.a(lh7Var.k, true);
                    di7Var.i();
                    di7Var.l(true);
                    break;
                }
            default:
                TL_stars.TL_starGiftCollection tL_starGiftCollection = (TL_stars.TL_starGiftCollection) obj3;
                TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) obj2;
                w66 w66Var = (w66) obj;
                vxa vxaVar = ((la9) frameLayout).a;
                if (z) {
                    vxaVar.e.k(tL_starGiftCollection.collection_id, savedStarGift);
                    w51.b0(vxaVar.a).R(savedStarGift.gift.getDocument(), an.X2(oo6.a0(null, null, 2131749914, hdb.s1(savedStarGift.gift), tL_starGiftCollection.title))).j();
                } else {
                    jfb jfbVar = vxaVar.e;
                    int i = tL_starGiftCollection.collection_id;
                    jfbVar.getClass();
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(savedStarGift);
                    jfbVar.a(i, arrayList);
                    w51.b0(vxaVar.a).R(savedStarGift.gift.getDocument(), an.X2(oo6.a0(null, null, 2131750273, hdb.s1(savedStarGift.gift), tL_starGiftCollection.title))).j();
                }
                w66Var.v();
                vxaVar.r();
                break;
        }
    }
}
