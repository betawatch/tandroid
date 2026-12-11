// default package

import android.graphics.RectF;
import android.text.style.CharacterStyle;
import android.text.style.URLSpan;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class xa7 implements nd2 {
    public final /* synthetic */ is a;

    public xa7(is isVar) {
        this.a = isVar;
    }

    @Override // nd2
    public final boolean D(td2 td2Var, TLRPC.TodoItem todoItem) {
        return false;
    }

    @Override // nd2
    public final boolean D1(an anVar) {
        return false;
    }

    @Override // nd2
    public final boolean G0(td2 td2Var, TLRPC.TodoItem todoItem, boolean z) {
        return false;
    }

    @Override // nd2
    public final boolean J() {
        return true;
    }

    @Override // nd2
    public final ul8 J1() {
        return null;
    }

    @Override // nd2
    public final void L(td2 td2Var, CharacterStyle characterStyle, boolean z) {
        ya7 ya7Var = (ya7) this.a.d;
        if (ya7Var.a != 2 || ya7Var.d0.d.w == characterStyle || td2Var.getMessageObject() == null || !(characterStyle instanceof URLSpan)) {
            return;
        }
        URLSpan uRLSpan = (URLSpan) characterStyle;
        String url = uRLSpan.getURL();
        eb7 eb7Var = ya7Var.d0;
        ga7 ga7Var = eb7Var.d;
        ga7Var.w = uRLSpan;
        ga7Var.v = null;
        hw1 hw1Var = eb7Var.c;
        if (hw1Var != null && url != null) {
            hw1Var.vb(url, true);
        }
        ya7Var.h(td2Var);
    }

    @Override // nd2
    public final boolean L1(long j) {
        return false;
    }

    @Override // nd2
    public final boolean M() {
        return false;
    }

    @Override // nd2
    public final int N() {
        return 0;
    }

    @Override // nd2
    public final String O0(td2 td2Var) {
        return null;
    }

    @Override // nd2
    public final int P(td2 td2Var) {
        return 0;
    }

    @Override // nd2
    public final qw1 R() {
        return null;
    }

    @Override // nd2
    public final boolean R1(ca7 ca7Var) {
        return true;
    }

    @Override // nd2
    public final boolean S0(td2 td2Var, TL_iv.PageBlock pageBlock) {
        return false;
    }

    @Override // nd2
    public final boolean V1(td2 td2Var, TLRPC.User user) {
        return false;
    }

    @Override // nd2
    public final boolean W1(td2 td2Var) {
        return false;
    }

    @Override // nd2
    public final boolean Y() {
        return false;
    }

    @Override // nd2
    public final CharacterStyle Z(td2 td2Var) {
        ya7 ya7Var = (ya7) this.a.d;
        if (ya7Var.a != 2) {
            return null;
        }
        ga7 ga7Var = ya7Var.d0.d;
        if (ga7Var.n) {
            return null;
        }
        return ga7Var.w;
    }

    @Override // nd2
    public final boolean b() {
        ya7 ya7Var = (ya7) this.a.d;
        if (ya7Var.a != 2) {
            return false;
        }
        ga7 ga7Var = ya7Var.d0.d;
        return (ga7Var.n || ga7Var.i) ? false : true;
    }

    @Override // nd2
    public final boolean b0() {
        return b();
    }

    @Override // nd2, jm1
    public final boolean f() {
        return true;
    }

    @Override // nd2
    public final boolean i2(int i) {
        return false;
    }

    @Override // nd2
    public final boolean j0(td2 td2Var, boolean z) {
        return false;
    }

    @Override // nd2
    public final boolean j2(td2 td2Var, ca7 ca7Var) {
        return false;
    }

    @Override // nd2
    public final mub l2() {
        return ((ya7) this.a.d).e;
    }

    @Override // nd2
    public final boolean m1() {
        return false;
    }

    @Override // nd2
    public final boolean n0(td2 td2Var, TLRPC.Chat chat) {
        return false;
    }

    @Override // nd2
    public final /* synthetic */ boolean n1(ca7 ca7Var) {
        return kq1.a(ca7Var);
    }

    @Override // nd2
    public final boolean o1(td2 td2Var, int i) {
        ya7 ya7Var = (ya7) this.a.d;
        if (ya7Var.a != 2 || i != 1) {
            return false;
        }
        ga7 ga7Var = ya7Var.d0.d;
        if (ga7Var.n) {
            return false;
        }
        TLRPC.WebPage webPage = ga7Var.v;
        return webPage == null || (webPage instanceof TLRPC.TL_webPagePending);
    }

    @Override // nd2
    public final boolean r0(td2 td2Var, TLRPC.PollAnswer pollAnswer) {
        return false;
    }

    @Override // nd2
    public final String t(long j) {
        return null;
    }

    @Override // nd2
    public final boolean u0(td2 td2Var) {
        return false;
    }

    @Override // nd2
    public final int v0() {
        return 0;
    }

    @Override // nd2
    public final boolean x0(long j) {
        return false;
    }

    @Override // nd2
    public final void x1(td2 td2Var, TLRPC.WebPage webPage, String str, boolean z) {
        v11.u(td2Var.getContext(), str);
    }

    @Override // nd2
    public final boolean z1() {
        return false;
    }

    @Override // nd2
    public final void C0(td2 td2Var) {
    }

    @Override // nd2
    public final void C1() {
    }

    @Override // nd2
    public final void F(td2 td2Var) {
    }

    @Override // nd2
    public final void H1(td2 td2Var) {
    }

    @Override // nd2
    public final void I1(td2 td2Var) {
    }

    @Override // nd2
    public final void K0(td2 td2Var) {
    }

    @Override // nd2
    public final void N1(td2 td2Var) {
    }

    @Override // nd2
    public final void O(td2 td2Var) {
    }

    @Override // nd2
    public final void P0(td2 td2Var) {
    }

    @Override // nd2
    public final void Q(td2 td2Var) {
    }

    @Override // nd2
    public final void S(ca7 ca7Var) {
    }

    @Override // nd2
    public final void T0() {
    }

    @Override // nd2
    public final void X(int i) {
    }

    @Override // nd2
    public final void X0(td2 td2Var) {
    }

    @Override // nd2
    public final void b1(td2 td2Var) {
    }

    @Override // nd2
    public final void c0(ca7 ca7Var) {
    }

    @Override // nd2
    public final void d1(td2 td2Var) {
    }

    @Override // nd2
    public final void d2() {
    }

    @Override // nd2
    public final void e2(td2 td2Var) {
    }

    @Override // nd2
    public final void f0(String str) {
    }

    @Override // nd2
    public final void g() {
    }

    @Override // nd2
    public final void i0(td2 td2Var) {
    }

    @Override // nd2
    public final void k(td2 td2Var) {
    }

    @Override // nd2
    public final void k1(td2 td2Var) {
    }

    @Override // nd2
    public final void k2() {
    }

    @Override // nd2
    public final void m2(td2 td2Var) {
    }

    @Override // nd2
    public final void q() {
    }

    @Override // nd2
    public final void q0() {
    }

    @Override // nd2
    public final void q1(z97 z97Var) {
    }

    @Override // nd2
    public final void y1(td2 td2Var) {
    }

    @Override // nd2
    public final void z(td2 td2Var) {
    }

    @Override // nd2
    public final void A0(td2 td2Var, boolean z) {
    }

    @Override // nd2
    public final void B1(td2 td2Var, rr0 rr0Var) {
    }

    @Override // nd2
    public final void I0(td2 td2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override // nd2
    public final void K1(String str, String str2) {
    }

    @Override // nd2
    public final void M1(td2 td2Var, cb8 cb8Var) {
    }

    @Override // nd2
    public final void T(td2 td2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
    }

    @Override // nd2
    public final void U1(td2 td2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    @Override // nd2
    public final void g0(td2 td2Var, int i) {
    }

    @Override // nd2
    public final void k0(td2 td2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override // nd2
    public final void p1(td2 td2Var, boolean z) {
    }

    @Override // nd2
    public final void s0(td2 td2Var, long j) {
    }

    @Override // nd2
    public final void u1(td2 td2Var, int i) {
    }

    @Override // nd2
    public final void E(td2 td2Var, TLRPC.Document document, RectF rectF) {
    }

    @Override // nd2
    public final void G1(td2 td2Var, TLObject tLObject, boolean z) {
    }

    @Override // nd2
    public final void N0(td2 td2Var, float f, float f2) {
    }

    @Override // nd2
    public final void a2(td2 td2Var, float f, float f2) {
    }

    @Override // nd2
    public final void h2(td2 td2Var, boolean z, boolean z2) {
    }

    @Override // nd2
    public final void j1(td2 td2Var, float f, float f2) {
    }

    @Override // nd2
    public final void m0(td2 td2Var, int i, int i2) {
    }

    @Override // nd2
    public final void u(td2 td2Var, float f, float f2) {
    }

    @Override // nd2
    public final void v1(td2 td2Var, boolean z, boolean z2) {
    }

    @Override // nd2
    public final void V(td2 td2Var, TLRPC.User user, float f, float f2) {
    }

    @Override // nd2
    public final void n(td2 td2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
    }

    @Override // nd2
    public final void p0(td2 td2Var, float f, float f2, boolean z) {
    }

    @Override // nd2
    public final void y(td2 td2Var, TLRPC.User user, TLRPC.Document document, String str) {
    }

    @Override // nd2
    public final void G(td2 td2Var, int i, float f, float f2, boolean z) {
    }

    @Override // nd2
    public final void Y0(td2 td2Var, TLRPC.ReactionCount reactionCount, boolean z, float f, float f2) {
    }

    @Override // nd2
    public final void f1(td2 td2Var, ArrayList arrayList, int i, int i2, int i3) {
    }

    @Override // nd2
    public final void T1(td2 td2Var, TLRPC.Chat chat, int i, float f, float f2, boolean z) {
    }

    @Override // nd2
    public final void w1(ca7 ca7Var, String str, String str2, String str3, String str4, int i, int i2) {
    }
}
