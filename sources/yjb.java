// default package

import android.graphics.Paint;
import android.text.SpannableStringBuilder;
import android.view.ViewGroup;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class yjb implements tx2 {
    public final /* synthetic */ ckb a;

    public yjb(ckb ckbVar) {
        this.a = ckbVar;
    }

    @Override // tx2
    public final boolean A() {
        return false;
    }

    @Override // tx2
    public final boolean B(TLRPC.Document document) {
        if (this.a.E) {
            return false;
        }
        return bgc.h(bgc.t0).p();
    }

    @Override // tx2
    public final String D(boolean z) {
        return null;
    }

    @Override // tx2
    public final void F(TLRPC.Document document) {
        akb akbVar;
        SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(a87.U(document));
        valueOf.setSpan(new gm(document, (Paint.FontMetricsInt) null), 0, valueOf.length(), 33);
        if (!gl.g(valueOf) || (akbVar = this.a.c) == null) {
            return;
        }
        p31.b0(akbVar.getParentFragment()).i(ve6.M0(2131751141, null)).j();
    }

    @Override // tx2
    public final boolean H() {
        return false;
    }

    @Override // tx2
    public final ix5 J(ViewGroup viewGroup) {
        return null;
    }

    @Override // tx2
    public final boolean M() {
        return false;
    }

    @Override // tx2
    public final boolean R(TLRPC.Document document) {
        return false;
    }

    @Override // tx2
    public final Boolean T(TLRPC.Document document) {
        TLRPC.User f;
        if (this.a.F || !bgc.h(bgc.t0).p() || (f = bgc.h(bgc.t0).f()) == null) {
            return null;
        }
        Long i = ogc.i(f);
        return Boolean.valueOf(document != null && (i == null || i.longValue() != document.id));
    }

    @Override // tx2
    public final boolean U() {
        return true;
    }

    @Override // tx2
    public final long a() {
        return 0L;
    }

    @Override // tx2
    public final boolean b() {
        return false;
    }

    @Override // tx2
    public final boolean c() {
        akb akbVar = this.a.c;
        if (akbVar == null) {
            return false;
        }
        e parentFragment = akbVar.getParentFragment();
        if (parentFragment instanceof ov1) {
            return ((ov1) parentFragment).V7();
        }
        return false;
    }

    @Override // tx2
    public final TLRPC.TL_messageMediaPoll d() {
        return null;
    }

    @Override // tx2
    public final boolean e(TLRPC.Document document) {
        return false;
    }

    @Override // tx2
    public final boolean f() {
        return false;
    }

    @Override // tx2
    public final TLRPC.PollAnswer g() {
        return null;
    }

    @Override // tx2
    public final boolean h() {
        return true;
    }

    @Override // tx2
    public final boolean i() {
        return false;
    }

    @Override // tx2
    public final boolean j(int i) {
        akb akbVar = this.a.c;
        if (akbVar == null) {
            return false;
        }
        e parentFragment = akbVar.getParentFragment();
        if (!(parentFragment instanceof ov1)) {
            return false;
        }
        ov1 ov1Var = (ov1) parentFragment;
        if (!ov1Var.M4()) {
            return false;
        }
        if (bgc.h(bgc.t0).p()) {
            return true;
        }
        return ov1Var.i() != null && ogc.D(ov1Var.i());
    }

    @Override // tx2
    public final boolean n() {
        return false;
    }

    @Override // tx2
    public final void r(TLRPC.Document document) {
        TLRPC.EmojiStatus emojiStatus;
        ckb ckbVar = this.a;
        ysb ysbVar = ckbVar.b;
        if (document == null) {
            emojiStatus = new TLRPC.TL_emojiStatusEmpty();
        } else {
            TLRPC.TL_emojiStatus tL_emojiStatus = new TLRPC.TL_emojiStatus();
            tL_emojiStatus.document_id = document.id;
            emojiStatus = tL_emojiStatus;
        }
        TLRPC.User f = bgc.h(bgc.t0).f();
        Object tL_emojiStatusEmpty = f == null ? new TLRPC.TL_emojiStatusEmpty() : f.emoji_status;
        fg7.s1(ckbVar.a).v5(emojiStatus, null);
        sdb sdbVar = new sdb((Object) this, tL_emojiStatusEmpty, (byte) 7);
        akb akbVar = ckbVar.c;
        e parentFragment = akbVar == null ? null : akbVar.getParentFragment();
        if (parentFragment != null) {
            if (document != null) {
                p31.b0(parentFragment).r(document, ve6.M0(2131745265, null), ve6.M0(2131743532, null), sdbVar).j();
                return;
            }
            z21 z21Var = new z21(ckbVar.getContext(), ysbVar);
            z21Var.b.setText(ve6.M0(2131746006, null));
            z21Var.a.setImageResource(R.drawable.msg_settings_premium);
            f31 f31Var = new f31(ysbVar, ckbVar.getContext(), true);
            f31Var.b = sdbVar;
            z21Var.setButton(f31Var);
            h31.g(parentFragment, z21Var, 1500).j();
        }
    }

    @Override // tx2
    public final boolean t() {
        return true;
    }

    @Override // tx2
    public final a87 x() {
        return null;
    }

    @Override // tx2
    public final boolean y() {
        return false;
    }

    @Override // tx2
    public final void z(TLRPC.Document document) {
        ckb ckbVar = this.a;
        akb akbVar = ckbVar.c;
        if (akbVar != null) {
            e parentFragment = akbVar.getParentFragment();
            if (parentFragment instanceof ov1) {
                ((ov1) parentFragment).xb(document);
                ckbVar.c.setFieldText("");
            }
        }
    }

    @Override // tx2
    public final void C(TLRPC.Document document) {
    }

    @Override // tx2
    public final void K(gca gcaVar) {
    }

    @Override // tx2
    public final void N() {
    }

    @Override // tx2
    public final void P() {
    }

    @Override // tx2
    public final void S(String str) {
    }

    @Override // tx2
    public final void l(String str) {
    }

    @Override // tx2
    public final void m(TLRPC.Document document) {
    }

    @Override // tx2
    public final void o(TLRPC.Document document) {
    }

    @Override // tx2
    public final void p() {
    }

    @Override // tx2
    public final void q() {
    }

    @Override // tx2
    public final void w(String str) {
    }

    @Override // tx2
    public final void L(Object obj, Object obj2) {
    }

    @Override // tx2
    public final void Q(TLRPC.InputStickerSet inputStickerSet, boolean z) {
    }

    @Override // tx2
    public final void s(TLRPC.StickerSet stickerSet, String str) {
    }

    @Override // tx2
    public final void E(CharSequence charSequence, String str, gy1 gy1Var) {
    }

    @Override // tx2
    public final void u(Object obj, Object obj2, boolean z, int i, int i2) {
    }

    @Override // tx2
    public final void k(TLRPC.Document document, String str, Object obj, boolean z, int i, int i2) {
    }
}
