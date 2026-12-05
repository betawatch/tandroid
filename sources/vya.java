// default package

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vya implements fkc {
    public final /* synthetic */ d2b a;
    public final /* synthetic */ zz4 b;
    public final /* synthetic */ xj c;
    public final /* synthetic */ TL_stars.TL_starGiftUnique d;
    public final /* synthetic */ long e;
    public final /* synthetic */ TLRPC.TL_textWithEntities f;
    public final /* synthetic */ boolean g;

    public /* synthetic */ vya(d2b d2bVar, zz4 zz4Var, xj xjVar, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, TLRPC.TL_textWithEntities tL_textWithEntities, boolean z) {
        this.a = d2bVar;
        this.b = zz4Var;
        this.c = xjVar;
        this.d = tL_starGiftUnique;
        this.e = j;
        this.f = tL_textWithEntities;
        this.g = z;
    }

    @Override // fkc
    public final void a(Object obj) {
        TLRPC.TL_payments_paymentFormStarGift tL_payments_paymentFormStarGift = (TLRPC.TL_payments_paymentFormStarGift) obj;
        final d2b d2bVar = this.a;
        d2bVar.b2.setLoading(false);
        final zz4 zz4Var = this.b;
        if (zz4Var != null) {
            zz4Var.A0(false);
        }
        if (tL_payments_paymentFormStarGift == null) {
            return;
        }
        g1b g1bVar = new g1b(this.c, tL_payments_paymentFormStarGift);
        Context context = d2bVar.getContext();
        hvb hvbVar = d2bVar.H0;
        int i = d2bVar.a;
        String n1 = d2bVar.n1();
        final TL_stars.TL_starGiftUnique tL_starGiftUnique = this.d;
        final long j = this.e;
        final TLRPC.TL_textWithEntities tL_textWithEntities = this.f;
        final boolean z = this.g;
        i1b i1bVar = new i1b(context, hvbVar, tL_starGiftUnique, g1bVar, i, j, n1, false, new yjc() { // from class: gza
            @Override // yjc
            public final void a(Object obj2, Object obj3) {
                g1b g1bVar2 = (g1b) obj2;
                k11 k11Var = (k11) obj3;
                k11Var.d();
                d2b d2bVar2 = d2b.this;
                o4b u = o4b.u(d2bVar2.a, g1bVar2.a);
                TLRPC.TL_payments_paymentFormStarGift tL_payments_paymentFormStarGift2 = g1bVar2.b;
                TL_stars.TL_starGiftUnique tL_starGiftUnique2 = tL_starGiftUnique;
                long j2 = j;
                u.f(tL_payments_paymentFormStarGift2, tL_starGiftUnique2, j2, tL_textWithEntities, z, new p98(d2bVar2, k11Var, tL_starGiftUnique2, j2, zz4Var, (byte) 1));
            }
        });
        i1bVar.p = tL_textWithEntities;
        i1bVar.q = z;
        if (pz7.g(d2bVar.a, tL_starGiftUnique, j)) {
            i1bVar.k = new tt0(d2bVar, tL_starGiftUnique, j, tL_textWithEntities, z, zz4Var, (byte) 7);
        }
        i1bVar.b();
    }
}
