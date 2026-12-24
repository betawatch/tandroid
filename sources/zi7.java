// default package

import android.graphics.RectF;
import android.text.style.CharacterStyle;
import android.text.style.URLSpan;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class zi7 implements xf2 {
    public final /* synthetic */ lt a;

    public zi7(lt ltVar) {
        this.a = ltVar;
    }

    @Override // xf2
    public final boolean A(eg2 eg2Var, TLRPC.TodoItem todoItem) {
        return false;
    }

    @Override // xf2
    public final boolean G() {
        return true;
    }

    @Override // xf2
    public final boolean G0(eg2 eg2Var, TLRPC.TodoItem todoItem, boolean z) {
        return false;
    }

    @Override // xf2
    public final void H(eg2 eg2Var, CharacterStyle characterStyle, boolean z) {
        aj7 aj7Var = (aj7) this.a.d;
        if (aj7Var.a != 2 || aj7Var.g0.d.w == characterStyle || eg2Var.getMessageObject() == null || !(characterStyle instanceof URLSpan)) {
            return;
        }
        URLSpan uRLSpan = (URLSpan) characterStyle;
        String url = uRLSpan.getURL();
        gj7 gj7Var = aj7Var.g0;
        ji7 ji7Var = gj7Var.d;
        ji7Var.w = uRLSpan;
        ji7Var.v = null;
        yx1 yx1Var = gj7Var.c;
        if (yx1Var != null && url != null) {
            yx1Var.Bb(url, true);
        }
        aj7Var.h(eg2Var);
    }

    @Override // xf2
    public final cv8 H1() {
        return null;
    }

    @Override // xf2
    public final boolean I() {
        return false;
    }

    @Override // xf2
    public final boolean J1(long j) {
        return false;
    }

    @Override // xf2
    public final int N() {
        return 0;
    }

    @Override // xf2
    public final String O0(eg2 eg2Var) {
        return null;
    }

    @Override // xf2
    public final int P(eg2 eg2Var) {
        return 0;
    }

    @Override // xf2
    public final boolean Q0(eg2 eg2Var, TL_iv.PageBlock pageBlock) {
        return false;
    }

    @Override // xf2
    public final boolean Q1(fi7 fi7Var) {
        return true;
    }

    @Override // xf2
    public final iy1 R() {
        return null;
    }

    @Override // xf2
    public final boolean T1(eg2 eg2Var, TLRPC.User user) {
        return false;
    }

    @Override // xf2
    public final boolean V1(eg2 eg2Var) {
        return false;
    }

    @Override // xf2
    public final boolean X() {
        return false;
    }

    @Override // xf2
    public final CharacterStyle Y(eg2 eg2Var) {
        aj7 aj7Var = (aj7) this.a.d;
        if (aj7Var.a != 2) {
            return null;
        }
        ji7 ji7Var = aj7Var.g0.d;
        if (ji7Var.n) {
            return null;
        }
        return ji7Var.w;
    }

    @Override // xf2
    public final boolean b() {
        aj7 aj7Var = (aj7) this.a.d;
        if (aj7Var.a != 2) {
            return false;
        }
        ji7 ji7Var = aj7Var.g0.d;
        return (ji7Var.n || ji7Var.i) ? false : true;
    }

    @Override // xf2
    public final boolean b0() {
        return b();
    }

    @Override // xf2
    public final boolean e1() {
        return false;
    }

    @Override // xf2
    public final boolean e2(int i) {
        return false;
    }

    @Override // xf2
    public final boolean f() {
        return true;
    }

    @Override // xf2
    public final /* synthetic */ boolean f1(fi7 fi7Var) {
        return ds1.a(fi7Var);
    }

    @Override // xf2
    public final boolean f2(eg2 eg2Var, fi7 fi7Var) {
        return false;
    }

    @Override // xf2
    public final boolean g1(eg2 eg2Var, int i) {
        aj7 aj7Var = (aj7) this.a.d;
        if (aj7Var.a != 2 || i != 1) {
            return false;
        }
        ji7 ji7Var = aj7Var.g0.d;
        if (ji7Var.n) {
            return false;
        }
        TLRPC.WebPage webPage = ji7Var.v;
        return webPage == null || (webPage instanceof TLRPC.TL_webPagePending);
    }

    @Override // xf2
    public final n6c h2() {
        return ((aj7) this.a.d).e;
    }

    @Override // xf2
    public final boolean i0(eg2 eg2Var, boolean z) {
        return false;
    }

    @Override // xf2
    public final boolean m0(eg2 eg2Var, TLRPC.Chat chat) {
        return false;
    }

    @Override // xf2
    public final boolean p0(eg2 eg2Var, TLRPC.PollAnswer pollAnswer) {
        return false;
    }

    @Override // xf2
    public final void r1(eg2 eg2Var, TLRPC.WebPage webPage, String str, boolean z) {
        m31.u(eg2Var.getContext(), str);
    }

    @Override // xf2
    public final String s(long j) {
        return null;
    }

    @Override // xf2
    public final boolean s0(eg2 eg2Var) {
        return false;
    }

    @Override // xf2
    public final int t0() {
        return 0;
    }

    @Override // xf2
    public final boolean t1() {
        return false;
    }

    @Override // xf2
    public final boolean x0(long j) {
        return false;
    }

    @Override // xf2
    public final boolean y1(co coVar) {
        return false;
    }

    @Override // xf2
    public final void R0() {
    }

    @Override // xf2
    public final void a2() {
    }

    @Override // xf2
    public final void g2() {
    }

    @Override // xf2
    public final void j() {
    }

    @Override // xf2
    public final void o0() {
    }

    @Override // xf2
    public final void q() {
    }

    @Override // xf2
    public final void x1() {
    }

    @Override // xf2
    public final void C0(eg2 eg2Var) {
    }

    @Override // xf2
    public final void E(eg2 eg2Var) {
    }

    @Override // xf2
    public final void E1(eg2 eg2Var) {
    }

    @Override // xf2
    public final void G1(eg2 eg2Var) {
    }

    @Override // xf2
    public final void L0(eg2 eg2Var) {
    }

    @Override // xf2
    public final void M1(eg2 eg2Var) {
    }

    @Override // xf2
    public final void O(eg2 eg2Var) {
    }

    @Override // xf2
    public final void P0(eg2 eg2Var) {
    }

    @Override // xf2
    public final void Q(eg2 eg2Var) {
    }

    @Override // xf2
    public final void S(fi7 fi7Var) {
    }

    @Override // xf2
    public final void S0(eg2 eg2Var) {
    }

    @Override // xf2
    public final void V0(eg2 eg2Var) {
    }

    @Override // xf2
    public final void W(int i) {
    }

    @Override // xf2
    public final void X0(eg2 eg2Var) {
    }

    @Override // xf2
    public final void b2(eg2 eg2Var) {
    }

    @Override // xf2
    public final void c0(fi7 fi7Var) {
    }

    @Override // xf2
    public final void d0(String str) {
    }

    @Override // xf2
    public final void d1(eg2 eg2Var) {
    }

    @Override // xf2
    public final void g0(eg2 eg2Var) {
    }

    @Override // xf2
    public final void i2(eg2 eg2Var) {
    }

    @Override // xf2
    public final void j1(ci7 ci7Var) {
    }

    @Override // xf2
    public final void k(eg2 eg2Var) {
    }

    @Override // xf2
    public final void s1(eg2 eg2Var) {
    }

    @Override // xf2
    public final void z(eg2 eg2Var) {
    }

    @Override // xf2
    public final void A0(eg2 eg2Var, boolean z) {
    }

    @Override // xf2
    public final void I0(eg2 eg2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override // xf2
    public final void I1(String str, String str2) {
    }

    @Override // xf2
    public final void S1(eg2 eg2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    @Override // xf2
    public final void T(eg2 eg2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
    }

    @Override // xf2
    public final void U(eg2 eg2Var, ad8 ad8Var) {
    }

    @Override // xf2
    public final void e0(eg2 eg2Var, int i) {
    }

    @Override // xf2
    public final void h1(eg2 eg2Var, boolean z) {
    }

    @Override // xf2
    public final void j0(eg2 eg2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override // xf2
    public final void o1(eg2 eg2Var, int i) {
    }

    @Override // xf2
    public final void r0(eg2 eg2Var, long j) {
    }

    @Override // xf2
    public final void u1(eg2 eg2Var, ht0 ht0Var) {
    }

    @Override // xf2
    public final void C1(eg2 eg2Var, TLObject tLObject, boolean z) {
    }

    @Override // xf2
    public final void D(eg2 eg2Var, TLRPC.Document document, RectF rectF) {
    }

    @Override // xf2
    public final void M0(eg2 eg2Var, float f, float f2) {
    }

    @Override // xf2
    public final void Z1(eg2 eg2Var, float f, float f2) {
    }

    @Override // xf2
    public final void c1(eg2 eg2Var, float f, float f2) {
    }

    @Override // xf2
    public final void d2(eg2 eg2Var, boolean z, boolean z2) {
    }

    @Override // xf2
    public final void l0(eg2 eg2Var, int i, int i2) {
    }

    @Override // xf2
    public final void p1(eg2 eg2Var, boolean z, boolean z2) {
    }

    @Override // xf2
    public final void v(eg2 eg2Var, float f, float f2) {
    }

    @Override // xf2
    public final void V(eg2 eg2Var, TLRPC.User user, float f, float f2) {
    }

    @Override // xf2
    public final void n0(eg2 eg2Var, float f, float f2, boolean z) {
    }

    @Override // xf2
    public final void o(eg2 eg2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
    }

    @Override // xf2
    public final void y(eg2 eg2Var, TLRPC.User user, TLRPC.Document document, String str) {
    }

    @Override // xf2
    public final void F(eg2 eg2Var, int i, float f, float f2, boolean z) {
    }

    @Override // xf2
    public final void T0(eg2 eg2Var, TLRPC.ReactionCount reactionCount, boolean z, float f, float f2) {
    }

    @Override // xf2
    public final void Z0(eg2 eg2Var, ArrayList arrayList, int i, int i2, int i3) {
    }

    @Override // xf2
    public final void R1(eg2 eg2Var, TLRPC.Chat chat, int i, float f, float f2, boolean z) {
    }

    @Override // xf2
    public final void q1(fi7 fi7Var, String str, String str2, String str3, String str4, int i, int i2) {
    }
}
