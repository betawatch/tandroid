// default package

import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class z20 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ d40 b;
    public final /* synthetic */ n57 c;
    public final /* synthetic */ uv5 d;

    public /* synthetic */ z20(d40 d40Var, uv5 uv5Var, n57 n57Var, byte b) {
        this.a = b;
        this.b = d40Var;
        this.d = uv5Var;
        this.c = n57Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ArrayList u;
        rsb rsbVar;
        byte b = this.a;
        uv5 uv5Var = this.d;
        n57 n57Var = this.c;
        d40 d40Var = this.b;
        switch (b) {
            case 0:
                d40Var.H0(n57Var, true, new y20(d40Var, uv5Var, (byte) 4), false);
                break;
            case 1:
                long e = yhf.h(d40Var.a).e();
                int i = yhf.w0;
                int i2 = d40Var.a;
                if (i != i2) {
                    d40Var.y2.P0(i2);
                }
                if (n57Var.j1() < 0) {
                    if (n57Var.I0() instanceof rsb) {
                        rsbVar = (rsb) n57Var.I0();
                        u = null;
                    }
                    uv5Var.v();
                    sr2.u(null, 2131753863, new d41((FrameLayout) d40Var.b, d40Var.K0), R.raw.saved_messages, 36);
                    break;
                } else {
                    u = tm6.u(n57Var);
                    rsbVar = null;
                }
                int i3 = d40Var.a;
                if (u != null) {
                    u6a.B(i3).p0(u, e, false, false, true, 0, 0, null, -1, 0L, 0L, null);
                } else {
                    u6a B = u6a.B(i3);
                    s6a c = s6a.c(rsbVar, null, n57Var.k.attachPath, e, null, null, null, null, null, true, 0, 0, 0, d40Var.o2, false);
                    e = e;
                    B.q0(c);
                }
                e R = LaunchActivity.R();
                if (R != null) {
                    d41.b0(R).Q(R.raw.forward, 36, e == yhf.h(d40Var.a).e() ? md6.M0(2131750378, null) : e > 0 ? md6.a0(null, null, 2131750377, pth.s(e)) : md6.a0(null, null, 2131750382, pth.s(e))).j();
                }
                uv5Var.v();
                sr2.u(null, 2131753863, new d41((FrameLayout) d40Var.b, d40Var.K0), R.raw.saved_messages, 36);
            case 2:
                d40Var.G0(n57Var);
                uv5Var.v();
                break;
            case 3:
                uv5Var.v();
                d40Var.C0(n57Var);
                break;
            case 4:
                uv5Var.v();
                d40Var.L0(n57Var);
                break;
            case 5:
                d40Var.H0(n57Var, false, new z20(d40Var, n57Var, uv5Var, (byte) 8), false);
                break;
            case 6:
                uv5Var.v();
                d40Var.C0(n57Var);
                break;
            case 7:
                uv5Var.v();
                d40Var.L0(n57Var);
                break;
            default:
                md7 md7Var = d40Var.o2;
                dsb a = md7Var.a();
                md7Var.c.remove(n57Var);
                if (md7Var.a() != a) {
                    md7Var.e();
                }
                d40Var.p2.remove(n57Var);
                d40Var.s1.f();
                uv5Var.v();
                d40Var.K0(false);
                sr2.u(null, 2131753865, new d41((FrameLayout) d40Var.b, d40Var.K0), R.raw.ic_delete, 36);
                break;
        }
    }

    public /* synthetic */ z20(d40 d40Var, n57 n57Var, uv5 uv5Var, byte b) {
        this.a = b;
        this.b = d40Var;
        this.c = n57Var;
        this.d = uv5Var;
    }
}
