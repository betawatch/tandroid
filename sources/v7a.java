// default package

import android.app.Activity;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashMap;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class v7a extends mz0 implements as7 {
    public final s94 O1;
    public final b61 P1;
    public final qbb Q1;
    public final HashMap R1;
    public final int S1;
    public int T1;
    public lfc U1;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public v7a(e eVar, long j, int i, ky7 ky7Var) {
        super(r2, eVar, new lz0(r3));
        Activity parentActivity = eVar.getParentActivity();
        lz0 lz0Var = new lz0();
        lz0Var.a = false;
        lz0Var.c = false;
        lz0Var.f = 2;
        lz0Var.g = eVar.getResourceProvider();
        this.R1 = new HashMap();
        this.S1 = i;
        qbb z = ah7.s1(eVar.getCurrentAccount()).O1().z(1, -1, j, true);
        this.Q1 = z;
        z.p(30, false);
        this.A1 = pl.M(12.0f);
        F();
        O0();
        FrameLayout frameLayout = new FrameLayout(getContext());
        uub.h(wtb.h5, this.H0, frameLayout);
        int i2 = this.s0;
        frameLayout.setPadding(i2, 0, i2, 0);
        this.b.addView(frameLayout, sye.d(-1, -2.0f, 87, 0.0f, 0.0f, 0.0f, 0.0f));
        View view = new View(getContext());
        uub.h(wtb.d7, this.H0, view);
        frameLayout.addView(view, sye.a(-1.0f, 1.0f / pl.p, 55));
        b61 b61Var = new b61(this.H0, getContext(), true);
        this.P1 = b61Var;
        b61Var.i(qf6.M0(2131744438, null), false, true);
        b61Var.setEnabled(false);
        b61Var.setOnClickListener(new w29(this, ky7Var, (byte) 10));
        frameLayout.addView(b61Var, sye.d(-1, 48.0f, es7.D1, 10.0f, (1.0f / pl.p) + 10.0f, 10.0f, 10.0f));
        getContext();
        s94 s94Var = new s94(i, false);
        this.O1 = s94Var;
        s94Var.O = new bs1(this, (byte) 16);
        mc9 mc9Var = this.j1;
        int i3 = this.s0;
        mc9Var.setPadding(i3, 0, i3, 0);
        this.j1.setSelectorType(9);
        this.j1.setSelectorDrawableColor(0);
        this.j1.setLayoutManager(s94Var);
        this.j1.setOnItemClickListener(new d99(this, (byte) 6));
        this.j1.setOnItemLongClickListener(new jk9(this, (byte) 24));
        this.j1.setOnScrollListener(new mu7(this, (byte) 19));
        this.U1.O(true);
    }

    @Override // mz0
    public final lc9 B0(mc9 mc9Var) {
        lfc lfcVar = new lfc(mc9Var, getContext(), this.a, 0, false, new rn8(this, (byte) 20), this.H0);
        this.U1 = lfcVar;
        lfcVar.r = false;
        return lfcVar;
    }

    @Override // mz0
    public final CharSequence E0() {
        return qf6.M0(2131744438, null);
    }

    public final void T0() {
        s94 s94Var = this.O1;
        int K0 = s94Var.K0();
        int abs = K0 == -1 ? 0 : Math.abs(s94Var.M0() - K0) + 1;
        qbb qbbVar = this.Q1;
        if (qbbVar != null) {
            int i = K0 + abs;
            int i2 = qbbVar.i();
            int i3 = this.S1;
            if (i > i2 - i3) {
                qbbVar.p(Math.min(100, Math.max(1, i3 / 2) * i3 * i3), false);
            }
        }
    }

    public final boolean U0(int i, View view) {
        cec G;
        lfc lfcVar = this.U1;
        if (lfcVar == null || i == 0 || (G = lfcVar.G(i - 1)) == null) {
            return false;
        }
        Object obj = G.H;
        if (obj instanceof u87) {
            u87 u87Var = (u87) obj;
            int f1 = u87Var.f1();
            Integer valueOf = Integer.valueOf(f1);
            HashMap hashMap = this.R1;
            if (hashMap.containsKey(valueOf)) {
                hashMap.remove(Integer.valueOf(f1));
                G.e = false;
                ((yoa) view).i(false, true);
            } else {
                hashMap.put(Integer.valueOf(f1), u87Var.l);
                G.e = true;
                ((yoa) view).i(true, true);
            }
            boolean z = !hashMap.isEmpty();
            b61 b61Var = this.P1;
            b61Var.setEnabled(z);
            b61Var.c(hashMap.size(), true);
        }
        return true;
    }

    @Override // as7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == es7.A5 && ((qbb) objArr[0]) == this.Q1) {
            this.U1.O(false);
            T0();
        }
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.T1 = this.Q1.o();
        es7.f(this.a).b(this, es7.A5);
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.Q1.z(this.T1);
        es7.f(this.a).n(this, es7.A5);
    }
}
