// default package

import android.graphics.Paint;
import android.text.SpannableStringBuilder;
import android.view.ViewGroup;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class xhb implements xw2 {
    public final /* synthetic */ bib a;

    public xhb(bib bibVar) {
        this.a = bibVar;
    }

    @Override // xw2
    public final void C0(TLRPC.Document document) {
        bib bibVar = this.a;
        zhb zhbVar = bibVar.c;
        if (zhbVar != null) {
            e parentFragment = zhbVar.getParentFragment();
            if (parentFragment instanceof wu1) {
                ((wu1) parentFragment).Jb(document);
                bibVar.c.setFieldText("");
            }
        }
    }

    @Override // xw2
    public final boolean D0() {
        return false;
    }

    @Override // xw2
    public final boolean H0(TLRPC.Document document) {
        if (this.a.H) {
            return false;
        }
        return zhf.h(zhf.w0).p();
    }

    @Override // xw2
    public final boolean I() {
        return false;
    }

    @Override // xw2
    public final String V0(boolean z) {
        return null;
    }

    @Override // xw2
    public final boolean V1(TLRPC.Document document) {
        return false;
    }

    @Override // xw2
    public final long a() {
        return 0L;
    }

    @Override // xw2
    public final boolean b() {
        return false;
    }

    @Override // xw2
    public final void b1(TLRPC.Document document) {
        zhb zhbVar;
        SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(z77.V(document));
        valueOf.setSpan(new pn(document, (Paint.FontMetricsInt) null), 0, valueOf.length(), 33);
        if (!pm.g(valueOf) || (zhbVar = this.a.c) == null) {
            return;
        }
        j41.b0(zhbVar.getParentFragment()).i(rf6.M0(2131751107, null)).j();
    }

    @Override // xw2
    public final Boolean b2(TLRPC.Document document) {
        s8d f;
        if (this.a.I || !zhf.h(zhf.w0).p() || (f = zhf.h(zhf.w0).f()) == null) {
            return null;
        }
        Long i = iif.i(f);
        return Boolean.valueOf(document != null && (i == null || i.longValue() != document.id));
    }

    @Override // xw2
    public final boolean c1() {
        return false;
    }

    @Override // xw2
    public final boolean e() {
        zhb zhbVar = this.a.c;
        if (zhbVar == null) {
            return false;
        }
        e parentFragment = zhbVar.getParentFragment();
        if (parentFragment instanceof wu1) {
            return ((wu1) parentFragment).f8();
        }
        return false;
    }

    @Override // xw2
    public final boolean e2() {
        return true;
    }

    @Override // xw2
    public final hgc f() {
        return null;
    }

    @Override // xw2
    public final wx5 f1(ViewGroup viewGroup) {
        return null;
    }

    @Override // xw2
    public final void g0(TLRPC.Document document) {
        rwb rwbVar;
        bib bibVar = this.a;
        wue wueVar = bibVar.b;
        if (document == null) {
            rwbVar = new uwb();
        } else {
            swb swbVar = new swb();
            swbVar.document_id = document.id;
            rwbVar = swbVar;
        }
        s8d f = zhf.h(zhf.w0).f();
        Object uwbVar = f == null ? new uwb() : f.emoji_status;
        gg7.w1(bibVar.a).A5(rwbVar, null);
        q8b q8bVar = new q8b(this, uwbVar, (byte) 25);
        zhb zhbVar = bibVar.c;
        e parentFragment = zhbVar == null ? null : zhbVar.getParentFragment();
        if (parentFragment != null) {
            if (document != null) {
                j41.b0(parentFragment).r(document, rf6.M0(2131745068, null), rf6.M0(2131743298, null), q8bVar).j();
                return;
            }
            u31 u31Var = new u31(bibVar.getContext(), wueVar);
            u31Var.b.setText(rf6.M0(2131745818, null));
            u31Var.a.setImageResource(R.drawable.msg_settings_premium);
            a41 a41Var = new a41(wueVar, bibVar.getContext(), true);
            a41Var.b = q8bVar;
            u31Var.setButton(a41Var);
            c41.g(parentFragment, u31Var, 1500).j();
        }
    }

    @Override // xw2
    public final boolean h0() {
        return true;
    }

    @Override // xw2
    public final boolean j(TLRPC.Document document) {
        return false;
    }

    @Override // xw2
    public final boolean l() {
        return false;
    }

    @Override // xw2
    public final toc n() {
        return null;
    }

    @Override // xw2
    public final boolean p() {
        return true;
    }

    @Override // xw2
    public final boolean p1() {
        return false;
    }

    @Override // xw2
    public final boolean r() {
        return false;
    }

    @Override // xw2
    public final boolean v(int i) {
        zhb zhbVar = this.a.c;
        if (zhbVar == null) {
            return false;
        }
        e parentFragment = zhbVar.getParentFragment();
        if (!(parentFragment instanceof wu1)) {
            return false;
        }
        wu1 wu1Var = (wu1) parentFragment;
        if (!wu1Var.U4()) {
            return false;
        }
        if (zhf.h(zhf.w0).p()) {
            return true;
        }
        return wu1Var.h() != null && iif.D(wu1Var.h());
    }

    @Override // xw2
    public final z77 y0() {
        return null;
    }

    @Override // xw2
    public final boolean z0() {
        return false;
    }

    @Override // xw2
    public final void C1() {
    }

    @Override // xw2
    public final void O1() {
    }

    @Override // xw2
    public final void Q() {
    }

    @Override // xw2
    public final void T() {
    }

    @Override // xw2
    public final void E(String str) {
    }

    @Override // xw2
    public final void F(TLRPC.Document document) {
    }

    @Override // xw2
    public final void L(TLRPC.Document document) {
    }

    @Override // xw2
    public final void T0(TLRPC.Document document) {
    }

    @Override // xw2
    public final void W1(String str) {
    }

    @Override // xw2
    public final void k1(bba bbaVar) {
    }

    @Override // xw2
    public final void t0(String str) {
    }

    @Override // xw2
    public final void J0(rzc rzcVar, String str) {
    }

    @Override // xw2
    public final void o1(Object obj, Object obj2) {
    }

    @Override // xw2
    public final void z(q6c q6cVar, boolean z) {
    }

    @Override // xw2
    public final void B1(CharSequence charSequence, String str, mw1 mw1Var) {
    }

    @Override // xw2
    public final void o0(Object obj, Object obj2, boolean z, int i, int i2) {
    }

    @Override // xw2
    public final void y(TLRPC.Document document, String str, Object obj, boolean z, int i, int i2) {
    }
}
