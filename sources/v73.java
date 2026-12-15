// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class v73 extends jaa {
    public final /* synthetic */ gd9 f2;
    public final /* synthetic */ e g2;
    public final /* synthetic */ z73 h2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v73(z73 z73Var, e eVar, Context context, int i, boolean z, rxb rxbVar, gd9 gd9Var, e eVar2) {
        super(eVar, context, false, null, i, z, rxbVar, 16);
        this.h2 = z73Var;
        this.f2 = gd9Var;
        this.g2 = eVar2;
    }

    @Override // jaa
    public final void l() {
        this.h2.a.invalidate();
    }

    @Override // jaa
    public final void o(View view, Long l, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, Integer num) {
        j7a j7aVar = this.h2.c;
        gd9 gd9Var = this.f2;
        e eVar = this.g2;
        if (eVar != null && !gd9Var.B0 && gd9Var.getWindowType() != 13 && !wkc.h(eVar.getCurrentAccount()).p()) {
            try {
                j7aVar.performHapticFeedback(3);
            } catch (Exception unused) {
            }
            new m41(j7aVar, null).r(document, bm.V2(fi6.M0(2131743419, null)), fi6.M0(2131746677, null), new pe2(this, (byte) 25)).j();
            return;
        }
        if (l == null && document == null) {
            return;
        }
        if (document != null) {
            qm.g(wkc.t0).e(document);
        }
        long longValue = l == null ? document.id : l.longValue();
        ud9 ud9Var = new ud9();
        ud9Var.g = longValue;
        ud9Var.h = longValue;
        gd9Var.i(view, ud9Var, false);
        bm.w1(j7aVar);
    }

    @Override // jaa
    public final void p() {
        z73 z73Var = this.h2;
        if (z73Var.w) {
            return;
        }
        z73Var.w = true;
        if (!z73Var.d) {
            z73Var.b.updateViewLayout(z73Var.c, z73Var.b(true));
        }
        e eVar = this.g2;
        if (eVar instanceof gw1) {
            ((gw1) eVar).ba();
        }
        gd9 gd9Var = this.f2;
        if (gd9Var.getDelegate() != null) {
            gd9Var.getDelegate().o();
        }
    }

    @Override // jaa
    public final void q(r9a r9aVar, ud9 ud9Var) {
        this.f2.i(r9aVar, ud9Var, false);
        bm.w1(this.h2.c);
    }

    @Override // jaa
    public final boolean t() {
        gd9 gd9Var = this.f2;
        if (gd9Var.getDelegate() != null) {
            return gd9Var.getDelegate().o();
        }
        return false;
    }
}
