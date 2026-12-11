// default package

import android.text.TextUtils;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class yj4 extends pf9 {
    public final /* synthetic */ kk4 a;

    public yj4(kk4 kk4Var) {
        this.a = kk4Var;
    }

    @Override // pf9
    public final void a(RecyclerView recyclerView, int i) {
        if (i == 1) {
            am.w1(this.a.L.getCurrentFocus());
        }
    }

    @Override // pf9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        kk4 kk4Var = this.a;
        bk4 bk4Var = kk4Var.n0;
        pa6 pa6Var = kk4Var.k0;
        on0 on0Var = kk4Var.a;
        fy3 fy3Var = kk4Var.o0;
        if (recyclerView.getAdapter() == null || kk4Var.d == null) {
            return;
        }
        int K0 = pa6Var.K0();
        int M0 = pa6Var.M0();
        int abs = Math.abs(M0 - K0) + 1;
        int b = recyclerView.getAdapter().b();
        if (!kk4Var.N && abs > 0 && M0 >= b - 10 && !kk4Var.O) {
            am.f3(new fy3(this, (byte) 27));
        }
        if (kk4Var.d != kk4Var.V) {
            View pinnedHeader = kk4Var.b.getPinnedHeader();
            if (pinnedHeader instanceof ab5) {
                ab5 ab5Var = (ab5) pinnedHeader;
                CharSequence text = ab5Var.getText();
                if (!TextUtils.isEmpty(text) && ab5Var.getAlpha() > 0.0f) {
                    String charSequence = text.toString();
                    if (!TextUtils.equals(bk4Var.c, charSequence)) {
                        bk4Var.c = charSequence;
                        bk4Var.a.t(charSequence, true, true);
                    }
                    if (i2 != 0) {
                        am.r(fy3Var);
                        am.g3(fy3Var, 1650L);
                        on0Var.a(true, true);
                        return;
                    }
                    return;
                }
            }
            am.r(fy3Var);
            on0Var.a(false, true);
            return;
        }
        if (i2 != 0 && !kk4Var.f.isEmpty() && TextUtils.isEmpty(kk4Var.R)) {
            am.r(fy3Var);
            am.g3(fy3Var, 1650L);
            on0Var.a(true, true);
        }
        zf9 L = recyclerView.L(K0);
        if (L == null || L.f != 0) {
            return;
        }
        View view = L.a;
        if (view instanceof ira) {
            ira iraVar = (ira) view;
            ca7 ca7Var = iraVar.e <= 0 ? null : iraVar.b[0];
            if (ca7Var != null) {
                int i3 = ca7Var.k.date;
                bk4Var.getClass();
                String u = jh6.u(i3, false);
                if (TextUtils.equals(bk4Var.c, u)) {
                    return;
                }
                bk4Var.c = u;
                bk4Var.a.t(u, true, true);
            }
        }
    }
}
