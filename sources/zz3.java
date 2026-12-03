// default package

import android.graphics.Paint;
import android.text.SpannableStringBuilder;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class zz3 implements my2 {
    public final /* synthetic */ o04 a;

    public zz3(o04 o04Var) {
        this.a = o04Var;
    }

    @Override // my2
    public final boolean A() {
        return false;
    }

    @Override // my2
    public final boolean B(TLRPC.Document document) {
        return xgc.h(xgc.t0).p() && s87.H2(document);
    }

    @Override // my2
    public final String D(boolean z) {
        return null;
    }

    @Override // my2
    public final void G(TLRPC.Document document) {
        SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(s87.U(document));
        valueOf.setSpan(new om(document, (Paint.FontMetricsInt) null), 0, valueOf.length(), 33);
        if (ol.g(valueOf)) {
            o04 o04Var = this.a;
            new b41((FrameLayout) o04Var.b, o04Var.H0).i(of6.M0(2131751141, null)).j();
        }
    }

    @Override // my2
    public final boolean H() {
        return false;
    }

    @Override // my2
    public final by5 J(ViewGroup viewGroup) {
        return null;
    }

    @Override // my2
    public final boolean M() {
        return false;
    }

    @Override // my2
    public final boolean R(TLRPC.Document document) {
        return false;
    }

    @Override // my2
    public final Boolean T(TLRPC.Document document) {
        TLRPC.User f;
        if (!xgc.h(xgc.t0).p() || !s87.H2(document) || (f = xgc.h(xgc.t0).f()) == null) {
            return null;
        }
        Long i = lhc.i(f);
        return Boolean.valueOf(document != null && (i == null || i.longValue() != document.id));
    }

    @Override // my2
    public final boolean U() {
        return true;
    }

    @Override // my2
    public final long a() {
        return 0L;
    }

    @Override // my2
    public final boolean b() {
        return false;
    }

    @Override // my2
    public final boolean c() {
        e eVar = this.a.i1;
        if (eVar instanceof bw1) {
            return ((bw1) eVar).W7();
        }
        return false;
    }

    @Override // my2
    public final TLRPC.TL_messageMediaPoll d() {
        return null;
    }

    @Override // my2
    public final boolean e(TLRPC.Document document) {
        return false;
    }

    @Override // my2
    public final boolean f() {
        return false;
    }

    @Override // my2
    public final TLRPC.PollAnswer g() {
        return null;
    }

    @Override // my2
    public final boolean h() {
        return true;
    }

    @Override // my2
    public final boolean i() {
        return false;
    }

    @Override // my2
    public final boolean j(int i) {
        e eVar = this.a.i1;
        if (!(eVar instanceof bw1) || !((bw1) eVar).N4()) {
            return false;
        }
        if (xgc.h(xgc.t0).p()) {
            return true;
        }
        return ((bw1) eVar).i() != null && lhc.D(((bw1) eVar).i());
    }

    @Override // my2
    public final boolean n() {
        return false;
    }

    @Override // my2
    public final void r(TLRPC.Document document) {
        TLRPC.EmojiStatus emojiStatus;
        if (document == null) {
            emojiStatus = new TLRPC.TL_emojiStatusEmpty();
        } else {
            TLRPC.TL_emojiStatus tL_emojiStatus = new TLRPC.TL_emojiStatus();
            tL_emojiStatus.document_id = document.id;
            emojiStatus = tL_emojiStatus;
        }
        TLRPC.User f = xgc.h(xgc.t0).f();
        Object tL_emojiStatusEmpty = f == null ? new TLRPC.TL_emojiStatusEmpty() : f.emoji_status;
        o04 o04Var = this.a;
        yg7.s1(o04Var.a).u5(emojiStatus, null);
        ui3 ui3Var = new ui3(this, tL_emojiStatusEmpty, (byte) 29);
        if (document != null) {
            new b41((FrameLayout) o04Var.b, o04Var.H0).r(document, of6.M0(2131745260, null), of6.M0(2131743526, null), ui3Var).j();
            return;
        }
        l31 l31Var = new l31(o04Var.getContext(), o04Var.H0);
        l31Var.b.setText(of6.M0(2131746001, null));
        l31Var.a.setImageResource(R.drawable.msg_settings_premium);
        r31 r31Var = new r31(o04Var.H0, o04Var.getContext(), true);
        r31Var.b = ui3Var;
        l31Var.setButton(r31Var);
        t31.f((FrameLayout) o04Var.b, l31Var, 1500).j();
    }

    @Override // my2
    public final boolean t() {
        return true;
    }

    @Override // my2
    public final s87 x() {
        return null;
    }

    @Override // my2
    public final boolean y() {
        return false;
    }

    @Override // my2
    public final void z(TLRPC.Document document) {
        o04 o04Var = this.a;
        e eVar = o04Var.i1;
        if (eVar instanceof bw1) {
            ((bw1) eVar).yb(document);
        }
        o04Var.B0();
        o04Var.dismiss();
    }

    @Override // my2
    public final void C(TLRPC.Document document) {
    }

    @Override // my2
    public final void K(vca vcaVar) {
    }

    @Override // my2
    public final void N() {
    }

    @Override // my2
    public final void P() {
    }

    @Override // my2
    public final void S(String str) {
    }

    @Override // my2
    public final void l(String str) {
    }

    @Override // my2
    public final void m(TLRPC.Document document) {
    }

    @Override // my2
    public final void o(TLRPC.Document document) {
    }

    @Override // my2
    public final void p() {
    }

    @Override // my2
    public final void q() {
    }

    @Override // my2
    public final void v(String str) {
    }

    @Override // my2
    public final void L(Object obj, Object obj2) {
    }

    @Override // my2
    public final void Q(TLRPC.InputStickerSet inputStickerSet, boolean z) {
    }

    @Override // my2
    public final void s(TLRPC.StickerSet stickerSet, String str) {
    }

    @Override // my2
    public final void E(CharSequence charSequence, String str, ty1 ty1Var) {
    }

    @Override // my2
    public final void u(Object obj, Object obj2, boolean z, int i, int i2) {
    }

    @Override // my2
    public final void k(TLRPC.Document document, String str, Object obj, boolean z, int i, int i2) {
    }
}
