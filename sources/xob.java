// default package

import android.graphics.Paint;
import android.text.SpannableStringBuilder;
import android.view.ViewGroup;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class xob implements gz2 {
    public final /* synthetic */ bpb a;

    public xob(bpb bpbVar) {
        this.a = bpbVar;
    }

    @Override // gz2
    public final boolean A() {
        return false;
    }

    @Override // gz2
    public final boolean B(TLRPC.Document document) {
        if (this.a.E) {
            return false;
        }
        return dlc.h(dlc.t0).p();
    }

    @Override // gz2
    public final String D(boolean z) {
        return null;
    }

    @Override // gz2
    public final void E(TLRPC.Document document) {
        zob zobVar;
        SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(ab7.U(document));
        valueOf.setSpan(new bn(document, (Paint.FontMetricsInt) null), 0, valueOf.length(), 33);
        if (!bm.g(valueOf) || (zobVar = this.a.c) == null) {
            return;
        }
        m41.b0(zobVar.getParentFragment()).i(hi6.M0(2131751143, null)).j();
    }

    @Override // gz2
    public final boolean F() {
        return false;
    }

    @Override // gz2
    public final s06 G(ViewGroup viewGroup) {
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
        if (this.a.F || !dlc.h(dlc.t0).p() || (f = dlc.h(dlc.t0).f()) == null) {
            return null;
        }
        Long i = rlc.i(f);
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
        zob zobVar = this.a.c;
        if (zobVar == null) {
            return false;
        }
        e parentFragment = zobVar.getParentFragment();
        if (parentFragment instanceof gw1) {
            return ((gw1) parentFragment).T7();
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
        zob zobVar = this.a.c;
        if (zobVar == null) {
            return false;
        }
        e parentFragment = zobVar.getParentFragment();
        if (!(parentFragment instanceof gw1)) {
            return false;
        }
        gw1 gw1Var = (gw1) parentFragment;
        if (!gw1Var.M4()) {
            return false;
        }
        if (dlc.h(dlc.t0).p()) {
            return true;
        }
        return gw1Var.h() != null && rlc.D(gw1Var.h());
    }

    @Override // gz2
    public final boolean o() {
        return false;
    }

    @Override // gz2
    public final void s(TLRPC.Document document) {
        TLRPC.EmojiStatus emojiStatus;
        bpb bpbVar = this.a;
        yxb yxbVar = bpbVar.b;
        if (document == null) {
            emojiStatus = new TLRPC.TL_emojiStatusEmpty();
        } else {
            TLRPC.TL_emojiStatus tL_emojiStatus = new TLRPC.TL_emojiStatus();
            tL_emojiStatus.document_id = document.id;
            emojiStatus = tL_emojiStatus;
        }
        TLRPC.User f = dlc.h(dlc.t0).f();
        Object tL_emojiStatusEmpty = f == null ? new TLRPC.TL_emojiStatusEmpty() : f.emoji_status;
        lj7.s1(bpbVar.a).w5(emojiStatus, null);
        seb sebVar = new seb((Object) this, tL_emojiStatusEmpty, (byte) 29);
        zob zobVar = bpbVar.c;
        e parentFragment = zobVar == null ? null : zobVar.getParentFragment();
        if (parentFragment != null) {
            if (document != null) {
                m41.b0(parentFragment).r(document, hi6.M0(2131745179, null), hi6.M0(2131743443, null), sebVar).j();
                return;
            }
            w31 w31Var = new w31(bpbVar.getContext(), yxbVar);
            w31Var.b.setText(hi6.M0(2131745929, null));
            w31Var.a.setImageResource(R.drawable.msg_settings_premium);
            c41 c41Var = new c41(yxbVar, bpbVar.getContext(), true);
            c41Var.b = sebVar;
            w31Var.setButton(c41Var);
            e41.g(parentFragment, w31Var, 1500).j();
        }
    }

    @Override // gz2
    public final boolean u() {
        return true;
    }

    @Override // gz2
    public final ab7 x() {
        return null;
    }

    @Override // gz2
    public final boolean y() {
        return false;
    }

    @Override // gz2
    public final void z(TLRPC.Document document) {
        bpb bpbVar = this.a;
        zob zobVar = bpbVar.c;
        if (zobVar != null) {
            e parentFragment = zobVar.getParentFragment();
            if (parentFragment instanceof gw1) {
                ((gw1) parentFragment).vb(document);
                bpbVar.c.setFieldText("");
            }
        }
    }

    @Override // gz2
    public final void C(TLRPC.Document document) {
    }

    @Override // gz2
    public final void J(jga jgaVar) {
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
