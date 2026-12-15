// default package

import android.graphics.Paint;
import android.text.SpannableStringBuilder;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class x04 implements gz2 {
    public final /* synthetic */ m14 a;

    public x04(m14 m14Var) {
        this.a = m14Var;
    }

    @Override // gz2
    public final boolean A() {
        return false;
    }

    @Override // gz2
    public final boolean B(TLRPC.Document document) {
        return ilc.h(ilc.t0).p() && db7.J2(document);
    }

    @Override // gz2
    public final String D(boolean z) {
        return null;
    }

    @Override // gz2
    public final void E(TLRPC.Document document) {
        SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(db7.U(document));
        valueOf.setSpan(new bn(document, (Paint.FontMetricsInt) null), 0, valueOf.length(), 33);
        if (bm.g(valueOf)) {
            m14 m14Var = this.a;
            new m41((FrameLayout) m14Var.b, m14Var.H0).i(ki6.M0(2131751143, null)).j();
        }
    }

    @Override // gz2
    public final boolean F() {
        return false;
    }

    @Override // gz2
    public final v06 G(ViewGroup viewGroup) {
        return null;
    }

    @Override // gz2
    public final boolean L() {
        return false;
    }

    @Override // gz2
    public final boolean Q(TLRPC.Document document) {
        return false;
    }

    @Override // gz2
    public final Boolean S(TLRPC.Document document) {
        TLRPC.User f;
        if (!ilc.h(ilc.t0).p() || !db7.J2(document) || (f = ilc.h(ilc.t0).f()) == null) {
            return null;
        }
        Long i = wlc.i(f);
        return Boolean.valueOf(document != null && (i == null || i.longValue() != document.id));
    }

    @Override // gz2
    public final boolean T() {
        return true;
    }

    @Override // gz2
    public final long a() {
        return 0L;
    }

    @Override // gz2
    public final boolean b() {
        return false;
    }

    @Override // gz2
    public final boolean c() {
        e eVar = this.a.i1;
        if (eVar instanceof gw1) {
            return ((gw1) eVar).T7();
        }
        return false;
    }

    @Override // gz2
    public final TLRPC.TL_messageMediaPoll d() {
        return null;
    }

    @Override // gz2
    public final boolean e(TLRPC.Document document) {
        return false;
    }

    @Override // gz2
    public final boolean f() {
        return false;
    }

    @Override // gz2
    public final TLRPC.PollAnswer g() {
        return null;
    }

    @Override // gz2
    public final boolean h() {
        return true;
    }

    @Override // gz2
    public final boolean j() {
        return false;
    }

    @Override // gz2
    public final boolean k(int i) {
        e eVar = this.a.i1;
        if (!(eVar instanceof gw1) || !((gw1) eVar).M4()) {
            return false;
        }
        if (ilc.h(ilc.t0).p()) {
            return true;
        }
        return ((gw1) eVar).h() != null && wlc.D(((gw1) eVar).h());
    }

    @Override // gz2
    public final boolean o() {
        return false;
    }

    @Override // gz2
    public final void s(TLRPC.Document document) {
        TLRPC.EmojiStatus emojiStatus;
        if (document == null) {
            emojiStatus = new TLRPC.TL_emojiStatusEmpty();
        } else {
            TLRPC.TL_emojiStatus tL_emojiStatus = new TLRPC.TL_emojiStatus();
            tL_emojiStatus.document_id = document.id;
            emojiStatus = tL_emojiStatus;
        }
        TLRPC.User f = ilc.h(ilc.t0).f();
        Object tL_emojiStatusEmpty = f == null ? new TLRPC.TL_emojiStatusEmpty() : f.emoji_status;
        m14 m14Var = this.a;
        oj7.s1(m14Var.a).w5(emojiStatus, null);
        vj3 vj3Var = new vj3(this, tL_emojiStatusEmpty, (byte) 28);
        if (document != null) {
            new m41((FrameLayout) m14Var.b, m14Var.H0).r(document, ki6.M0(2131745179, null), ki6.M0(2131743443, null), vj3Var).j();
            return;
        }
        w31 w31Var = new w31(m14Var.getContext(), m14Var.H0);
        w31Var.b.setText(ki6.M0(2131745929, null));
        w31Var.a.setImageResource(R.drawable.msg_settings_premium);
        c41 c41Var = new c41(m14Var.H0, m14Var.getContext(), true);
        c41Var.b = vj3Var;
        w31Var.setButton(c41Var);
        e41.f((FrameLayout) m14Var.b, w31Var, 1500).j();
    }

    @Override // gz2
    public final boolean u() {
        return true;
    }

    @Override // gz2
    public final db7 x() {
        return null;
    }

    @Override // gz2
    public final boolean y() {
        return false;
    }

    @Override // gz2
    public final void z(TLRPC.Document document) {
        m14 m14Var = this.a;
        e eVar = m14Var.i1;
        if (eVar instanceof gw1) {
            ((gw1) eVar).vb(document);
        }
        m14Var.B0();
        m14Var.dismiss();
    }

    @Override // gz2
    public final void C(TLRPC.Document document) {
    }

    @Override // gz2
    public final void J(mga mgaVar) {
    }

    @Override // gz2
    public final void M() {
    }

    @Override // gz2
    public final void O() {
    }

    @Override // gz2
    public final void R(String str) {
    }

    @Override // gz2
    public final void m(String str) {
    }

    @Override // gz2
    public final void n(TLRPC.Document document) {
    }

    @Override // gz2
    public final void p(TLRPC.Document document) {
    }

    @Override // gz2
    public final void q() {
    }

    @Override // gz2
    public final void r() {
    }

    @Override // gz2
    public final void w(String str) {
    }

    @Override // gz2
    public final void K(Object obj, Object obj2) {
    }

    @Override // gz2
    public final void P(TLRPC.InputStickerSet inputStickerSet, boolean z) {
    }

    @Override // gz2
    public final void t(TLRPC.StickerSet stickerSet, String str) {
    }

    @Override // gz2
    public final void i(CharSequence charSequence, String str, ux1 ux1Var) {
    }

    @Override // gz2
    public final void v(Object obj, Object obj2, boolean z, int i, int i2) {
    }

    @Override // gz2
    public final void l(TLRPC.Document document, String str, Object obj, boolean z, int i, int i2) {
    }
}
