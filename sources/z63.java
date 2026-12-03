// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class z63 extends y6a {
    public final /* synthetic */ r99 f2;
    public final /* synthetic */ e g2;
    public final /* synthetic */ d73 h2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z63(d73 d73Var, e eVar, Context context, int i, boolean z, stb stbVar, r99 r99Var, e eVar2) {
        super(eVar, context, false, null, i, z, stbVar, 16);
        this.h2 = d73Var;
        this.f2 = r99Var;
        this.g2 = eVar2;
    }

    @Override // y6a
    public final void l() {
        this.h2.a.invalidate();
    }

    @Override // y6a
    public final void o(View view, Long l, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, Integer num) {
        eu euVar = this.h2.c;
        r99 r99Var = this.f2;
        e eVar = this.g2;
        if (eVar != null && !r99Var.B0 && r99Var.getWindowType() != 13 && !ygc.h(eVar.getCurrentAccount()).p()) {
            try {
                euVar.performHapticFeedback(3);
            } catch (Exception unused) {
            }
            new b41(euVar, null).r(document, ol.T2(pf6.M0(2131743502, null)), pf6.M0(2131746749, null), new be2(this, (byte) 25)).j();
            return;
        }
        if (l == null && document == null) {
            return;
        }
        if (document != null) {
            dm.g(ygc.t0).e(document);
        }
        long longValue = l == null ? document.id : l.longValue();
        fa9 fa9Var = new fa9();
        fa9Var.g = longValue;
        fa9Var.h = longValue;
        r99Var.i(view, fa9Var, false);
        ol.u1(euVar);
    }

    @Override // y6a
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
        r99 r99Var = this.f2;
        if (r99Var.getDelegate() != null) {
            r99Var.getDelegate().m();
        }
    }

    @Override // y6a
    public final void q(h6a h6aVar, fa9 fa9Var) {
        this.f2.i(h6aVar, fa9Var, false);
        ol.u1(this.h2.c);
    }

    @Override // y6a
    public final boolean t() {
        r99 r99Var = this.f2;
        if (r99Var.getDelegate() != null) {
            return r99Var.getDelegate().m();
        }
        return false;
    }
}
