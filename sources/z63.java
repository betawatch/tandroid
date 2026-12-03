// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class z63 extends x6a {
    public final /* synthetic */ q99 f2;
    public final /* synthetic */ e g2;
    public final /* synthetic */ d73 h2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z63(d73 d73Var, e eVar, Context context, int i, boolean z, rtb rtbVar, q99 q99Var, e eVar2) {
        super(eVar, context, false, null, i, z, rtbVar, 16);
        this.h2 = d73Var;
        this.f2 = q99Var;
        this.g2 = eVar2;
    }

    @Override // x6a
    public final void l() {
        this.h2.a.invalidate();
    }

    @Override // x6a
    public final void o(View view, Long l, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, Integer num) {
        eu euVar = this.h2.c;
        q99 q99Var = this.f2;
        e eVar = this.g2;
        if (eVar != null && !q99Var.B0 && q99Var.getWindowType() != 13 && !xgc.h(eVar.getCurrentAccount()).p()) {
            try {
                euVar.performHapticFeedback(3);
            } catch (Exception unused) {
            }
            new b41(euVar, null).r(document, ol.T2(of6.M0(2131743502, null)), of6.M0(2131746749, null), new be2(this, (byte) 25)).j();
            return;
        }
        if (l == null && document == null) {
            return;
        }
        if (document != null) {
            dm.g(xgc.t0).e(document);
        }
        long longValue = l == null ? document.id : l.longValue();
        ea9 ea9Var = new ea9();
        ea9Var.g = longValue;
        ea9Var.h = longValue;
        q99Var.i(view, ea9Var, false);
        ol.u1(euVar);
    }

    @Override // x6a
    public final void p() {
        d73 d73Var = this.h2;
        if (d73Var.w) {
            return;
        }
        d73Var.w = true;
        if (!d73Var.d) {
            d73Var.b.updateViewLayout(d73Var.c, d73Var.b(true));
        }
        e eVar = this.g2;
        if (eVar instanceof bw1) {
            ((bw1) eVar).ea();
        }
        q99 q99Var = this.f2;
        if (q99Var.getDelegate() != null) {
            q99Var.getDelegate().m();
        }
    }

    @Override // x6a
    public final void q(g6a g6aVar, ea9 ea9Var) {
        this.f2.i(g6aVar, ea9Var, false);
        ol.u1(this.h2.c);
    }

    @Override // x6a
    public final boolean t() {
        q99 q99Var = this.f2;
        if (q99Var.getDelegate() != null) {
            return q99Var.getDelegate().m();
        }
        return false;
    }
}
