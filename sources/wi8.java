// default package

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wi8 implements ege {
    public final /* synthetic */ byte a = 2;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ long d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ wi8(xj8 xj8Var, il ilVar, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, ui8 ui8Var) {
        this.e = xj8Var;
        this.b = ilVar;
        this.c = tL_starGiftUnique;
        this.d = j;
        this.f = ui8Var;
    }

    @Override // ege
    public final void a(Object obj) {
        byte b = this.a;
        Object obj2 = this.f;
        Object obj3 = this.c;
        Object obj4 = this.b;
        Object obj5 = this.e;
        switch (b) {
            case 0:
                ((xj8) obj5).O0((il) obj4, (TL_stars.TL_starGiftUnique) obj3, this.d, (ui8) obj2, (TLRPC.TL_payments_paymentFormStarGift) obj);
                break;
            case 1:
                ut9 ut9Var = (ut9) obj5;
                il ilVar = (il) obj4;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj3;
                TLRPC.TL_payments_paymentFormStarGift tL_payments_paymentFormStarGift = (TLRPC.TL_payments_paymentFormStarGift) obj;
                ((df) obj2).dismiss();
                if (tL_payments_paymentFormStarGift != null) {
                    kcb kcbVar = new kcb(ilVar, tL_payments_paymentFormStarGift);
                    Context context = ut9Var.getContext();
                    bqd bqdVar = ut9Var.K0;
                    int i = ut9Var.a;
                    StringBuilder sb = new StringBuilder();
                    sb.append(tL_starGiftUnique.title);
                    sb.append(" #");
                    String l = cz6.l(tL_starGiftUnique.num, ',', sb);
                    long j = this.d;
                    new mcb(context, bqdVar, tL_starGiftUnique, kcbVar, i, j, l, true, new a55(ut9Var, tL_starGiftUnique, j, (byte) 5)).b();
                    break;
                }
                break;
            default:
                long longValue = ((Long) obj3).longValue();
                ((hdb) obj5).i1(this.d, (inc) obj4, longValue, (e31) obj, (a85) obj2);
                break;
        }
    }

    public /* synthetic */ wi8(ut9 ut9Var, df dfVar, il ilVar, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j) {
        this.e = ut9Var;
        this.f = dfVar;
        this.b = ilVar;
        this.c = tL_starGiftUnique;
        this.d = j;
    }

    public /* synthetic */ wi8(hdb hdbVar, long j, inc incVar, Long l, a85 a85Var) {
        this.e = hdbVar;
        this.d = j;
        this.b = incVar;
        this.c = l;
        this.f = a85Var;
    }
}
