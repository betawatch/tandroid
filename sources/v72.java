// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class v72 extends go9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ z72 b;

    public /* synthetic */ v72(z72 z72Var, byte b) {
        this.a = b;
        this.b = z72Var;
    }

    @Override // go9
    public final void a(RecyclerView recyclerView, int i) {
        zm9 zm9Var;
        byte b = this.a;
        z72 z72Var = this.b;
        switch (b) {
            case 0:
                cw cwVar = z72Var.j0;
                s42 s42Var = z72Var.d;
                boolean z = i != 0;
                z72Var.f0 = z;
                if (!z && z72Var.d0 != null) {
                    z72Var.d0 = null;
                }
                if (i == 0) {
                    int q0 = s42Var.q0();
                    int i2 = s42Var.s;
                    if (((s42Var.i3.b[0] - i2) - q0) + i2 < s42Var.N0() && (zm9Var = (zm9) cwVar.N(0)) != null) {
                        View view = zm9Var.a;
                        if (view.getTop() > 0) {
                            cwVar.C0(0, view.getTop(), null);
                            break;
                        }
                    }
                }
                break;
            default:
                if (i == 1 && z72Var.x0 && z72Var.y0) {
                    s42 s42Var2 = z72Var.d;
                    s42Var2.j(s42Var2.getCurrentFocus());
                    break;
                }
                break;
        }
    }

    @Override // go9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        switch (this.a) {
            case 0:
                z72 z72Var = this.b;
                z72Var.x0();
                if (z72Var.d0 != null) {
                    z72Var.e0 += i2;
                }
                z72Var.d.q1(z72Var, i2);
                break;
        }
    }
}
