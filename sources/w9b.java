// default package

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final /* synthetic */ class w9b implements ege {
    public final /* synthetic */ hdb a;
    public final /* synthetic */ f75 b;
    public final /* synthetic */ il c;
    public final /* synthetic */ TL_stars.TL_starGiftUnique d;
    public final /* synthetic */ long e;
    public final /* synthetic */ TLRPC.TL_textWithEntities f;
    public final /* synthetic */ boolean g;

    public /* synthetic */ w9b(hdb hdbVar, f75 f75Var, il ilVar, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, TLRPC.TL_textWithEntities tL_textWithEntities, boolean z) {
        this.a = hdbVar;
        this.b = f75Var;
        this.c = ilVar;
        this.d = tL_starGiftUnique;
        this.e = j;
        this.f = tL_textWithEntities;
        this.g = z;
    }

    @Override // ege
    public final void a(Object obj) {
        TLRPC.TL_payments_paymentFormStarGift tL_payments_paymentFormStarGift = (TLRPC.TL_payments_paymentFormStarGift) obj;
        final hdb hdbVar = this.a;
        hdbVar.e2.setLoading(false);
        final f75 f75Var = this.b;
        if (f75Var != null) {
            f75Var.A0(false);
        }
        if (tL_payments_paymentFormStarGift == null) {
            return;
        }
        kcb kcbVar = new kcb(this.c, tL_payments_paymentFormStarGift);
        Context context = hdbVar.getContext();
        bqd bqdVar = hdbVar.K0;
        int i = hdbVar.a;
        String r1 = hdbVar.r1();
        final TL_stars.TL_starGiftUnique tL_starGiftUnique = this.d;
        final long j = this.e;
        final TLRPC.TL_textWithEntities tL_textWithEntities = this.f;
        final boolean z = this.g;
        mcb mcbVar = new mcb(context, bqdVar, tL_starGiftUnique, kcbVar, i, j, r1, false, new xfe() { // from class: kab
            @Override // xfe
            public final void a(Object obj2, Object obj3) {
                kcb kcbVar2 = (kcb) obj2;
                e31 e31Var = (e31) obj3;
                e31Var.d();
                hdb hdbVar2 = hdb.this;
                tfb u = tfb.u(hdbVar2.a, kcbVar2.a);
                TLRPC.TL_payments_paymentFormStarGift tL_payments_paymentFormStarGift2 = kcbVar2.b;
                TL_stars.TL_starGiftUnique tL_starGiftUnique2 = tL_starGiftUnique;
                long j2 = j;
                u.f(tL_payments_paymentFormStarGift2, tL_starGiftUnique2, j2, tL_textWithEntities, z, new xi8(hdbVar2, e31Var, tL_starGiftUnique2, j2, f75Var, (byte) 1));
            }
        });
        mcbVar.p = tL_textWithEntities;
        mcbVar.q = z;
        if (w88.g(hdbVar.a, tL_starGiftUnique, j)) {
            mcbVar.k = new mv0(hdbVar, tL_starGiftUnique, j, tL_textWithEntities, z, f75Var, (byte) 7);
        }
        mcbVar.b();
    }
}
