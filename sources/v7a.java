// default package

import android.app.Activity;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashMap;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class v7a extends lz0 implements as7 {
    public final r94 O1;
    public final a61 P1;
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
        super(r2, eVar, new kz0(r3));
        Activity parentActivity = eVar.getParentActivity();
        kz0 kz0Var = new kz0();
        kz0Var.a = false;
        kz0Var.c = false;
        kz0Var.f = 2;
        kz0Var.g = eVar.getResourceProvider();
        this.R1 = new HashMap();
        this.S1 = i;
        qbb z = zg7.s1(eVar.getCurrentAccount()).O1().z(1, -1, j, true);
        this.Q1 = z;
        z.p(30, false);
        this.A1 = ol.M(12.0f);
        F();
        O0();
        FrameLayout frameLayout = new FrameLayout(getContext());
        vub.h(xtb.h5, this.H0, frameLayout);
        int i2 = this.s0;
        frameLayout.setPadding(i2, 0, i2, 0);
        this.b.addView(frameLayout, tye.d(-1, -2.0f, 87, 0.0f, 0.0f, 0.0f, 0.0f));
        View view = new View(getContext());
        vub.h(xtb.d7, this.H0, view);
        frameLayout.addView(view, tye.a(-1.0f, 1.0f / ol.p, 55));
        a61 a61Var = new a61(this.H0, getContext(), true);
        this.P1 = a61Var;
        a61Var.i(pf6.M0(2131744441, null), false, true);
        a61Var.setEnabled(false);
        a61Var.setOnClickListener(new w29(this, ky7Var, (byte) 10));
        frameLayout.addView(a61Var, tye.d(-1, 48.0f, es7.D1, 10.0f, (1.0f / ol.p) + 10.0f, 10.0f, 10.0f));
        getContext();
        r94 r94Var = new r94(i, false);
        this.O1 = r94Var;
        r94Var.O = new as1(this, (byte) 16);
        mc9 mc9Var = this.j1;
        int i3 = this.s0;
        mc9Var.setPadding(i3, 0, i3, 0);
        this.j1.setSelectorType(9);
        this.j1.setSelectorDrawableColor(0);
        this.j1.setLayoutManager(r94Var);
        this.j1.setOnItemClickListener(new d99(this, (byte) 6));
        this.j1.setOnItemLongClickListener(new jk9(this, (byte) 24));
        this.j1.setOnScrollListener(new mu7(this, (byte) 19));
        this.U1.O(true);
    }

    @Override // lz0
    public final lc9 B0(mc9 mc9Var) {
        lfc lfcVar = new lfc(mc9Var, getContext(), this.a, 0, false, new rn8(this, (byte) 20), this.H0);
        this.U1 = lfcVar;
        lfcVar.r = false;
        return lfcVar;
    }

    @Override // lz0
    public final CharSequence E0() {
        return pf6.M0(2131744441, null);
    }

    public final void T0() {
        r94 r94Var = this.O1;
        int K0 = r94Var.K0();
        int abs = K0 == -1 ? 0 : Math.abs(r94Var.M0() - K0) + 1;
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
        if (obj instanceof t87) {
            t87 t87Var = (t87) obj;
            int e1 = t87Var.e1();
            Integer valueOf = Integer.valueOf(e1);
            HashMap hashMap = this.R1;
            if (hashMap.containsKey(valueOf)) {
                hashMap.remove(Integer.valueOf(e1));
                G.e = false;
                ((yoa) view).i(false, true);
            } else {
                hashMap.put(Integer.valueOf(e1), t87Var.l);
                G.e = true;
                ((yoa) view).i(true, true);
            }
            boolean z = !hashMap.isEmpty();
            a61 a61Var = this.P1;
            a61Var.setEnabled(z);
            a61Var.c(hashMap.size(), true);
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
