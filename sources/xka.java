// default package

import android.app.Activity;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashMap;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class xka extends k11 implements f38 {
    public final df4 R1;
    public final f81 S1;
    public final mpb T1;
    public final HashMap U1;
    public final int V1;
    public int W1;
    public suc X1;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public xka(e eVar, long j, int i, g18 g18Var) {
        super(r2, eVar, new j11(r3));
        Activity parentActivity = eVar.getParentActivity();
        j11 j11Var = new j11();
        j11Var.a = false;
        j11Var.c = false;
        j11Var.f = 2;
        j11Var.g = eVar.getResourceProvider();
        this.U1 = new HashMap();
        this.V1 = i;
        mpb z = pq7.v1(eVar.getCurrentAccount()).R1().z(1, -1, j, true);
        this.T1 = z;
        z.p(30, false);
        this.D1 = cn.M(12.0f);
        E();
        P0();
        FrameLayout frameLayout = new FrameLayout(getContext());
        n9c.h(l8c.b5, this.K0, frameLayout);
        int i2 = this.v0;
        frameLayout.setPadding(i2, 0, i2, 0);
        this.b.addView(frameLayout, mgf.d(-1, -2.0f, 87, 0.0f, 0.0f, 0.0f, 0.0f));
        View view = new View(getContext());
        n9c.h(l8c.X6, this.K0, view);
        frameLayout.addView(view, mgf.a(-1.0f, 1.0f / cn.p, 55));
        f81 f81Var = new f81(this.K0, getContext(), true);
        this.S1 = f81Var;
        f81Var.i(xo6.M0(2131744248, null), false, true);
        f81Var.setEnabled(false);
        f81Var.setOnClickListener(new s69(this, g18Var, (byte) 12));
        frameLayout.addView(f81Var, mgf.d(-1, 48.0f, j38.D1, 10.0f, (1.0f / cn.p) + 10.0f, 10.0f, 10.0f));
        getContext();
        df4 df4Var = new df4(i, false);
        this.R1 = df4Var;
        df4Var.O = new wt0(this, (byte) 17);
        uo9 uo9Var = this.m1;
        int i3 = this.v0;
        uo9Var.setPadding(i3, 0, i3, 0);
        this.m1.setSelectorType(9);
        this.m1.setSelectorDrawableColor(0);
        this.m1.setLayoutManager(df4Var);
        this.m1.setOnItemClickListener(new ng9(this, (byte) 8));
        this.m1.setOnItemLongClickListener(new wka(this, (byte) 0));
        this.m1.setOnScrollListener(new lk7(this, (byte) 22));
        this.X1.O(true);
    }

    @Override // k11
    public final to9 C0(uo9 uo9Var) {
        suc sucVar = new suc(uo9Var, getContext(), this.a, 0, false, new mz8(this, (byte) 21), this.K0);
        this.X1 = sucVar;
        sucVar.r = false;
        return sucVar;
    }

    @Override // k11
    public final CharSequence F0() {
        return xo6.M0(2131744248, null);
    }

    public final void U0() {
        df4 df4Var = this.R1;
        int K0 = df4Var.K0();
        int abs = K0 == -1 ? 0 : Math.abs(df4Var.M0() - K0) + 1;
        mpb mpbVar = this.T1;
        if (mpbVar != null) {
            int i = K0 + abs;
            int i2 = mpbVar.i();
            int i3 = this.V1;
            if (i > i2 - i3) {
                mpbVar.p(Math.min(100, Math.max(1, i3 / 2) * i3 * i3), false);
            }
        }
    }

    public final boolean V0(int i, View view) {
        htc G;
        suc sucVar = this.X1;
        if (sucVar == null || i == 0 || (G = sucVar.G(i - 1)) == null) {
            return false;
        }
        Object obj = G.H;
        if (obj instanceof fi7) {
            fi7 fi7Var = (fi7) obj;
            int i1 = fi7Var.i1();
            Integer valueOf = Integer.valueOf(i1);
            HashMap hashMap = this.U1;
            if (hashMap.containsKey(valueOf)) {
                hashMap.remove(Integer.valueOf(i1));
                G.e = false;
                ((d2b) view).j(false, true);
            } else {
                hashMap.put(Integer.valueOf(i1), fi7Var.l);
                G.e = true;
                ((d2b) view).j(true, true);
            }
            boolean z = !hashMap.isEmpty();
            f81 f81Var = this.S1;
            f81Var.setEnabled(z);
            f81Var.c(hashMap.size(), true);
        }
        return true;
    }

    @Override // f38
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == j38.G5 && ((mpb) objArr[0]) == this.T1) {
            this.X1.O(false);
            U0();
        }
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.W1 = this.T1.o();
        j38.f(this.a).b(this, j38.G5);
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.T1.z(this.W1);
        j38.f(this.a).n(this, j38.G5);
    }
}
