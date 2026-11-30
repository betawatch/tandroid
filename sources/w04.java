// default package

import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.drawable.RippleDrawable;
import android.text.SpannableStringBuilder;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class w04 implements ax2 {
    public final /* synthetic */ a34 a;

    public w04(a34 a34Var) {
        this.a = a34Var;
    }

    @Override // ax2
    public final boolean A() {
        return true;
    }

    @Override // ax2
    public final boolean B(TLRPC.Document document) {
        return true;
    }

    @Override // ax2
    public final void D(TLRPC.Document document) {
        TLRPC.TL_stickers_removeStickerFromSet tL_stickers_removeStickerFromSet = new TLRPC.TL_stickers_removeStickerFromSet();
        tL_stickers_removeStickerFromSet.sticker = qu6.c0(document, "").document;
        ConnectionsManager.getInstance(this.a.d1).sendRequest(tL_stickers_removeStickerFromSet, new ye(this, (byte) 23));
    }

    @Override // ax2
    public final String E(boolean z) {
        a34 a34Var = this.a;
        if (z) {
            xa9 adapter = a34Var.i0.getAdapter();
            f24 f24Var = a34Var.k0;
            if (adapter == f24Var) {
                return f24Var.x;
            }
            return null;
        }
        xa9 adapter2 = a34Var.Q.getAdapter();
        a24 a24Var = a34Var.T;
        if (adapter2 == a24Var) {
            return a24Var.w;
        }
        return null;
    }

    @Override // ax2
    public final void G(TLRPC.Document document) {
        SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(a77.U(document));
        valueOf.setSpan(new hm(document, (Paint.FontMetricsInt) null), 0, valueOf.length(), 33);
        if (hl.g(valueOf)) {
            a34 a34Var = this.a;
            e eVar = a34Var.Z1;
            (eVar != null ? e31.b0(eVar) : new e31(a34Var.r, a34Var.a2)).i(xd6.M0(2131751141, null)).j();
        }
    }

    @Override // ax2
    public final boolean H() {
        return false;
    }

    @Override // ax2
    public final jw5 J(ViewGroup viewGroup) {
        return null;
    }

    @Override // ax2
    public final void L(Object obj, Object obj2) {
        a34 a34Var = this.a;
        d04 d04Var = a34Var.i0;
        if (d04Var.getAdapter() == a34Var.o0 || d04Var.getAdapter() == a34Var.k0) {
            a34Var.u1.e(obj, obj2);
        }
    }

    @Override // ax2
    public final boolean M() {
        return false;
    }

    @Override // ax2
    public final void O() {
        this.a.W();
    }

    @Override // ax2
    public final void P(TLRPC.InputStickerSet inputStickerSet, boolean z) {
        if (inputStickerSet == null) {
            return;
        }
        this.a.u1.d(null, inputStickerSet, false);
    }

    @Override // ax2
    public final boolean Q(TLRPC.Document document) {
        if (document == null) {
            return false;
        }
        ArrayList arrayList = bw3.i;
        StringBuilder sb = new StringBuilder("animated_");
        sb.append(document.id);
        return arrayList.contains(sb.toString());
    }

    @Override // ax2
    public final Boolean T(TLRPC.Document document) {
        TLRPC.User f;
        if (!wec.h(wec.t0).p() || (f = wec.h(wec.t0).f()) == null) {
            return null;
        }
        Long i = jfc.i(f);
        return Boolean.valueOf(document != null && (i == null || i.longValue() != document.id));
    }

    @Override // ax2
    public final boolean U() {
        return true;
    }

    @Override // ax2
    public final long a() {
        return this.a.u1.a();
    }

    @Override // ax2
    public final boolean b() {
        return this.a.u1.b();
    }

    @Override // ax2
    public final boolean c() {
        return this.a.u1.c();
    }

    @Override // ax2
    public final TLRPC.TL_messageMediaPoll d() {
        return null;
    }

    @Override // ax2
    public final boolean e(TLRPC.Document document) {
        return this.a.u1.k();
    }

    @Override // ax2
    public final boolean f() {
        return false;
    }

    @Override // ax2
    public final TLRPC.PollAnswer g() {
        return null;
    }

    @Override // ax2
    public final boolean h() {
        a34 a34Var = this.a;
        return (a34Var.Z1 == null && a34Var.v0) ? false : true;
    }

    @Override // ax2
    public final boolean i() {
        return false;
    }

    @Override // ax2
    public final boolean j(int i) {
        e eVar = this.a.Z1;
        if (i != 2) {
            return true;
        }
        if (!(eVar instanceof cv1) || !((cv1) eVar).M4()) {
            return false;
        }
        if (wec.h(wec.t0).p()) {
            return true;
        }
        return ((cv1) eVar).i() != null && jfc.D(((cv1) eVar).i());
    }

    @Override // ax2
    public final void k(TLRPC.Document document, String str, Object obj, boolean z, int i, int i2) {
        this.a.u1.x(null, document, str, obj, null, z, i);
    }

    @Override // ax2
    public final void m(TLRPC.Document document) {
        TLRPC.InputStickerSet inputStickerSet;
        int i = 0;
        while (true) {
            if (i >= document.attributes.size()) {
                inputStickerSet = null;
                break;
            }
            TLRPC.DocumentAttribute documentAttribute = document.attributes.get(i);
            if ((documentAttribute instanceof TLRPC.TL_documentAttributeSticker) && (inputStickerSet = documentAttribute.stickerset) != null) {
                break;
            } else {
                i++;
            }
        }
        a34 a34Var = this.a;
        p8b.H0(a34Var.Z1, qu6.d0(a34Var.d1).n0(inputStickerSet, true), document);
    }

    @Override // ax2
    public final boolean n() {
        return false;
    }

    @Override // ax2
    public final void o(TLRPC.Document document) {
        if (document != null) {
            String str = "animated_" + document.id;
            HashMap hashMap = bw3.h;
            hashMap.remove(str);
            ArrayList arrayList = bw3.i;
            arrayList.remove(str);
            if (hashMap.isEmpty() || arrayList.isEmpty()) {
                bw3.a(bw3.o[0]);
            }
            k14 k14Var = this.a.S;
            if (k14Var != null) {
                k14Var.F(false);
            }
        }
    }

    @Override // ax2
    public final void q() {
        n14 n14Var = this.a.Q;
        if (n14Var == null || n14Var.m3 == null) {
            return;
        }
        while (n14Var.m3.size() > 0) {
            m14 m14Var = (m14) n14Var.m3.valueAt(0);
            n14Var.m3.removeAt(0);
            if (m14Var != null) {
                if (m14Var.d.getBackground() instanceof RippleDrawable) {
                    m14Var.d.getBackground().setState(new int[0]);
                }
                m14Var.d.setPressed(false);
            }
        }
    }

    @Override // ax2
    public final void r(TLRPC.Document document) {
        TLRPC.EmojiStatus emojiStatus;
        a34 a34Var = this.a;
        FrameLayout frameLayout = a34Var.r;
        e eVar = a34Var.Z1;
        trb trbVar = a34Var.a2;
        if (document == null) {
            emojiStatus = new TLRPC.TL_emojiStatusEmpty();
        } else {
            TLRPC.TL_emojiStatus tL_emojiStatus = new TLRPC.TL_emojiStatus();
            tL_emojiStatus.document_id = document.id;
            emojiStatus = tL_emojiStatus;
        }
        TLRPC.User f = wec.h(wec.t0).f();
        Object tL_emojiStatusEmpty = f == null ? new TLRPC.TL_emojiStatusEmpty() : f.emoji_status;
        ef7.s1(a34Var.d1).v5(emojiStatus, null);
        hy3 hy3Var = new hy3(this, tL_emojiStatusEmpty, (byte) 1);
        if (document != null) {
            (eVar != null ? e31.b0(eVar) : new e31(frameLayout, trbVar)).r(document, xd6.M0(2131745265, null), xd6.M0(2131743532, null), hy3Var).j();
            return;
        }
        o21 o21Var = new o21(a34Var.getContext(), trbVar);
        o21Var.b.setText(xd6.M0(2131746006, null));
        ImageView imageView = o21Var.a;
        imageView.setImageResource(R.drawable.msg_settings_premium);
        imageView.setScaleX(0.8f);
        imageView.setScaleY(0.8f);
        vsb.s(imageView, xrb.z9, trbVar, PorterDuff.Mode.MULTIPLY);
        u21 u21Var = new u21(trbVar, a34Var.getContext(), true);
        u21Var.b = hy3Var;
        o21Var.setButton(u21Var);
        if (eVar != null) {
            w21.g(eVar, o21Var, 1500).j();
        } else {
            w21.f(frameLayout, o21Var, 1500).j();
        }
    }

    @Override // ax2
    public final boolean u() {
        return true;
    }

    @Override // ax2
    public final void v(Object obj, Object obj2, boolean z, int i, int i2) {
        a34 a34Var = this.a;
        d04 d04Var = a34Var.i0;
        if (d04Var.getAdapter() == a34Var.o0) {
            a34Var.u1.u(null, obj, null, obj2, z, i, i2);
        } else if (d04Var.getAdapter() == a34Var.k0) {
            a34Var.u1.u(null, obj, null, obj2, z, i, i2);
        }
    }

    @Override // ax2
    public final a77 x() {
        return null;
    }

    @Override // ax2
    public final boolean y() {
        return false;
    }

    @Override // ax2
    public final void z(TLRPC.Document document) {
        e eVar = this.a.Z1;
        if (eVar instanceof cv1) {
            ((cv1) eVar).xb(document);
        }
    }

    @Override // ax2
    public final void K(dba dbaVar) {
    }

    @Override // ax2
    public final void N() {
    }

    @Override // ax2
    public final void S(String str) {
    }

    @Override // ax2
    public final void l(String str) {
    }

    @Override // ax2
    public final void p() {
    }

    @Override // ax2
    public final void w(String str) {
    }

    @Override // ax2
    public final void t(TLRPC.StickerSet stickerSet, String str) {
    }

    @Override // ax2
    public final void F(CharSequence charSequence, String str, ux1 ux1Var) {
    }
}
