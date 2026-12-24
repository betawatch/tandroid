// default package

import android.graphics.Paint;
import android.text.SpannableStringBuilder;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class x04 implements dz2 {
    public final /* synthetic */ l14 a;

    public x04(l14 l14Var) {
        this.a = l14Var;
    }

    @Override // dz2
    public final void A(TLRPC.Document document) {
        l14 l14Var = this.a;
        e eVar = l14Var.i1;
        if (eVar instanceof zv1) {
            ((zv1) eVar).xb(document);
        }
        l14Var.C0();
        l14Var.dismiss();
    }

    @Override // dz2
    public final boolean B() {
        return false;
    }

    @Override // dz2
    public final boolean C(TLRPC.Document document) {
        return znc.h(znc.t0).p() && fc7.N2(document);
    }

    @Override // dz2
    public final String E(boolean z) {
        return null;
    }

    @Override // dz2
    public final void G(TLRPC.Document document) {
        SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(fc7.V(document));
        valueOf.setSpan(new bn(document, (Paint.FontMetricsInt) null), 0, valueOf.length(), 33);
        if (bm.g(valueOf)) {
            l14 l14Var = this.a;
            new j41((FrameLayout) l14Var.b, l14Var.H0).i(wi6.M0(2131751140, null)).j();
        }
    }

    @Override // dz2
    public final boolean H() {
        return false;
    }

    @Override // dz2
    public final g16 I(ViewGroup viewGroup) {
        return null;
    }

    @Override // dz2
    public final boolean M() {
        return false;
    }

    @Override // dz2
    public final boolean R(TLRPC.Document document) {
        return false;
    }

    @Override // dz2
    public final Boolean T(TLRPC.Document document) {
        TLRPC.User f;
        if (!znc.h(znc.t0).p() || !fc7.N2(document) || (f = znc.h(znc.t0).f()) == null) {
            return null;
        }
        Long i = moc.i(f);
        return Boolean.valueOf(document != null && (i == null || i.longValue() != document.id));
    }

    @Override // dz2
    public final boolean U() {
        return true;
    }

    @Override // dz2
    public final long a() {
        return 0L;
    }

    @Override // dz2
    public final boolean b() {
        return false;
    }

    @Override // dz2
    public final boolean c() {
        e eVar = this.a.i1;
        if (eVar instanceof zv1) {
            return ((zv1) eVar).U7();
        }
        return false;
    }

    @Override // dz2
    public final TLRPC.TL_messageMediaPoll d() {
        return null;
    }

    @Override // dz2
    public final boolean e(TLRPC.Document document) {
        return false;
    }

    @Override // dz2
    public final boolean f() {
        return false;
    }

    @Override // dz2
    public final TLRPC.PollAnswer g() {
        return null;
    }

    @Override // dz2
    public final boolean h() {
        return true;
    }

    @Override // dz2
    public final boolean j() {
        return false;
    }

    @Override // dz2
    public final boolean k(int i) {
        e eVar = this.a.i1;
        if (!(eVar instanceof zv1) || !((zv1) eVar).M4()) {
            return false;
        }
        if (znc.h(znc.t0).p()) {
            return true;
        }
        return ((zv1) eVar).i() != null && moc.D(((zv1) eVar).i());
    }

    @Override // dz2
    public final boolean o() {
        return false;
    }

    @Override // dz2
    public final void s(TLRPC.Document document) {
        TLRPC.EmojiStatus emojiStatus;
        if (document == null) {
            emojiStatus = new TLRPC.TL_emojiStatusEmpty();
        } else {
            TLRPC.TL_emojiStatus tL_emojiStatus = new TLRPC.TL_emojiStatus();
            tL_emojiStatus.document_id = document.id;
            emojiStatus = tL_emojiStatus;
        }
        TLRPC.User f = znc.h(znc.t0).f();
        Object tL_emojiStatusEmpty = f == null ? new TLRPC.TL_emojiStatusEmpty() : f.emoji_status;
        l14 l14Var = this.a;
        pk7.u1(l14Var.a).y5(emojiStatus, null);
        uj3 uj3Var = new uj3(this, tL_emojiStatusEmpty, (byte) 28);
        if (document != null) {
            new j41((FrameLayout) l14Var.b, l14Var.H0).r(document, wi6.M0(2131745129, null), wi6.M0(2131743362, null), uj3Var).j();
            return;
        }
        t31 t31Var = new t31(l14Var.getContext(), l14Var.H0);
        t31Var.b.setText(wi6.M0(2131745879, null));
        t31Var.a.setImageResource(R.drawable.msg_settings_premium);
        z31 z31Var = new z31(l14Var.H0, l14Var.getContext(), true);
        z31Var.b = uj3Var;
        t31Var.setButton(z31Var);
        b41.f((FrameLayout) l14Var.b, t31Var, 1500).j();
    }

    @Override // dz2
    public final boolean u() {
        return true;
    }

    @Override // dz2
    public final fc7 y() {
        return null;
    }

    @Override // dz2
    public final boolean z() {
        return false;
    }

    @Override // dz2
    public final void N() {
    }

    @Override // dz2
    public final void P() {
    }

    @Override // dz2
    public final void q() {
    }

    @Override // dz2
    public final void r() {
    }

    @Override // dz2
    public final void D(TLRPC.Document document) {
    }

    @Override // dz2
    public final void K(iia iiaVar) {
    }

    @Override // dz2
    public final void S(String str) {
    }

    @Override // dz2
    public final void m(String str) {
    }

    @Override // dz2
    public final void n(TLRPC.Document document) {
    }

    @Override // dz2
    public final void p(TLRPC.Document document) {
    }

    @Override // dz2
    public final void w(String str) {
    }

    @Override // dz2
    public final void L(Object obj, Object obj2) {
    }

    @Override // dz2
    public final void Q(TLRPC.InputStickerSet inputStickerSet, boolean z) {
    }

    @Override // dz2
    public final void t(TLRPC.StickerSet stickerSet, String str) {
    }

    @Override // dz2
    public final void i(CharSequence charSequence, String str, nx1 nx1Var) {
    }

    @Override // dz2
    public final void v(Object obj, Object obj2, boolean z, int i, int i2) {
    }

    @Override // dz2
    public final void l(TLRPC.Document document, String str, Object obj, boolean z, int i, int i2) {
    }
}
