// default package

import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.camera.CameraView;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.Components.r;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class yd8 implements e02 {
    public final /* synthetic */ ef8 a;

    public yd8(ef8 ef8Var) {
        this.a = ef8Var;
    }

    @Override // e02
    public final vv1 A() {
        return null;
    }

    @Override // e02
    public final void B0() {
        r rVar = this.a.k2;
        if (rVar != null) {
            rVar.y();
        }
    }

    @Override // e02
    public final void C1() {
        this.a.D0();
    }

    @Override // e02
    public final boolean E0() {
        TLRPC.User X1;
        ef8 ef8Var = this.a;
        return (ef8Var.c1 < 0 || (X1 = lj7.s1(ef8Var.d2).X1(Long.valueOf(ef8Var.c1))) == null || rlc.D(X1) || X1.bot) ? false : true;
    }

    @Override // e02
    public final boolean I() {
        return true;
    }

    @Override // e02
    public final void L0() {
        this.a.B0();
    }

    @Override // e02
    public final void P0() {
        this.a.requestLayout();
    }

    @Override // e02
    public final boolean U0() {
        return false;
    }

    @Override // e02
    public final boolean e() {
        return false;
    }

    @Override // e02
    public final int f() {
        return 0;
    }

    @Override // e02
    public final TLRPC.Peer g() {
        pg6 pg6Var;
        nmb nmbVar = this.a.k0;
        if (nmbVar == null || (pg6Var = nmbVar.B0) == null) {
            return null;
        }
        if (pg6Var.s == null ? false : !r0.messages_enabled) {
            return null;
        }
        return pg6Var.l();
    }

    @Override // e02
    public final void m1() {
        String str;
        ef8 ef8Var = this.a;
        if (ef8Var.f1) {
            ef8Var.S0();
            return;
        }
        if (ef8Var.x2 == null) {
            vm5 vm5Var = new vm5(9, ef8Var.c0, ef8Var.getContext(), false);
            ef8Var.x2 = vm5Var;
            vm5Var.setVisibility(8);
            ef8Var.addView(ef8Var.x2, h3f.d(-2, -2.0f, 51, 10.0f, 0.0f, 10.0f, 0.0f));
        }
        long j = ef8Var.c1;
        int i = ef8Var.d2;
        if (j >= 0) {
            str = rlc.k(lj7.s1(i).X1(Long.valueOf(ef8Var.c1)), true);
        } else {
            TLRPC.Chat M0 = lj7.s1(i).M0(Long.valueOf(-ef8Var.c1));
            str = M0 != null ? M0.title : "";
        }
        ef8Var.x2.setText(bm.V2(hi6.a0(null, null, ef8Var.C1.d1 ? 2131743152 : 2131743075, str)));
        ef8Var.x2.c(ef8Var.C1.getAudioVideoButtonContainer());
    }

    @Override // e02
    public final void p(CharSequence charSequence, boolean z, int i, int i2, long j) {
        ef8 ef8Var = this.a;
        if (ef8Var.h2) {
            bm.g3(new hu(this, j, (byte) 23), 200L);
        } else {
            ef8Var.U(j <= 0);
        }
    }

    @Override // e02
    public final int p0() {
        return this.a.getHeight();
    }

    @Override // e02
    public final TL_stories.StoryItem q0() {
        return this.a.p1.a;
    }

    @Override // e02
    public final void r1(int i, int i2, int i3, long j, long j2, boolean z) {
        ef8 ef8Var = this.a;
        boolean z2 = false;
        if (ef8Var.k2 == null && CameraView.isCameraAllowed()) {
            ef8Var.k2 = new r(ef8Var.getContext(), new ge8(ef8Var), ef8Var.c0, false);
            ef8Var.addView(ef8Var.k2, Math.min(ef8Var.indexOfChild(ef8Var.C1.getRecordCircle()), ef8Var.indexOfChild(ef8Var.C1.D2)), h3f.e(-1, -1, 51));
        }
        r rVar = ef8Var.k2;
        if (rVar != null) {
            if (i == 0) {
                rVar.v();
                return;
            }
            if (i == 1 || i == 3 || i == 4) {
                rVar.u(i, i2, i3, j, j2, z);
                return;
            }
            if (i == 2) {
                z2 = true;
            } else if (i != 5) {
                return;
            }
            rVar.f(z2);
        }
    }

    @Override // e02
    public final TLRPC.TL_channels_sendAsPeers s() {
        pg6 pg6Var;
        ef8 ef8Var = this.a;
        if (!ef8Var.p1.f) {
            return null;
        }
        nmb nmbVar = ef8Var.k0;
        if (nmbVar != null && (pg6Var = nmbVar.B0) != null) {
            if (pg6Var.s == null ? false : !r0.messages_enabled) {
                return null;
            }
        }
        return ef8Var.o3;
    }

    @Override // e02
    public final boolean s0(long j) {
        ef8 ef8Var = this.a;
        df8 df8Var = ef8Var.p1;
        TL_stories.StoryItem storyItem = df8Var.a;
        if (storyItem != null && (storyItem.media instanceof TLRPC.TL_messageMediaVideoStream)) {
            TL_phone.saveDefaultSendAs savedefaultsendas = new TL_phone.saveDefaultSendAs();
            savedefaultsendas.call = ((TLRPC.TL_messageMediaVideoStream) df8Var.a.media).call;
            savedefaultsendas.send_as = lj7.s1(ef8Var.d2).j1(j);
            ConnectionsManager.getInstance(ef8Var.d2).sendRequest(savedefaultsendas, null);
            pg6 pg6Var = ef8Var.k0.B0;
            if (pg6Var != null) {
                TLRPC.Peer y1 = lj7.s1(ef8Var.d2).y1(j);
                TLRPC.GroupCall groupCall = pg6Var.s;
                if (groupCall != null) {
                    groupCall.flags = TLObject.setFlag(groupCall.flags, TLObject.FLAG_21, true);
                    pg6Var.s.default_send_as = y1;
                }
            }
            ef8Var.b0(true);
            ef8Var.C1.F2(true);
            ef8Var.C1.Q(true);
            ef8Var.W0(false);
        }
        return true;
    }

    @Override // e02
    public final void v(float f, int i) {
        r rVar = this.a.k2;
        if (rVar != null) {
            rVar.h(f, i);
        }
    }

    @Override // e02
    public final boolean v0() {
        ey9 ey9Var;
        r rVar = this.a.k2;
        if (rVar == null || (ey9Var = rVar.S) == null) {
            return false;
        }
        int i = ey9Var.a;
        return i == 4 || i == 5 || i == 6;
    }

    @Override // e02
    public final void w0(CharSequence charSequence, boolean z, boolean z2) {
        ef8 ef8Var = this.a;
        if (ef8Var.E2 == null) {
            zd8 zd8Var = new zd8(ef8Var, ef8Var.getContext(), ef8Var.c1, ef8Var.k0.f, ef8Var.c0);
            ef8Var.E2 = zd8Var;
            zd8Var.p(new ae8(ef8Var));
            ef8Var.addView(ef8Var.E2, h3f.e(-1, -1, 83));
        }
        if (ef8Var.E2.getAdapter() != null) {
            ef8Var.E2.setDialogId(ef8Var.c1);
            boolean z3 = ef8Var.p1.f;
            zd8 zd8Var2 = ef8Var.E2;
            if (z3) {
                w77 adapter = zd8Var2.getAdapter();
                if (adapter.k0 == 0 && adapter.v0 == 0 && adapter.u0 == 0 && adapter.F0 == 0) {
                    adapter.x0 = null;
                    adapter.G = null;
                    ArrayList arrayList = adapter.B0;
                    if (arrayList != null) {
                        arrayList.clear();
                    }
                    ArrayList arrayList2 = adapter.S;
                    if (arrayList2 != null) {
                        arrayList2.clear();
                    }
                    adapter.U = null;
                    adapter.V = null;
                    ArrayList arrayList3 = adapter.y;
                    if (arrayList3 != null) {
                        arrayList3.clear();
                    }
                    ArrayList arrayList4 = adapter.J;
                    if (arrayList4 != null) {
                        arrayList4.clear();
                    }
                    ArrayList arrayList5 = adapter.K;
                    if (arrayList5 != null) {
                        arrayList5.clear();
                    }
                    ArrayList arrayList6 = adapter.N;
                    if (arrayList6 != null) {
                        arrayList6.clear();
                    }
                    ArrayList arrayList7 = adapter.O;
                    if (arrayList7 != null) {
                        arrayList7.clear();
                    }
                    adapter.f();
                }
            } else {
                w77 adapter2 = zd8Var2.getAdapter();
                lj7.s1(ef8Var.d2).X1(Long.valueOf(ef8Var.c1));
                TLRPC.Chat M0 = lj7.s1(ef8Var.d2).M0(Long.valueOf(-ef8Var.c1));
                adapter2.getClass();
                adapter2.m0 = M0;
                ef8Var.E2.getAdapter().U(charSequence, ef8Var.C1.getCursorPosition(), null, false, false);
            }
        }
        ef8Var.invalidate();
    }

    @Override // e02
    public final void F() {
    }

    @Override // e02
    public final void L() {
    }

    @Override // e02
    public final void O0() {
    }

    @Override // e02
    public final void S() {
    }

    @Override // e02
    public final void T0(CharSequence charSequence) {
    }

    @Override // e02
    public final void V() {
    }

    @Override // e02
    public final void V0() {
    }

    @Override // e02
    public final void Y0() {
    }

    @Override // e02
    public final void c() {
    }

    @Override // e02
    public final void d() {
    }

    @Override // e02
    public final void h() {
    }

    @Override // e02
    public final void i1() {
    }

    @Override // e02
    public final void j(float f) {
    }

    @Override // e02
    public final void k(boolean z) {
    }

    @Override // e02
    public final void l() {
    }

    @Override // e02
    public final void l1(int i) {
    }

    @Override // e02
    public final void m0(int i) {
    }

    @Override // e02
    public final void o() {
    }

    @Override // e02
    public final void q1(boolean z) {
    }

    @Override // e02
    public final void u1() {
    }

    @Override // e02
    public final void w() {
    }

    @Override // e02
    public final void x1() {
    }

    @Override // e02
    public final void y(boolean z) {
    }

    @Override // e02
    public final void z() {
    }

    @Override // e02
    public final void S0(View view, CharSequence charSequence, boolean z) {
    }
}
