// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class v73 extends paa {
    public final /* synthetic */ md9 f2;
    public final /* synthetic */ e g2;
    public final /* synthetic */ z73 h2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v73(z73 z73Var, e eVar, Context context, int i, boolean z, cyb cybVar, md9 md9Var, e eVar2) {
        super(eVar, context, false, null, i, z, cybVar, 16);
        this.h2 = z73Var;
        this.f2 = md9Var;
        this.g2 = eVar2;
    }

    @Override // paa
    public final void l() {
        this.h2.a.invalidate();
    }

    @Override // paa
    public final void o(View view, Long l, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, Integer num) {
        p7a p7aVar = this.h2.c;
        md9 md9Var = this.f2;
        e eVar = this.g2;
        if (eVar != null && !md9Var.B0 && md9Var.getWindowType() != 13 && !ilc.h(eVar.getCurrentAccount()).p()) {
            try {
                p7aVar.performHapticFeedback(3);
            } catch (Exception unused) {
            }
            new m41(p7aVar, null).r(document, bm.V2(ki6.M0(2131743419, null)), ki6.M0(2131746677, null), new pe2(this, (byte) 25)).j();
            return;
        }
        if (l == null && document == null) {
            return;
        }
        if (document != null) {
            qm.g(ilc.t0).e(document);
        }
        long longValue = l == null ? document.id : l.longValue();
        ae9 ae9Var = new ae9();
        ae9Var.g = longValue;
        ae9Var.h = longValue;
        md9Var.i(view, ae9Var, false);
        bm.w1(p7aVar);
    }

    @Override // paa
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
        md9 md9Var = this.f2;
        if (md9Var.getDelegate() != null) {
            md9Var.getDelegate().o();
        }
    }

    @Override // paa
    public final void q(x9a x9aVar, ae9 ae9Var) {
        this.f2.i(x9aVar, ae9Var, false);
        bm.w1(this.h2.c);
    }

    @Override // paa
    public final boolean t() {
        md9 md9Var = this.f2;
        if (md9Var.getDelegate() != null) {
            return md9Var.getDelegate().o();
        }
        return false;
    }
}
