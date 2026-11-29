// default package

import android.graphics.Paint;
import android.text.SpannableStringBuilder;
import android.view.ViewGroup;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class whb implements vx2 {
    public final /* synthetic */ aib a;

    public whb(aib aibVar) {
        this.a = aibVar;
    }

    @Override // vx2
    public final void A(TLRPC.Document document) {
        aib aibVar = this.a;
        yhb yhbVar = aibVar.c;
        if (yhbVar != null) {
            e parentFragment = yhbVar.getParentFragment();
            if (parentFragment instanceof zv1) {
                ((zv1) parentFragment).yb(document);
                aibVar.c.setFieldText("");
            }
        }
    }

    @Override // vx2
    public final boolean B() {
        return false;
    }

    @Override // vx2
    public final boolean D(TLRPC.Document document) {
        if (this.a.E) {
            return false;
        }
        return aec.h(aec.t0).p();
    }

    @Override // vx2
    public final String F(boolean z) {
        return null;
    }

    @Override // vx2
    public final void H(TLRPC.Document document) {
        yhb yhbVar;
        SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(s67.U(document));
        valueOf.setSpan(new hn(document, (Paint.FontMetricsInt) null), 0, valueOf.length(), 33);
        if (!hm.g(valueOf) || (yhbVar = this.a.c) == null) {
            return;
        }
        d41.b0(yhbVar.getParentFragment()).i(nd6.M0(2131751117, null)).j();
    }

    @Override // vx2
    public final boolean I() {
        return false;
    }

    @Override // vx2
    public final bw5 J(ViewGroup viewGroup) {
        return null;
    }

    @Override // vx2
    public final boolean M() {
        return false;
    }

    @Override // vx2
    public final boolean R(TLRPC.Document document) {
        return false;
    }

    @Override // vx2
    public final Boolean T(TLRPC.Document document) {
        TLRPC.User f;
        if (this.a.F || !aec.h(aec.t0).p() || (f = aec.h(aec.t0).f()) == null) {
            return null;
        }
        Long i = nec.i(f);
        return Boolean.valueOf(document != null && (i == null || i.longValue() != document.id));
    }

    @Override // vx2
    public final boolean U() {
        return true;
    }

    @Override // vx2
    public final long a() {
        return 0L;
    }

    @Override // vx2
    public final boolean b() {
        return false;
    }

    @Override // vx2
    public final boolean c() {
        yhb yhbVar = this.a.c;
        if (yhbVar == null) {
            return false;
        }
        e parentFragment = yhbVar.getParentFragment();
        if (parentFragment instanceof zv1) {
            return ((zv1) parentFragment).X7();
        }
        return false;
    }

    @Override // vx2
    public final TLRPC.TL_messageMediaPoll d() {
        return null;
    }

    @Override // vx2
    public final boolean e(TLRPC.Document document) {
        return false;
    }

    @Override // vx2
    public final boolean f() {
        return false;
    }

    @Override // vx2
    public final TLRPC.PollAnswer g() {
        return null;
    }

    @Override // vx2
    public final boolean h() {
        return true;
    }

    @Override // vx2
    public final boolean i() {
        return false;
    }

    @Override // vx2
    public final boolean j(int i) {
        yhb yhbVar = this.a.c;
        if (yhbVar == null) {
            return false;
        }
        e parentFragment = yhbVar.getParentFragment();
        if (!(parentFragment instanceof zv1)) {
            return false;
        }
        zv1 zv1Var = (zv1) parentFragment;
        if (!zv1Var.N4()) {
            return false;
        }
        if (aec.h(aec.t0).p()) {
            return true;
        }
        return zv1Var.i() != null && nec.D(zv1Var.i());
    }

    @Override // vx2
    public final boolean o() {
        return false;
    }

    @Override // vx2
    public final void t(TLRPC.Document document) {
        TLRPC.EmojiStatus emojiStatus;
        aib aibVar = this.a;
        wqb wqbVar = aibVar.b;
        if (document == null) {
            emojiStatus = new TLRPC.TL_emojiStatusEmpty();
        } else {
            TLRPC.TL_emojiStatus tL_emojiStatus = new TLRPC.TL_emojiStatus();
            tL_emojiStatus.document_id = document.id;
            emojiStatus = tL_emojiStatus;
        }
        TLRPC.User f = aec.h(aec.t0).f();
        Object tL_emojiStatusEmpty = f == null ? new TLRPC.TL_emojiStatusEmpty() : f.emoji_status;
        ye7.t1(aibVar.a).w5(emojiStatus, null);
        wbb wbbVar = new wbb((Object) this, tL_emojiStatusEmpty, (byte) 4);
        yhb yhbVar = aibVar.c;
        e parentFragment = yhbVar == null ? null : yhbVar.getParentFragment();
        if (parentFragment != null) {
            if (document != null) {
                d41.b0(parentFragment).r(document, nd6.M0(2131745241, null), nd6.M0(2131743508, null), wbbVar).j();
                return;
            }
            n31 n31Var = new n31(aibVar.getContext(), wqbVar);
            n31Var.b.setText(nd6.M0(2131745982, null));
            n31Var.a.setImageResource(R.drawable.msg_settings_premium);
            t31 t31Var = new t31(wqbVar, aibVar.getContext(), true);
            t31Var.b = wbbVar;
            n31Var.setButton(t31Var);
            v31.g(parentFragment, n31Var, 1500).j();
        }
    }

    @Override // vx2
    public final boolean v() {
        return true;
    }

    @Override // vx2
    public final s67 y() {
        return null;
    }

    @Override // vx2
    public final boolean z() {
        return false;
    }

    @Override // vx2
    public final void N() {
    }

    @Override // vx2
    public final void P() {
    }

    @Override // vx2
    public final void q() {
    }

    @Override // vx2
    public final void r() {
    }

    @Override // vx2
    public final void E(TLRPC.Document document) {
    }

    @Override // vx2
    public final void K(caa caaVar) {
    }

    @Override // vx2
    public final void S(String str) {
    }

    @Override // vx2
    public final void l(String str) {
    }

    @Override // vx2
    public final void n(TLRPC.Document document) {
    }

    @Override // vx2
    public final void p(TLRPC.Document document) {
    }

    @Override // vx2
    public final void x(String str) {
    }

    @Override // vx2
    public final void L(Object obj, Object obj2) {
    }

    @Override // vx2
    public final void Q(TLRPC.InputStickerSet inputStickerSet, boolean z) {
    }

    @Override // vx2
    public final void u(TLRPC.StickerSet stickerSet, String str) {
    }

    @Override // vx2
    public final void m(CharSequence charSequence, String str, ox1 ox1Var) {
    }

    @Override // vx2
    public final void w(Object obj, Object obj2, boolean z, int i, int i2) {
    }

    @Override // vx2
    public final void k(TLRPC.Document document, String str, Object obj, boolean z, int i, int i2) {
    }
}
