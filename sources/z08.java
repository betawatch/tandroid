// default package

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class z08 implements zkc {
    public final /* synthetic */ g0b a;
    public final /* synthetic */ long b;
    public final /* synthetic */ long c;
    public final /* synthetic */ Context d;
    public final /* synthetic */ int e;
    public final /* synthetic */ iwb f;
    public final /* synthetic */ TL_stars.TL_starGiftUnique g;
    public final /* synthetic */ long h;
    public final /* synthetic */ TLRPC.TL_textWithEntities i;
    public final /* synthetic */ boolean j;
    public final /* synthetic */ m41 k;
    public final /* synthetic */ h0b l;
    public final /* synthetic */ i0b m;

    public /* synthetic */ z08(g0b g0bVar, long j, long j2, Context context, int i, iwb iwbVar, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j3, TLRPC.TL_textWithEntities tL_textWithEntities, boolean z, m41 m41Var, h0b h0bVar, i0b i0bVar) {
        this.a = g0bVar;
        this.b = j;
        this.c = j2;
        this.d = context;
        this.e = i;
        this.f = iwbVar;
        this.g = tL_starGiftUnique;
        this.h = j3;
        this.i = tL_textWithEntities;
        this.j = z;
        this.k = m41Var;
        this.l = h0bVar;
        this.m = i0bVar;
    }

    @Override // zkc
    public final void a(Object obj, Object obj2) {
        Long l = (Long) obj;
        Boolean bool = Boolean.FALSE;
        g0b g0bVar = this.a;
        g0bVar.a(bool);
        long longValue = l.longValue();
        long j = this.c;
        Context context = this.d;
        int i = this.e;
        iwb iwbVar = this.f;
        if (longValue <= 0 || l.longValue() + this.b < 100000000 + j) {
            f08.T0(context, i, iwbVar, j, 2131749559);
            return;
        }
        long longValue2 = l.longValue();
        o66 o66Var = new o66(context, i, this.g, this.h, this.i, this.j, iwbVar, g0bVar, this.k, this.l, this.m);
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, iwbVar, context);
        String M0 = kh6.M0(2131749261, null);
        de deVar = alertDialog$Builder.a;
        deVar.S = M0;
        deVar.U = bm.V2(kh6.a0(null, null, 2131749262, kh6.a0(null, null, 2131749564, c.s(longValue2, false))));
        alertDialog$Builder.g(kh6.M0(2131752563, null), null);
        alertDialog$Builder.j(kh6.M0(2131746411, null), new cv0(longValue2, g0bVar, i, j, o66Var));
        alertDialog$Builder.o();
    }
}
