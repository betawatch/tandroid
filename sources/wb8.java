// default package

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wb8 implements xmc {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ long d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ wb8(xc8 xc8Var, jk jkVar, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, ub8 ub8Var) {
        this.e = xc8Var;
        this.b = jkVar;
        this.c = tL_starGiftUnique;
        this.d = j;
        this.f = ub8Var;
    }

    @Override // xmc
    public final void a(Object obj) {
        byte b = this.a;
        Object obj2 = this.f;
        Object obj3 = this.c;
        Object obj4 = this.b;
        Object obj5 = this.e;
        switch (b) {
            case 0:
                ((xc8) obj5).H0((jk) obj4, (TL_stars.TL_starGiftUnique) obj3, this.d, (ub8) obj2, (TLRPC.TL_payments_paymentFormStarGift) obj);
                break;
            case 1:
                gm9 gm9Var = (gm9) obj5;
                jk jkVar = (jk) obj4;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj3;
                TLRPC.TL_payments_paymentFormStarGift tL_payments_paymentFormStarGift = (TLRPC.TL_payments_paymentFormStarGift) obj;
                ((de) obj2).dismiss();
                if (tL_payments_paymentFormStarGift != null) {
                    u3b u3bVar = new u3b(jkVar, tL_payments_paymentFormStarGift);
                    Context context = gm9Var.getContext();
                    yxb yxbVar = gm9Var.H0;
                    int i = gm9Var.a;
                    StringBuilder sb = new StringBuilder();
                    sb.append(tL_starGiftUnique.title);
                    sb.append(" #");
                    String m = d37.m(tL_starGiftUnique.num, ',', sb);
                    long j = this.d;
                    new w3b(context, yxbVar, tL_starGiftUnique, u3bVar, i, j, m, true, new yz4(gm9Var, tL_starGiftUnique, j, (byte) 5)).b();
                    break;
                }
                break;
            default:
                long longValue = ((Long) obj3).longValue();
                ((s4b) obj5).f1(this.d, (TL_stars.starGiftDepositPayload) obj4, longValue, (u11) obj, (t25) obj2);
                break;
        }
    }

    public /* synthetic */ wb8(gm9 gm9Var, de deVar, jk jkVar, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j) {
        this.e = gm9Var;
        this.f = deVar;
        this.b = jkVar;
        this.c = tL_starGiftUnique;
        this.d = j;
    }

    public /* synthetic */ wb8(s4b s4bVar, long j, TL_stars.starGiftDepositPayload stargiftdepositpayload, Long l, t25 t25Var) {
        this.e = s4bVar;
        this.d = j;
        this.b = stargiftdepositpayload;
        this.c = l;
        this.f = t25Var;
    }
}
