// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import java.io.Serializable;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_wallet;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zv7 implements ggc {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ long b;
    public final /* synthetic */ TL_stars.TL_starGiftUnique c;
    public final /* synthetic */ Context d;
    public final /* synthetic */ int e;
    public final /* synthetic */ trb f;
    public final /* synthetic */ String g;
    public final /* synthetic */ Runnable h;

    public /* synthetic */ zv7(long j, TL_stars.TL_starGiftUnique tL_starGiftUnique, Context context, int i, trb trbVar, String str, dva dvaVar) {
        this.b = j;
        this.c = tL_starGiftUnique;
        this.d = context;
        this.e = i;
        this.f = trbVar;
        this.g = str;
        this.h = dvaVar;
    }

    @Override // ggc
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        Runnable runnable = this.h;
        switch (b) {
            case 0:
                dva dvaVar = (dva) runnable;
                s45 s45Var = (s45) obj;
                Boolean bool = (Boolean) obj2;
                TL_wallet.walletOnchainGiftActionChangePrice walletonchaingiftactionchangeprice = new TL_wallet.walletOnchainGiftActionChangePrice();
                pj pjVar = pj.b;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = this.c;
                long j = tL_starGiftUnique.getResellAmount(pjVar).b;
                if (j > 0) {
                    walletonchaingiftactionchangeprice.flags |= 1;
                    walletonchaingiftactionchangeprice.old_price = j;
                }
                long j2 = this.b;
                walletonchaingiftactionchangeprice.new_price = j2;
                s45Var.h = walletonchaingiftactionchangeprice;
                s45Var.i = tL_starGiftUnique;
                Context context = this.d;
                int i = this.e;
                trb trbVar = this.f;
                pv7 pv7Var = new pv7(context, i, tL_starGiftUnique, trbVar);
                String M0 = xd6.M0(2131750215, null);
                String l = lw7.l(j2);
                String str = this.g;
                pv7Var.h1(hl.T2(xd6.a0(null, null, 2131749606, str, l)), M0);
                String M02 = xd6.M0(2131749488, null);
                SpannableStringBuilder m = lw7.m(j2);
                fnb fnbVar = pv7Var.Y1;
                fnbVar.g(M02, m, null, null);
                lw7.c(pv7Var, j2, lw7.g(tL_starGiftUnique), trbVar);
                fnbVar.g(xd6.M0(2131749493, null), lw7.j(s45Var.b), null, null);
                pv7Var.e1(xd6.M0(2131750215, null));
                pv7Var.p2 = 2131749568;
                pv7Var.f1(s45Var);
                pv7Var.d1(new vy((Object) dvaVar, (Object) tL_starGiftUnique, (Serializable) str, i, j2, (byte) 10), new n8c((Object) tL_starGiftUnique, (Object) str, j2, (byte) 6), new aw7(context, i, trbVar, pv7Var, bool, (byte) 2));
                pv7Var.show();
                break;
            default:
                dva dvaVar2 = (dva) runnable;
                s45 s45Var2 = (s45) obj;
                Boolean bool2 = (Boolean) obj2;
                TL_wallet.walletOnchainGiftActionChangePrice walletonchaingiftactionchangeprice2 = new TL_wallet.walletOnchainGiftActionChangePrice();
                long j3 = this.b;
                walletonchaingiftactionchangeprice2.new_price = j3;
                s45Var2.h = walletonchaingiftactionchangeprice2;
                TL_stars.TL_starGiftUnique tL_starGiftUnique2 = this.c;
                s45Var2.i = tL_starGiftUnique2;
                Context context2 = this.d;
                int i2 = this.e;
                byte b2 = 1;
                trb trbVar2 = this.f;
                pv7 pv7Var2 = new pv7(context2, i2, tL_starGiftUnique2, trbVar2);
                String M03 = xd6.M0(bool2.booleanValue() ? 2131749482 : 2131749469, null);
                int i3 = bool2.booleanValue() ? 2131749481 : 2131749483;
                String l2 = lw7.l(j3);
                String str2 = this.g;
                pv7Var2.h1(hl.T2(xd6.a0(null, null, i3, str2, l2)), M03);
                String M04 = xd6.M0(2131749488, null);
                SpannableStringBuilder m2 = lw7.m(j3);
                fnb fnbVar2 = pv7Var2.Y1;
                fnbVar2.g(M04, m2, null, null);
                lw7.c(pv7Var2, j3, lw7.g(tL_starGiftUnique2), trbVar2);
                fnbVar2.g(xd6.M0(2131749493, null), lw7.j(s45Var2.b), null, null);
                lw7.b(pv7Var2, tL_starGiftUnique2);
                pv7Var2.g1(xd6.M0(bool2.booleanValue() ? 2131749477 : 2131749480, null));
                pv7Var2.e1(xd6.M0(2131749484, null));
                pv7Var2.p2 = 2131749568;
                pv7Var2.f1(s45Var2);
                pv7Var2.d1(new he(dvaVar2, tL_starGiftUnique2, bool2, str2, i2, j3, (byte) 3), new jp7(tL_starGiftUnique2, bool2, str2, b2), new aw7(context2, i2, trbVar2, pv7Var2, bool2, (byte) 3));
                pv7Var2.show();
                break;
        }
    }

    public /* synthetic */ zv7(TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, Context context, int i, trb trbVar, String str, dva dvaVar) {
        this.c = tL_starGiftUnique;
        this.b = j;
        this.d = context;
        this.e = i;
        this.f = trbVar;
        this.g = str;
        this.h = dvaVar;
    }
}
