// default package

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class yj8 implements qhe {
    public final /* synthetic */ byte a = 2;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ long d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ yj8(yk8 yk8Var, il ilVar, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, wj8 wj8Var) {
        this.e = yk8Var;
        this.b = ilVar;
        this.c = tL_starGiftUnique;
        this.d = j;
        this.f = wj8Var;
    }

    @Override // qhe
    public final void a(Object obj) {
        byte b = this.a;
        Object obj2 = this.f;
        Object obj3 = this.c;
        Object obj4 = this.b;
        Object obj5 = this.e;
        switch (b) {
            case 0:
                ((yk8) obj5).O0((il) obj4, (TL_stars.TL_starGiftUnique) obj3, this.d, (wj8) obj2, (TLRPC.TL_payments_paymentFormStarGift) obj);
                break;
            case 1:
                tu9 tu9Var = (tu9) obj5;
                il ilVar = (il) obj4;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj3;
                TLRPC.TL_payments_paymentFormStarGift tL_payments_paymentFormStarGift = (TLRPC.TL_payments_paymentFormStarGift) obj;
                ((df) obj2).dismiss();
                if (tL_payments_paymentFormStarGift != null) {
                    jdb jdbVar = new jdb(ilVar, tL_payments_paymentFormStarGift);
                    Context context = tu9Var.getContext();
                    krd krdVar = tu9Var.K0;
                    int i = tu9Var.a;
                    StringBuilder sb = new StringBuilder();
                    sb.append(tL_starGiftUnique.title);
                    sb.append(" #");
                    String l = qz6.l(tL_starGiftUnique.num, ',', sb);
                    long j = this.d;
                    new ldb(context, krdVar, tL_starGiftUnique, jdbVar, i, j, l, true, new b55(tu9Var, tL_starGiftUnique, j, (byte) 5)).b();
                    break;
                }
                break;
            default:
                long longValue = ((Long) obj3).longValue();
                ((geb) obj5).i1(this.d, (qoc) obj4, longValue, (f31) obj, (b85) obj2);
                break;
        }
    }

    public /* synthetic */ yj8(tu9 tu9Var, df dfVar, il ilVar, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j) {
        this.e = tu9Var;
        this.f = dfVar;
        this.b = ilVar;
        this.c = tL_starGiftUnique;
        this.d = j;
    }

    public /* synthetic */ yj8(geb gebVar, long j, qoc qocVar, Long l, b85 b85Var) {
        this.e = gebVar;
        this.d = j;
        this.b = qocVar;
        this.c = l;
        this.f = b85Var;
    }
}
