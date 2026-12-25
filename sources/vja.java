// default package

import android.app.Activity;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashMap;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class vja extends j11 implements r28 {
    public final bf4 R1;
    public final d81 S1;
    public final nob T1;
    public final HashMap U1;
    public final int V1;
    public int W1;
    public jtc X1;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public vja(e eVar, long j, int i, s08 s08Var) {
        super(r2, eVar, new i11(r3));
        Activity parentActivity = eVar.getParentActivity();
        i11 i11Var = new i11();
        i11Var.a = false;
        i11Var.c = false;
        i11Var.f = 2;
        i11Var.g = eVar.getResourceProvider();
        this.U1 = new HashMap();
        this.V1 = i;
        nob z = cq7.w1(eVar.getCurrentAccount()).S1().z(1, -1, j, true);
        this.T1 = z;
        z.p(30, false);
        this.D1 = cn.M(12.0f);
        E();
        P0();
        FrameLayout frameLayout = new FrameLayout(getContext());
        f8c.h(d7c.b5, this.K0, frameLayout);
        int i2 = this.v0;
        frameLayout.setPadding(i2, 0, i2, 0);
        this.b.addView(frameLayout, eff.d(-1, -2.0f, 87, 0.0f, 0.0f, 0.0f, 0.0f));
        View view = new View(getContext());
        f8c.h(d7c.X6, this.K0, view);
        frameLayout.addView(view, eff.a(-1.0f, 1.0f / cn.p, 55));
        d81 d81Var = new d81(this.K0, getContext(), true);
        this.S1 = d81Var;
        d81Var.i(uo6.M0(2131744251, null), false, true);
        d81Var.setEnabled(false);
        d81Var.setOnClickListener(new t59(this, s08Var, (byte) 12));
        frameLayout.addView(d81Var, eff.d(-1, 48.0f, v28.D1, 10.0f, (1.0f / cn.p) + 10.0f, 10.0f, 10.0f));
        getContext();
        bf4 bf4Var = new bf4(i, false);
        this.R1 = bf4Var;
        bf4Var.O = new vt0(this, (byte) 17);
        un9 un9Var = this.m1;
        int i3 = this.v0;
        un9Var.setPadding(i3, 0, i3, 0);
        this.m1.setSelectorType(9);
        this.m1.setSelectorDrawableColor(0);
        this.m1.setLayoutManager(bf4Var);
        this.m1.setOnItemClickListener(new nf9(this, (byte) 8));
        this.m1.setOnItemLongClickListener(new zj9(this, (byte) 29));
        this.m1.setOnScrollListener(new wj7(this, (byte) 22));
        this.X1.O(true);
    }

    @Override // j11
    public final tn9 C0(un9 un9Var) {
        jtc jtcVar = new jtc(un9Var, getContext(), this.a, 0, false, new my8(this, (byte) 21), this.K0);
        this.X1 = jtcVar;
        jtcVar.r = false;
        return jtcVar;
    }

    @Override // j11
    public final CharSequence F0() {
        return uo6.M0(2131744251, null);
    }

    public final void U0() {
        bf4 bf4Var = this.R1;
        int K0 = bf4Var.K0();
        int abs = K0 == -1 ? 0 : Math.abs(bf4Var.M0() - K0) + 1;
        nob nobVar = this.T1;
        if (nobVar != null) {
            int i = K0 + abs;
            int i2 = nobVar.i();
            int i3 = this.V1;
            if (i > i2 - i3) {
                nobVar.p(Math.min(100, Math.max(1, i3 / 2) * i3 * i3), false);
            }
        }
    }

    public final boolean V0(int i, View view) {
        yrc G;
        jtc jtcVar = this.X1;
        if (jtcVar == null || i == 0 || (G = jtcVar.G(i - 1)) == null) {
            return false;
        }
        Object obj = G.H;
        if (obj instanceof qh7) {
            qh7 qh7Var = (qh7) obj;
            int i1 = qh7Var.i1();
            Integer valueOf = Integer.valueOf(i1);
            HashMap hashMap = this.U1;
            if (hashMap.containsKey(valueOf)) {
                hashMap.remove(Integer.valueOf(i1));
                G.e = false;
                ((d1b) view).j(false, true);
            } else {
                hashMap.put(Integer.valueOf(i1), qh7Var.l);
                G.e = true;
                ((d1b) view).j(true, true);
            }
            boolean z = !hashMap.isEmpty();
            d81 d81Var = this.S1;
            d81Var.setEnabled(z);
            d81Var.c(hashMap.size(), true);
        }
        return true;
    }

    @Override // r28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == v28.G5 && ((nob) objArr[0]) == this.T1) {
            this.X1.O(false);
            U0();
        }
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.W1 = this.T1.o();
        v28.f(this.a).b(this, v28.G5);
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.T1.z(this.W1);
        v28.f(this.a).n(this, v28.G5);
    }
}
