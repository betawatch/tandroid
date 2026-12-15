// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class v73 extends maa {
    public final /* synthetic */ jd9 f2;
    public final /* synthetic */ e g2;
    public final /* synthetic */ z73 h2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v73(z73 z73Var, e eVar, Context context, int i, boolean z, yxb yxbVar, jd9 jd9Var, e eVar2) {
        super(eVar, context, false, null, i, z, yxbVar, 16);
        this.h2 = z73Var;
        this.f2 = jd9Var;
        this.g2 = eVar2;
    }

    @Override // maa
    public final void l() {
        this.h2.a.invalidate();
    }

    @Override // maa
    public final void o(View view, Long l, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, Integer num) {
        m7a m7aVar = this.h2.c;
        jd9 jd9Var = this.f2;
        e eVar = this.g2;
        if (eVar != null && !jd9Var.B0 && jd9Var.getWindowType() != 13 && !dlc.h(eVar.getCurrentAccount()).p()) {
            try {
                m7aVar.performHapticFeedback(3);
            } catch (Exception unused) {
            }
            new m41(m7aVar, null).r(document, bm.V2(hi6.M0(2131743419, null)), hi6.M0(2131746677, null), new pe2(this, (byte) 25)).j();
            return;
        }
        if (l == null && document == null) {
            return;
        }
        if (document != null) {
            qm.g(dlc.t0).e(document);
        }
        long longValue = l == null ? document.id : l.longValue();
        xd9 xd9Var = new xd9();
        xd9Var.g = longValue;
        xd9Var.h = longValue;
        jd9Var.i(view, xd9Var, false);
        bm.w1(m7aVar);
    }

    @Override // maa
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
        jd9 jd9Var = this.f2;
        if (jd9Var.getDelegate() != null) {
            jd9Var.getDelegate().o();
        }
    }

    @Override // maa
    public final void q(u9a u9aVar, xd9 xd9Var) {
        this.f2.i(u9aVar, xd9Var, false);
        bm.w1(this.h2.c);
    }

    @Override // maa
    public final boolean t() {
        jd9 jd9Var = this.f2;
        if (jd9Var.getDelegate() != null) {
            return jd9Var.getDelegate().o();
        }
        return false;
    }
}
