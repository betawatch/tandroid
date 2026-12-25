// default package

import android.graphics.Paint;
import android.text.SpannableStringBuilder;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class y44 implements l13 {
    public final /* synthetic */ m54 a;

    public y44(m54 m54Var) {
        this.a = m54Var;
    }

    @Override // l13
    public final qh7 B() {
        return null;
    }

    @Override // l13
    public final boolean D() {
        return false;
    }

    @Override // l13
    public final void E(TLRPC.Document document) {
        m54 m54Var = this.a;
        e eVar = m54Var.l1;
        if (eVar instanceof wx1) {
            ((wx1) eVar).Gb(document);
        }
        m54Var.C0();
        m54Var.dismiss();
    }

    @Override // l13
    public final boolean F() {
        return false;
    }

    @Override // l13
    public final boolean G(TLRPC.Document document) {
        return yuc.h(yuc.w0).p() && qh7.R2(document);
    }

    @Override // l13
    public final String I(boolean z) {
        return null;
    }

    @Override // l13
    public final void K(TLRPC.Document document) {
        SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(qh7.V(document));
        valueOf.setSpan(new co(document, (Paint.FontMetricsInt) null), 0, valueOf.length(), 33);
        if (cn.g(valueOf)) {
            m54 m54Var = this.a;
            new b61((FrameLayout) m54Var.b, m54Var.K0).i(uo6.M0(2131751107, null)).j();
        }
    }

    @Override // l13
    public final boolean M() {
        return false;
    }

    @Override // l13
    public final d76 N(ViewGroup viewGroup) {
        return null;
    }

    @Override // l13
    public final boolean Q() {
        return false;
    }

    @Override // l13
    public final boolean U(TLRPC.Document document) {
        return false;
    }

    @Override // l13
    public final Boolean X(TLRPC.Document document) {
        TLRPC.User f;
        if (!yuc.h(yuc.w0).p() || !qh7.R2(document) || (f = yuc.h(yuc.w0).f()) == null) {
            return null;
        }
        Long i = lvc.i(f);
        return Boolean.valueOf(document != null && (i == null || i.longValue() != document.id));
    }

    @Override // l13
    public final boolean Z() {
        return true;
    }

    @Override // l13
    public final long a() {
        return 0L;
    }

    @Override // l13
    public final boolean b() {
        return false;
    }

    @Override // l13
    public final boolean d() {
        e eVar = this.a.l1;
        if (eVar instanceof wx1) {
            return ((wx1) eVar).c8();
        }
        return false;
    }

    @Override // l13
    public final TLRPC.TL_messageMediaPoll e() {
        return null;
    }

    @Override // l13
    public final boolean f(TLRPC.Document document) {
        return false;
    }

    @Override // l13
    public final boolean h() {
        return false;
    }

    @Override // l13
    public final TLRPC.PollAnswer j() {
        return null;
    }

    @Override // l13
    public final boolean l() {
        return true;
    }

    @Override // l13
    public final boolean n() {
        return false;
    }

    @Override // l13
    public final boolean o(int i) {
        e eVar = this.a.l1;
        if (!(eVar instanceof wx1) || !((wx1) eVar).T4()) {
            return false;
        }
        if (yuc.h(yuc.w0).p()) {
            return true;
        }
        return ((wx1) eVar).j() != null && lvc.D(((wx1) eVar).j());
    }

    @Override // l13
    public final boolean s() {
        return false;
    }

    @Override // l13
    public final void w(TLRPC.Document document) {
        TLRPC.EmojiStatus emojiStatus;
        if (document == null) {
            emojiStatus = new TLRPC.TL_emojiStatusEmpty();
        } else {
            TLRPC.TL_emojiStatus tL_emojiStatus = new TLRPC.TL_emojiStatus();
            tL_emojiStatus.document_id = document.id;
            emojiStatus = tL_emojiStatus;
        }
        TLRPC.User f = yuc.h(yuc.w0).f();
        Object tL_emojiStatusEmpty = f == null ? new TLRPC.TL_emojiStatusEmpty() : f.emoji_status;
        m54 m54Var = this.a;
        cq7.w1(m54Var.a).B5(emojiStatus, null);
        h34 h34Var = new h34(this, tL_emojiStatusEmpty, (byte) 1);
        if (document != null) {
            new b61((FrameLayout) m54Var.b, m54Var.K0).r(document, uo6.M0(2131745101, null), uo6.M0(2131743334, null), h34Var).j();
            return;
        }
        m51 m51Var = new m51(m54Var.getContext(), m54Var.K0);
        m51Var.b.setText(uo6.M0(2131745851, null));
        m51Var.a.setImageResource(R.drawable.msg_settings_premium);
        s51 s51Var = new s51(m54Var.K0, m54Var.getContext(), true);
        s51Var.b = h34Var;
        m51Var.setButton(s51Var);
        u51.f((FrameLayout) m54Var.b, m51Var, 1500).j();
    }

    @Override // l13
    public final boolean y() {
        return true;
    }

    @Override // l13
    public final void R() {
    }

    @Override // l13
    public final void S() {
    }

    @Override // l13
    public final void u() {
    }

    @Override // l13
    public final void v() {
    }

    @Override // l13
    public final void A(String str) {
    }

    @Override // l13
    public final void H(TLRPC.Document document) {
    }

    @Override // l13
    public final void O(xoa xoaVar) {
    }

    @Override // l13
    public final void V(String str) {
    }

    @Override // l13
    public final void q(String str) {
    }

    @Override // l13
    public final void r(TLRPC.Document document) {
    }

    @Override // l13
    public final void t(TLRPC.Document document) {
    }

    @Override // l13
    public final void P(Object obj, Object obj2) {
    }

    @Override // l13
    public final void T(TLRPC.InputStickerSet inputStickerSet, boolean z) {
    }

    @Override // l13
    public final void x(TLRPC.StickerSet stickerSet, String str) {
    }

    @Override // l13
    public final void m(CharSequence charSequence, String str, uw1 uw1Var) {
    }

    @Override // l13
    public final void z(Object obj, Object obj2, boolean z, int i, int i2) {
    }

    @Override // l13
    public final void p(TLRPC.Document document, String str, Object obj, boolean z, int i, int i2) {
    }
}
