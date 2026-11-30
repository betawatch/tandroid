// default package

import android.app.Activity;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashMap;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class v4a extends oy0 implements ap7 {
    public final z74 S1;
    public final d51 T1;
    public final l8b U1;
    public final HashMap V1;
    public final int W1;
    public int X1;
    public ccc Y1;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public v4a(e eVar, long j, int i, iv7 iv7Var) {
        super(r2, eVar, new ny0(r3));
        Activity parentActivity = eVar.getParentActivity();
        ny0 ny0Var = new ny0();
        ny0Var.a = false;
        ny0Var.c = false;
        ny0Var.f = 2;
        ny0Var.g = eVar.getResourceProvider();
        this.V1 = new HashMap();
        this.W1 = i;
        l8b z = ce7.s1(eVar.getCurrentAccount()).O1().z(1, -1, j, true);
        this.U1 = z;
        z.p(30, false);
        this.E1 = gl.M(12.0f);
        J();
        U0();
        FrameLayout frameLayout = new FrameLayout(getContext());
        nrb.h(pqb.h5, this.J0, frameLayout);
        int i2 = this.u0;
        frameLayout.setPadding(i2, 0, i2, 0);
        this.b.addView(frameLayout, que.d(-1, -2.0f, 87, 0.0f, 0.0f, 0.0f, 0.0f));
        View view = new View(getContext());
        nrb.h(pqb.d7, this.J0, view);
        frameLayout.addView(view, que.a(-1.0f, 1.0f / gl.p, 55));
        d51 d51Var = new d51(this.J0, getContext(), true);
        this.T1 = d51Var;
        d51Var.i(sc6.M0(2131744447, null), false, true);
        d51Var.setEnabled(false);
        d51Var.setOnClickListener(new sz8(this, iv7Var, (byte) 10));
        frameLayout.addView(d51Var, que.d(-1, 48.0f, ep7.D1, 10.0f, (1.0f / gl.p) + 10.0f, 10.0f, 10.0f));
        getContext();
        z74 z74Var = new z74(i, false);
        this.S1 = z74Var;
        z74Var.O = new cr1(this, (byte) 16);
        l99 l99Var = this.n1;
        int i3 = this.u0;
        l99Var.setPadding(i3, 0, i3, 0);
        this.n1.setSelectorType(9);
        this.n1.setSelectorDrawableColor(0);
        this.n1.setLayoutManager(z74Var);
        this.n1.setOnItemClickListener(new b69(this, (byte) 6));
        this.n1.setOnItemLongClickListener(new ud9(this, (byte) 25));
        this.n1.setOnScrollListener(new cb8(this, (byte) 18));
        this.Y1.O(true);
    }

    @Override // oy0
    public final k99 H0(l99 l99Var) {
        ccc cccVar = new ccc(l99Var, getContext(), this.a, 0, false, new jl8(this, (byte) 19), this.J0);
        this.Y1 = cccVar;
        cccVar.r = false;
        return cccVar;
    }

    @Override // oy0
    public final CharSequence K0() {
        return sc6.M0(2131744447, null);
    }

    public final void Z0() {
        z74 z74Var = this.S1;
        int K0 = z74Var.K0();
        int abs = K0 == -1 ? 0 : Math.abs(z74Var.M0() - K0) + 1;
        l8b l8bVar = this.U1;
        if (l8bVar != null) {
            int i = K0 + abs;
            int i2 = l8bVar.i();
            int i3 = this.W1;
            if (i > i2 - i3) {
                l8bVar.p(Math.min(100, Math.max(1, i3 / 2) * i3 * i3), false);
            }
        }
    }

    public final boolean a1(int i, View view) {
        tac G;
        ccc cccVar = this.Y1;
        if (cccVar == null || i == 0 || (G = cccVar.G(i - 1)) == null) {
            return false;
        }
        Object obj = G.H;
        if (obj instanceof y57) {
            y57 y57Var = (y57) obj;
            int e1 = y57Var.e1();
            Integer valueOf = Integer.valueOf(e1);
            HashMap hashMap = this.V1;
            if (hashMap.containsKey(valueOf)) {
                hashMap.remove(Integer.valueOf(e1));
                G.e = false;
                ((vla) view).i(false, true);
            } else {
                hashMap.put(Integer.valueOf(e1), y57Var.l);
                G.e = true;
                ((vla) view).i(true, true);
            }
            boolean z = !hashMap.isEmpty();
            d51 d51Var = this.T1;
            d51Var.setEnabled(z);
            d51Var.c(hashMap.size(), true);
        }
        return true;
    }

    @Override // ap7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ep7.A5 && ((l8b) objArr[0]) == this.U1) {
            this.Y1.O(false);
            Z0();
        }
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.X1 = this.U1.o();
        ep7.f(this.a).b(this, ep7.A5);
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.U1.z(this.X1);
        ep7.f(this.a).n(this, ep7.A5);
    }
}
