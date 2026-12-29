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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class w34 implements my2 {
    public final /* synthetic */ u54 a;

    public w34(u54 u54Var) {
        this.a = u54Var;
    }

    @Override // my2
    public final boolean A0() {
        return false;
    }

    @Override // my2
    public final void C(TLRPC.Document document) {
        oac oacVar;
        int i = 0;
        while (true) {
            if (i >= document.attributes.size()) {
                oacVar = null;
                break;
            }
            u0c u0cVar = document.attributes.get(i);
            if ((u0cVar instanceof a1c) && (oacVar = u0cVar.stickerset) != null) {
                break;
            } else {
                i++;
            }
        }
        u54 u54Var = this.a;
        meb.C0(u54Var.c2, zz6.e0(u54Var.g1).o0(oacVar, true), document);
    }

    @Override // my2
    public final boolean C1() {
        return false;
    }

    @Override // my2
    public final void E0(TLRPC.Document document) {
        e eVar = this.a.c2;
        if (eVar instanceof yv1) {
            ((yv1) eVar).Jb(document);
        }
    }

    @Override // my2
    public final boolean F0() {
        return true;
    }

    @Override // my2
    public final boolean G() {
        return false;
    }

    @Override // my2
    public final void I(TLRPC.Document document) {
        if (document != null) {
            String str = "animated_" + document.id;
            HashMap hashMap = oz3.h;
            hashMap.remove(str);
            ArrayList arrayList = oz3.i;
            arrayList.remove(str);
            if (hashMap.isEmpty() || arrayList.isEmpty()) {
                oz3.a(oz3.o[0]);
            }
            g44 g44Var = this.a.V;
            if (g44Var != null) {
                g44Var.F(false);
            }
        }
    }

    @Override // my2
    public final boolean J0(TLRPC.Document document) {
        return true;
    }

    @Override // my2
    public final void U() {
        i44 i44Var = this.a.T;
        if (i44Var == null || i44Var.j3 == null) {
            return;
        }
        while (i44Var.j3.size() > 0) {
            h44 h44Var = (h44) i44Var.j3.valueAt(0);
            i44Var.j3.removeAt(0);
            if (h44Var != null) {
                if (h44Var.d.getBackground() instanceof RippleDrawable) {
                    h44Var.d.getBackground().setState(new int[0]);
                }
                h44Var.d.setPressed(false);
            }
        }
    }

    @Override // my2
    public final void U1() {
        this.a.X();
    }

    @Override // my2
    public final void X0(TLRPC.Document document) {
        sce sceVar = new sce();
        sceVar.sticker = zz6.d0(document, "").document;
        ConnectionsManager.getInstance(this.a.g1).sendRequest(sceVar, new fg(this, (byte) 23));
    }

    @Override // my2
    public final String Z0(boolean z) {
        u54 u54Var = this.a;
        if (z) {
            gh9 adapter = u54Var.l0.getAdapter();
            a54 a54Var = u54Var.n0;
            if (adapter == a54Var) {
                return a54Var.x;
            }
            return null;
        }
        gh9 adapter2 = u54Var.T.getAdapter();
        v44 v44Var = u54Var.W;
        if (adapter2 == v44Var) {
            return v44Var.w;
        }
        return null;
    }

    @Override // my2
    public final long a() {
        return this.a.x1.a();
    }

    @Override // my2
    public final boolean a2(TLRPC.Document document) {
        if (document == null) {
            return false;
        }
        ArrayList arrayList = oz3.i;
        StringBuilder sb = new StringBuilder("animated_");
        sb.append(document.id);
        return arrayList.contains(sb.toString());
    }

    @Override // my2
    public final boolean b() {
        return this.a.x1.b();
    }

    @Override // my2
    public final boolean e() {
        return this.a.x1.e();
    }

    @Override // my2
    public final void f0(TLRPC.Document document) {
        TLRPC.EmojiStatus emojiStatus;
        u54 u54Var = this.a;
        FrameLayout frameLayout = u54Var.r;
        e eVar = u54Var.c2;
        ule uleVar = u54Var.d2;
        if (document == null) {
            emojiStatus = new TLRPC.TL_emojiStatusEmpty();
        } else {
            TLRPC.TL_emojiStatus tL_emojiStatus = new TLRPC.TL_emojiStatus();
            tL_emojiStatus.document_id = document.id;
            emojiStatus = tL_emojiStatus;
        }
        k2d f = t9f.h(t9f.w0).f();
        Object tL_emojiStatusEmpty = f == null ? new TLRPC.TL_emojiStatusEmpty() : f.emoji_status;
        mk7.w1(u54Var.g1).A5(emojiStatus, null);
        c04 c04Var = new c04(this, tL_emojiStatusEmpty, (byte) 2);
        if (document != null) {
            (eVar != null ? v41.b0(eVar) : new v41(frameLayout, uleVar)).r(document, fj6.M0(2131745068, null), fj6.M0(2131743300, null), c04Var).j();
            return;
        }
        g41 g41Var = new g41(u54Var.getContext(), uleVar);
        g41Var.b.setText(fj6.M0(2131745818, null));
        ImageView imageView = g41Var.a;
        imageView.setImageResource(R.drawable.msg_settings_premium);
        imageView.setScaleX(0.8f);
        imageView.setScaleY(0.8f);
        ane.s(imageView, yle.t9, uleVar, PorterDuff.Mode.MULTIPLY);
        m41 m41Var = new m41(uleVar, u54Var.getContext(), true);
        m41Var.b = c04Var;
        g41Var.setButton(m41Var);
        if (eVar != null) {
            o41.g(eVar, g41Var, 1500).j();
        } else {
            o41.f(frameLayout, g41Var, 1500).j();
        }
    }

    @Override // my2
    public final TLRPC.TL_messageMediaPoll g() {
        return null;
    }

    @Override // my2
    public final void h1(TLRPC.Document document) {
        SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(dc7.V(document));
        valueOf.setSpan(new nn(document, (Paint.FontMetricsInt) null), 0, valueOf.length(), 33);
        if (nm.g(valueOf)) {
            u54 u54Var = this.a;
            e eVar = u54Var.c2;
            (eVar != null ? v41.b0(eVar) : new v41(u54Var.r, u54Var.d2)).i(fj6.M0(2131751107, null)).j();
        }
    }

    @Override // my2
    public final boolean i(TLRPC.Document document) {
        return this.a.x1.i();
    }

    @Override // my2
    public final boolean i1() {
        return false;
    }

    @Override // my2
    public final Boolean j2(TLRPC.Document document) {
        k2d f;
        if (!t9f.h(t9f.w0).p() || (f = t9f.h(t9f.w0).f()) == null) {
            return null;
        }
        Long h = faf.h(f);
        return Boolean.valueOf(document != null && (h == null || h.longValue() != document.id));
    }

    @Override // my2
    public final h16 l1(ViewGroup viewGroup) {
        return null;
    }

    @Override // my2
    public final boolean m() {
        return false;
    }

    @Override // my2
    public final boolean m0() {
        return true;
    }

    @Override // my2
    public final boolean m2() {
        return true;
    }

    @Override // my2
    public final TLRPC.PollAnswer o() {
        return null;
    }

    @Override // my2
    public final void p0(Object obj, Object obj2, boolean z, int i, int i2) {
        u54 u54Var = this.a;
        k34 k34Var = u54Var.l0;
        if (k34Var.getAdapter() == u54Var.r0) {
            u54Var.x1.t(null, obj, null, obj2, z, i, i2);
        } else if (k34Var.getAdapter() == u54Var.n0) {
            u54Var.x1.t(null, obj, null, obj2, z, i, i2);
        }
    }

    @Override // my2
    public final boolean q() {
        u54 u54Var = this.a;
        return (u54Var.c2 == null && u54Var.y0) ? false : true;
    }

    @Override // my2
    public final boolean s() {
        return false;
    }

    @Override // my2
    public final boolean v(int i) {
        e eVar = this.a.c2;
        if (i != 2) {
            return true;
        }
        if (!(eVar instanceof yv1) || !((yv1) eVar).U4()) {
            return false;
        }
        if (t9f.h(t9f.w0).p()) {
            return true;
        }
        return ((yv1) eVar).i() != null && faf.D(((yv1) eVar).i());
    }

    @Override // my2
    public final void w1(Object obj, Object obj2) {
        u54 u54Var = this.a;
        k34 k34Var = u54Var.l0;
        if (k34Var.getAdapter() == u54Var.r0 || k34Var.getAdapter() == u54Var.n0) {
            u54Var.x1.c(obj, obj2);
        }
    }

    @Override // my2
    public final void x(TLRPC.Document document, String str, Object obj, boolean z, int i, int i2) {
        this.a.x1.w(null, document, str, obj, null, z, i);
    }

    @Override // my2
    public final void y(oac oacVar, boolean z) {
        if (oacVar == null) {
            return;
        }
        this.a.x1.l(null, oacVar, false);
    }

    @Override // my2
    public final dc7 z0() {
        return null;
    }

    @Override // my2
    public final void I1() {
    }

    @Override // my2
    public final void M() {
    }

    @Override // my2
    public final void B(String str) {
    }

    @Override // my2
    public final void c2(String str) {
    }

    @Override // my2
    public final void q1(hha hhaVar) {
    }

    @Override // my2
    public final void t0(String str) {
    }

    @Override // my2
    public final void i0(TLRPC.StickerSet stickerSet, String str) {
    }

    @Override // my2
    public final void H1(CharSequence charSequence, String str, ox1 ox1Var) {
    }
}
