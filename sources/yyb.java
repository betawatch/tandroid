// default package

import android.graphics.Paint;
import android.text.SpannableStringBuilder;
import android.view.ViewGroup;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class yyb implements f13 {
    public final /* synthetic */ czb a;

    public yyb(czb czbVar) {
        this.a = czbVar;
    }

    @Override // f13
    public final vh7 D() {
        return null;
    }

    @Override // f13
    public final boolean E() {
        return false;
    }

    @Override // f13
    public final void F(TLRPC.Document document) {
        czb czbVar = this.a;
        azb azbVar = czbVar.c;
        if (azbVar != null) {
            e parentFragment = azbVar.getParentFragment();
            if (parentFragment instanceof rx1) {
                ((rx1) parentFragment).Jb(document);
                czbVar.c.setFieldText("");
            }
        }
    }

    @Override // f13
    public final boolean G() {
        return false;
    }

    @Override // f13
    public final boolean H(TLRPC.Document document) {
        if (this.a.H) {
            return false;
        }
        return mfe.h(mfe.w0).p();
    }

    @Override // f13
    public final String J(boolean z) {
        return null;
    }

    @Override // f13
    public final void K(TLRPC.Document document) {
        azb azbVar;
        SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(vh7.V(document));
        valueOf.setSpan(new ao(document, (Paint.FontMetricsInt) null), 0, valueOf.length(), 33);
        if (!an.g(valueOf) || (azbVar = this.a.c) == null) {
            return;
        }
        x51.b0(azbVar.getParentFragment()).i(qo6.M0(2131751107, null)).j();
    }

    @Override // f13
    public final boolean L() {
        return false;
    }

    @Override // f13
    public final y66 N(ViewGroup viewGroup) {
        return null;
    }

    @Override // f13
    public final boolean Q() {
        return false;
    }

    @Override // f13
    public final boolean V(TLRPC.Document document) {
        return false;
    }

    @Override // f13
    public final Boolean X(TLRPC.Document document) {
        TLRPC.User f;
        if (this.a.I || !mfe.h(mfe.w0).p() || (f = mfe.h(mfe.w0).f()) == null) {
            return null;
        }
        Long i = zfe.i(f);
        return Boolean.valueOf(document != null && (i == null || i.longValue() != document.id));
    }

    @Override // f13
    public final boolean Z() {
        return true;
    }

    @Override // f13
    public final long a() {
        return 0L;
    }

    @Override // f13
    public final boolean b() {
        return false;
    }

    @Override // f13
    public final boolean d() {
        azb azbVar = this.a.c;
        if (azbVar == null) {
            return false;
        }
        e parentFragment = azbVar.getParentFragment();
        if (parentFragment instanceof rx1) {
            return ((rx1) parentFragment).f8();
        }
        return false;
    }

    @Override // f13
    public final TLRPC.TL_messageMediaPoll e() {
        return null;
    }

    @Override // f13
    public final boolean f(TLRPC.Document document) {
        return false;
    }

    @Override // f13
    public final boolean g() {
        return false;
    }

    @Override // f13
    public final TLRPC.PollAnswer h() {
        return null;
    }

    @Override // f13
    public final boolean k() {
        return true;
    }

    @Override // f13
    public final boolean m() {
        return false;
    }

    @Override // f13
    public final boolean n(int i) {
        azb azbVar = this.a.c;
        if (azbVar == null) {
            return false;
        }
        e parentFragment = azbVar.getParentFragment();
        if (!(parentFragment instanceof rx1)) {
            return false;
        }
        rx1 rx1Var = (rx1) parentFragment;
        if (!rx1Var.U4()) {
            return false;
        }
        if (mfe.h(mfe.w0).p()) {
            return true;
        }
        return rx1Var.j() != null && zfe.D(rx1Var.j());
    }

    @Override // f13
    public final boolean s() {
        return false;
    }

    @Override // f13
    public final void x(TLRPC.Document document) {
        TLRPC.EmojiStatus emojiStatus;
        czb czbVar = this.a;
        krd krdVar = czbVar.b;
        if (document == null) {
            emojiStatus = new TLRPC.TL_emojiStatusEmpty();
        } else {
            TLRPC.TL_emojiStatus tL_emojiStatus = new TLRPC.TL_emojiStatus();
            tL_emojiStatus.document_id = document.id;
            emojiStatus = tL_emojiStatus;
        }
        TLRPC.User f = mfe.h(mfe.w0).f();
        Object tL_emojiStatusEmpty = f == null ? new TLRPC.TL_emojiStatusEmpty() : f.emoji_status;
        kq7.w1(czbVar.a).C5(emojiStatus, null);
        lpb lpbVar = new lpb(this, tL_emojiStatusEmpty, (byte) 23);
        azb azbVar = czbVar.c;
        e parentFragment = azbVar == null ? null : azbVar.getParentFragment();
        if (parentFragment != null) {
            if (document != null) {
                x51.b0(parentFragment).r(document, qo6.M0(2131745101, null), qo6.M0(2131743334, null), lpbVar).j();
                return;
            }
            i51 i51Var = new i51(czbVar.getContext(), krdVar);
            i51Var.b.setText(qo6.M0(2131745851, null));
            i51Var.a.setImageResource(R.drawable.msg_settings_premium);
            o51 o51Var = new o51(krdVar, czbVar.getContext(), true);
            o51Var.b = lpbVar;
            i51Var.setButton(o51Var);
            q51.g(parentFragment, i51Var, 1500).j();
        }
    }

    @Override // f13
    public final boolean z() {
        return true;
    }

    @Override // f13
    public final void R() {
    }

    @Override // f13
    public final void T() {
    }

    @Override // f13
    public final void v() {
    }

    @Override // f13
    public final void w() {
    }

    @Override // f13
    public final void B(String str) {
    }

    @Override // f13
    public final void I(TLRPC.Document document) {
    }

    @Override // f13
    public final void O(ppa ppaVar) {
    }

    @Override // f13
    public final void W(String str) {
    }

    @Override // f13
    public final void p(String str) {
    }

    @Override // f13
    public final void r(TLRPC.Document document) {
    }

    @Override // f13
    public final void u(TLRPC.Document document) {
    }

    @Override // f13
    public final void P(Object obj, Object obj2) {
    }

    @Override // f13
    public final void U(TLRPC.InputStickerSet inputStickerSet, boolean z) {
    }

    @Override // f13
    public final void y(TLRPC.StickerSet stickerSet, String str) {
    }

    @Override // f13
    public final void q(CharSequence charSequence, String str, pw1 pw1Var) {
    }

    @Override // f13
    public final void A(Object obj, Object obj2, boolean z, int i, int i2) {
    }

    @Override // f13
    public final void o(TLRPC.Document document, String str, Object obj, boolean z, int i, int i2) {
    }
}
