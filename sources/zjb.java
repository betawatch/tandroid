// default package

import android.graphics.Paint;
import android.text.SpannableStringBuilder;
import android.view.ViewGroup;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class zjb implements tx2 {
    public final /* synthetic */ dkb a;

    public zjb(dkb dkbVar) {
        this.a = dkbVar;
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
        return dgc.h(dgc.t0).p();
    }

    @Override // tx2
    public final String D(boolean z) {
        return null;
    }

    @Override // tx2
    public final void F(TLRPC.Document document) {
        bkb bkbVar;
        SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(z77.U(document));
        valueOf.setSpan(new gm(document, (Paint.FontMetricsInt) null), 0, valueOf.length(), 33);
        if (!gl.g(valueOf) || (bkbVar = this.a.c) == null) {
            return;
        }
        p31.b0(bkbVar.getParentFragment()).i(ue6.M0(2131751141, null)).j();
    }

    @Override // tx2
    public final boolean H() {
        return false;
    }

    @Override // tx2
    public final hx5 J(ViewGroup viewGroup) {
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
        if (this.a.F || !dgc.h(dgc.t0).p() || (f = dgc.h(dgc.t0).f()) == null) {
            return null;
        }
        Long i = rgc.i(f);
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
        bkb bkbVar = this.a.c;
        if (bkbVar == null) {
            return false;
        }
        e parentFragment = bkbVar.getParentFragment();
        if (parentFragment instanceof ov1) {
            return ((ov1) parentFragment).W7();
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
        bkb bkbVar = this.a.c;
        if (bkbVar == null) {
            return false;
        }
        e parentFragment = bkbVar.getParentFragment();
        if (!(parentFragment instanceof ov1)) {
            return false;
        }
        ov1 ov1Var = (ov1) parentFragment;
        if (!ov1Var.N4()) {
            return false;
        }
        if (dgc.h(dgc.t0).p()) {
            return true;
        }
        return ov1Var.i() != null && rgc.D(ov1Var.i());
    }

    @Override // tx2
    public final boolean n() {
        return false;
    }

    @Override // tx2
    public final void r(TLRPC.Document document) {
        TLRPC.EmojiStatus emojiStatus;
        dkb dkbVar = this.a;
        atb atbVar = dkbVar.b;
        if (document == null) {
            emojiStatus = new TLRPC.TL_emojiStatusEmpty();
        } else {
            TLRPC.TL_emojiStatus tL_emojiStatus = new TLRPC.TL_emojiStatus();
            tL_emojiStatus.document_id = document.id;
            emojiStatus = tL_emojiStatus;
        }
        TLRPC.User f = dgc.h(dgc.t0).f();
        Object tL_emojiStatusEmpty = f == null ? new TLRPC.TL_emojiStatusEmpty() : f.emoji_status;
        fg7.s1(dkbVar.a).v5(emojiStatus, null);
        pdb pdbVar = new pdb((Object) this, tL_emojiStatusEmpty, (byte) 8);
        bkb bkbVar = dkbVar.c;
        e parentFragment = bkbVar == null ? null : bkbVar.getParentFragment();
        if (parentFragment != null) {
            if (document != null) {
                p31.b0(parentFragment).r(document, ue6.M0(2131745260, null), ue6.M0(2131743527, null), pdbVar).j();
                return;
            }
            z21 z21Var = new z21(dkbVar.getContext(), atbVar);
            z21Var.b.setText(ue6.M0(2131746001, null));
            z21Var.a.setImageResource(R.drawable.msg_settings_premium);
            f31 f31Var = new f31(atbVar, dkbVar.getContext(), true);
            f31Var.b = pdbVar;
            z21Var.setButton(f31Var);
            h31.g(parentFragment, z21Var, 1500).j();
        }
    }

    @Override // tx2
    public final boolean t() {
        return true;
    }

    @Override // tx2
    public final z77 x() {
        return null;
    }

    @Override // tx2
    public final boolean y() {
        return false;
    }

    @Override // tx2
    public final void z(TLRPC.Document document) {
        dkb dkbVar = this.a;
        bkb bkbVar = dkbVar.c;
        if (bkbVar != null) {
            e parentFragment = bkbVar.getParentFragment();
            if (parentFragment instanceof ov1) {
                ((ov1) parentFragment).yb(document);
                dkbVar.c.setFieldText("");
            }
        }
    }

    @Override // tx2
    public final void N() {
    }

    @Override // tx2
    public final void P() {
    }

    @Override // tx2
    public final void p() {
    }

    @Override // tx2
    public final void q() {
    }

    @Override // tx2
    public final void C(TLRPC.Document document) {
    }

    @Override // tx2
    public final void K(hca hcaVar) {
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
