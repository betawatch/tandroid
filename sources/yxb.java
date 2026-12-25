// default package

import android.graphics.Paint;
import android.text.SpannableStringBuilder;
import android.view.ViewGroup;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class yxb implements l13 {
    public final /* synthetic */ cyb a;

    public yxb(cyb cybVar) {
        this.a = cybVar;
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
        cyb cybVar = this.a;
        ayb aybVar = cybVar.c;
        if (aybVar != null) {
            e parentFragment = aybVar.getParentFragment();
            if (parentFragment instanceof wx1) {
                ((wx1) parentFragment).Gb(document);
                cybVar.c.setFieldText("");
            }
        }
    }

    @Override // l13
    public final boolean F() {
        return false;
    }

    @Override // l13
    public final boolean G(TLRPC.Document document) {
        if (this.a.H) {
            return false;
        }
        return yuc.h(yuc.w0).p();
    }

    @Override // l13
    public final String I(boolean z) {
        return null;
    }

    @Override // l13
    public final void K(TLRPC.Document document) {
        ayb aybVar;
        SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(qh7.V(document));
        valueOf.setSpan(new co(document, (Paint.FontMetricsInt) null), 0, valueOf.length(), 33);
        if (!cn.g(valueOf) || (aybVar = this.a.c) == null) {
            return;
        }
        b61.b0(aybVar.getParentFragment()).i(uo6.M0(2131751107, null)).j();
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
        if (this.a.I || !yuc.h(yuc.w0).p() || (f = yuc.h(yuc.w0).f()) == null) {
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
        ayb aybVar = this.a.c;
        if (aybVar == null) {
            return false;
        }
        e parentFragment = aybVar.getParentFragment();
        if (parentFragment instanceof wx1) {
            return ((wx1) parentFragment).c8();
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
        ayb aybVar = this.a.c;
        if (aybVar == null) {
            return false;
        }
        e parentFragment = aybVar.getParentFragment();
        if (!(parentFragment instanceof wx1)) {
            return false;
        }
        wx1 wx1Var = (wx1) parentFragment;
        if (!wx1Var.T4()) {
            return false;
        }
        if (yuc.h(yuc.w0).p()) {
            return true;
        }
        return wx1Var.j() != null && lvc.D(wx1Var.j());
    }

    @Override // l13
    public final boolean s() {
        return false;
    }

    @Override // l13
    public final void w(TLRPC.Document document) {
        TLRPC.EmojiStatus emojiStatus;
        cyb cybVar = this.a;
        z6c z6cVar = cybVar.b;
        if (document == null) {
            emojiStatus = new TLRPC.TL_emojiStatusEmpty();
        } else {
            TLRPC.TL_emojiStatus tL_emojiStatus = new TLRPC.TL_emojiStatus();
            tL_emojiStatus.document_id = document.id;
            emojiStatus = tL_emojiStatus;
        }
        TLRPC.User f = yuc.h(yuc.w0).f();
        Object tL_emojiStatusEmpty = f == null ? new TLRPC.TL_emojiStatusEmpty() : f.emoji_status;
        cq7.w1(cybVar.a).B5(emojiStatus, null);
        epb epbVar = new epb(this, tL_emojiStatusEmpty, (byte) 21);
        ayb aybVar = cybVar.c;
        e parentFragment = aybVar == null ? null : aybVar.getParentFragment();
        if (parentFragment != null) {
            if (document != null) {
                b61.b0(parentFragment).r(document, uo6.M0(2131745101, null), uo6.M0(2131743334, null), epbVar).j();
                return;
            }
            m51 m51Var = new m51(cybVar.getContext(), z6cVar);
            m51Var.b.setText(uo6.M0(2131745851, null));
            m51Var.a.setImageResource(R.drawable.msg_settings_premium);
            s51 s51Var = new s51(z6cVar, cybVar.getContext(), true);
            s51Var.b = epbVar;
            m51Var.setButton(s51Var);
            u51.g(parentFragment, m51Var, 1500).j();
        }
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
