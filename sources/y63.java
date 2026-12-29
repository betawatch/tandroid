// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class y63 extends qba {
    public final /* synthetic */ ne9 i2;
    public final /* synthetic */ e j2;
    public final /* synthetic */ c73 k2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y63(c73 c73Var, e eVar, Context context, int i, boolean z, ule uleVar, ne9 ne9Var, e eVar2) {
        super(eVar, context, false, null, i, z, uleVar, 16);
        this.k2 = c73Var;
        this.i2 = ne9Var;
        this.j2 = eVar2;
    }

    @Override // qba
    public final void k() {
        this.k2.a.invalidate();
    }

    @Override // qba
    public final void n(View view, Long l, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, Integer num) {
        p8a p8aVar = this.k2.c;
        ne9 ne9Var = this.i2;
        e eVar = this.j2;
        if (eVar != null && !ne9Var.E0 && ne9Var.getWindowType() != 13 && !t9f.h(eVar.getCurrentAccount()).p()) {
            try {
                p8aVar.performHapticFeedback(3);
            } catch (Exception unused) {
            }
            new v41(p8aVar, null).r(document, nm.X2(fj6.M0(2131743276, null)), fj6.M0(2131746566, null), new wa2(this, (byte) 27)).j();
            return;
        }
        if (l == null && document == null) {
            return;
        }
        if (document != null) {
            cn.g(t9f.w0).e(document);
        }
        long longValue = l == null ? document.id : l.longValue();
        af9 af9Var = new af9();
        af9Var.g = longValue;
        af9Var.h = longValue;
        ne9Var.i(view, af9Var, false);
        nm.x1(p8aVar);
    }

    @Override // qba
    public final void o() {
        c73 c73Var = this.k2;
        if (c73Var.w) {
            return;
        }
        c73Var.w = true;
        if (!c73Var.d) {
            c73Var.b.updateViewLayout(c73Var.c, c73Var.b(true));
        }
        e eVar = this.j2;
        if (eVar instanceof yv1) {
            ((yv1) eVar).pa();
        }
        ne9 ne9Var = this.i2;
        if (ne9Var.getDelegate() != null) {
            ne9Var.getDelegate().L();
        }
    }

    @Override // qba
    public final void p(aba abaVar, af9 af9Var) {
        this.i2.i(abaVar, af9Var, false);
        nm.x1(this.k2.c);
    }

    @Override // qba
    public final boolean s() {
        ne9 ne9Var = this.i2;
        if (ne9Var.getDelegate() != null) {
            return ne9Var.getDelegate().L();
        }
        return false;
    }
}
