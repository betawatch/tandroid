// default package

import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.camera.CameraView;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.Components.s;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class wd8 implements yz1 {
    public final /* synthetic */ bf8 a;

    public wd8(bf8 bf8Var) {
        this.a = bf8Var;
    }

    @Override // yz1
    public final void B0() {
        this.a.requestLayout();
    }

    @Override // yz1
    public final pv1 D() {
        return null;
    }

    @Override // yz1
    public final boolean I0() {
        return false;
    }

    @Override // yz1
    public final boolean M() {
        return true;
    }

    @Override // yz1
    public final void Q0() {
        String str;
        bf8 bf8Var = this.a;
        if (bf8Var.i1) {
            bf8Var.S0();
            return;
        }
        if (bf8Var.A2 == null) {
            zm5 zm5Var = new zm5(9, bf8Var.f0, bf8Var.getContext(), false);
            bf8Var.A2 = zm5Var;
            zm5Var.setVisibility(8);
            bf8Var.addView(bf8Var.A2, nqh.d(-2, -2.0f, 51, 10.0f, 0.0f, 10.0f, 0.0f));
        }
        long j = bf8Var.f1;
        int i = bf8Var.g2;
        if (j >= 0) {
            str = n6f.k(gj7.w1(i).b2(Long.valueOf(bf8Var.f1)), true);
        } else {
            tub O0 = gj7.w1(i).O0(Long.valueOf(-bf8Var.f1));
            str = O0 != null ? O0.title : "";
        }
        bf8Var.A2.setText(nm.X2(ki6.a0(null, null, bf8Var.F1.g1 ? 2131743043 : 2131742966, str)));
        bf8Var.A2.c(bf8Var.F1.getAudioVideoButtonContainer());
    }

    @Override // yz1
    public final boolean d() {
        return false;
    }

    @Override // yz1
    public final int f() {
        return 0;
    }

    @Override // yz1
    public final cic g() {
        sg6 sg6Var;
        qkb qkbVar = this.a.n0;
        if (qkbVar == null || (sg6Var = qkbVar.E0) == null) {
            return null;
        }
        if (sg6Var.s == null ? false : !r0.messages_enabled) {
            return null;
        }
        return sg6Var.l();
    }

    @Override // yz1
    public final int g0() {
        return this.a.getHeight();
    }

    @Override // yz1
    public final void h1(int i, int i2, int i3, long j, long j2, boolean z) {
        bf8 bf8Var = this.a;
        boolean z2 = false;
        if (bf8Var.n2 == null && CameraView.isCameraAllowed()) {
            bf8Var.n2 = new s(bf8Var.getContext(), new ee8(bf8Var), bf8Var.f0, false);
            bf8Var.addView(bf8Var.n2, Math.min(bf8Var.indexOfChild(bf8Var.F1.getRecordCircle()), bf8Var.indexOfChild(bf8Var.F1.G2)), nqh.e(-1, -1, 51));
        }
        s sVar = bf8Var.n2;
        if (sVar != null) {
            if (i == 0) {
                sVar.O();
                return;
            }
            if (i == 1 || i == 3 || i == 4) {
                sVar.K(i, i2, i3, j, j2, z);
                return;
            }
            if (i == 2) {
                z2 = true;
            } else if (i != 5) {
                return;
            }
            sVar.l(z2);
        }
    }

    @Override // yz1
    public final TL_stories.StoryItem j0() {
        return this.a.s1.a;
    }

    @Override // yz1
    public final boolean l0(long j) {
        bf8 bf8Var = this.a;
        af8 af8Var = bf8Var.s1;
        TL_stories.StoryItem storyItem = af8Var.a;
        if (storyItem != null && (storyItem.media instanceof TLRPC.TL_messageMediaVideoStream)) {
            q8e q8eVar = new q8e();
            q8eVar.call = ((TLRPC.TL_messageMediaVideoStream) af8Var.a.media).call;
            q8eVar.send_as = gj7.w1(bf8Var.g2).n1(j);
            ConnectionsManager.getInstance(bf8Var.g2).sendRequest(q8eVar, null);
            sg6 sg6Var = bf8Var.n0.E0;
            if (sg6Var != null) {
                cic C1 = gj7.w1(bf8Var.g2).C1(j);
                a1c a1cVar = sg6Var.s;
                if (a1cVar != null) {
                    a1cVar.flags = TLObject.setFlag(a1cVar.flags, TLObject.FLAG_21, true);
                    sg6Var.s.default_send_as = C1;
                }
            }
            bf8Var.b0(true);
            bf8Var.F1.O2(true);
            bf8Var.F1.Q(true);
            bf8Var.W0(false);
        }
        return true;
    }

    @Override // yz1
    public final void o(CharSequence charSequence, boolean z, int i, int i2, long j) {
        bf8 bf8Var = this.a;
        if (bf8Var.k2) {
            nm.i3(new tu(this, j, (byte) 23), 200L);
        } else {
            bf8Var.U(j <= 0);
        }
    }

    @Override // yz1
    public final boolean o0() {
        s sVar = this.a.n2;
        return sVar != null && sVar.z();
    }

    @Override // yz1
    public final void p0(CharSequence charSequence, boolean z, boolean z2) {
        bf8 bf8Var = this.a;
        if (bf8Var.H2 == null) {
            xd8 xd8Var = new xd8(bf8Var, bf8Var.getContext(), bf8Var.f1, bf8Var.n0.f, bf8Var.f0);
            bf8Var.H2 = xd8Var;
            xd8Var.p(new yd8(bf8Var));
            bf8Var.addView(bf8Var.H2, nqh.e(-1, -1, 83));
        }
        if (bf8Var.H2.getAdapter() != null) {
            bf8Var.H2.setDialogId(bf8Var.f1);
            boolean z3 = bf8Var.s1.f;
            xd8 xd8Var2 = bf8Var.H2;
            if (z3) {
                x77 adapter = xd8Var2.getAdapter();
                if (adapter.n0 == 0 && adapter.y0 == 0 && adapter.x0 == 0 && adapter.I0 == 0) {
                    adapter.A0 = null;
                    adapter.J = null;
                    ArrayList arrayList = adapter.E0;
                    if (arrayList != null) {
                        arrayList.clear();
                    }
                    ArrayList arrayList2 = adapter.V;
                    if (arrayList2 != null) {
                        arrayList2.clear();
                    }
                    adapter.X = null;
                    adapter.Y = null;
                    ArrayList arrayList3 = adapter.y;
                    if (arrayList3 != null) {
                        arrayList3.clear();
                    }
                    ArrayList arrayList4 = adapter.M;
                    if (arrayList4 != null) {
                        arrayList4.clear();
                    }
                    ArrayList arrayList5 = adapter.N;
                    if (arrayList5 != null) {
                        arrayList5.clear();
                    }
                    ArrayList arrayList6 = adapter.Q;
                    if (arrayList6 != null) {
                        arrayList6.clear();
                    }
                    ArrayList arrayList7 = adapter.R;
                    if (arrayList7 != null) {
                        arrayList7.clear();
                    }
                    adapter.f();
                }
            } else {
                x77 adapter2 = xd8Var2.getAdapter();
                gj7.w1(bf8Var.g2).b2(Long.valueOf(bf8Var.f1));
                tub O0 = gj7.w1(bf8Var.g2).O0(Long.valueOf(-bf8Var.f1));
                adapter2.getClass();
                adapter2.p0 = O0;
                bf8Var.H2.getAdapter().U(charSequence, bf8Var.F1.getCursorPosition(), null, false, false);
            }
        }
        bf8Var.invalidate();
    }

    @Override // yz1
    public final o6d q() {
        sg6 sg6Var;
        bf8 bf8Var = this.a;
        if (!bf8Var.s1.f) {
            return null;
        }
        qkb qkbVar = bf8Var.n0;
        if (qkbVar != null && (sg6Var = qkbVar.E0) != null) {
            if (sg6Var.s == null ? false : !r0.messages_enabled) {
                return null;
            }
        }
        return bf8Var.r3;
    }

    @Override // yz1
    public final void q0() {
        s sVar = this.a.n2;
        if (sVar != null) {
            sVar.Z();
        }
    }

    @Override // yz1
    public final boolean u0() {
        qzc b2;
        bf8 bf8Var = this.a;
        return (bf8Var.f1 < 0 || (b2 = gj7.w1(bf8Var.g2).b2(Long.valueOf(bf8Var.f1))) == null || n6f.D(b2) || b2.bot) ? false : true;
    }

    @Override // yz1
    public final void u1() {
        this.a.D0();
    }

    @Override // yz1
    public final void v(float f, int i) {
        s sVar = this.a.n2;
        if (sVar != null) {
            sVar.n(f, i);
        }
    }

    @Override // yz1
    public final void z0() {
        this.a.B0();
    }

    @Override // yz1
    public final void A0() {
    }

    @Override // yz1
    public final void B() {
    }

    @Override // yz1
    public final void G() {
    }

    @Override // yz1
    public final void J0() {
    }

    @Override // yz1
    public final void K0() {
    }

    @Override // yz1
    public final void N0() {
    }

    @Override // yz1
    public final void S() {
    }

    @Override // yz1
    public final void U() {
    }

    @Override // yz1
    public final void V() {
    }

    @Override // yz1
    public final void a() {
    }

    @Override // yz1
    public final void b() {
    }

    @Override // yz1
    public final void h() {
    }

    @Override // yz1
    public final void l() {
    }

    @Override // yz1
    public final void l1() {
    }

    @Override // yz1
    public final void m() {
    }

    @Override // yz1
    public final void r1() {
    }

    @Override // yz1
    public final void x() {
    }

    @Override // yz1
    public final void F0(CharSequence charSequence) {
    }

    @Override // yz1
    public final void O0(int i) {
    }

    @Override // yz1
    public final void R0(boolean z) {
    }

    @Override // yz1
    public final void a0(int i) {
    }

    @Override // yz1
    public final void i(float f) {
    }

    @Override // yz1
    public final void k(boolean z) {
    }

    @Override // yz1
    public final void y(boolean z) {
    }

    @Override // yz1
    public final void D0(View view, CharSequence charSequence, boolean z) {
    }
}
