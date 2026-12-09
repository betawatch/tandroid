// default package

import java.util.Iterator;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.Utilities;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.FragmentContextView;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vs4 implements o7, zi9, vd, isa {
    public final /* synthetic */ FragmentContextView a;

    public /* synthetic */ vs4(FragmentContextView fragmentContextView) {
        this.a = fragmentContextView;
    }

    @Override // isa
    public final void e(dj6 dj6Var) {
        float[] fArr = FragmentContextView.W0;
        this.a.k(dj6Var);
    }

    @Override // zi9
    public final void h(aj9 aj9Var) {
        float[] fArr = FragmentContextView.W0;
        FragmentContextView fragmentContextView = this.a;
        aj9 aj9Var2 = fragmentContextView.U0;
        float f = 1.0f - aj9Var2.a.d.c.a;
        fragmentContextView.d.setAlpha(f);
        fragmentContextView.d.setScaleX(bm.U1(0.7f, 1.0f, f));
        fragmentContextView.d.setScaleY(bm.U1(0.7f, 1.0f, f));
        Iterator it = aj9Var2.iterator();
        while (it.hasNext()) {
            rc6 rc6Var = (rc6) it.next();
            float c = rc6Var.c();
            Object obj = rc6Var.a;
            float U1 = bm.U1(0.7f, 1.0f, c);
            ft4 ft4Var = (ft4) obj;
            jf5 jf5Var = ft4Var.b;
            jf5 jf5Var2 = ft4Var.b;
            jf5Var.setAlpha(rc6Var.c());
            jf5Var2.setScaleX(U1);
            jf5Var2.setScaleY(U1);
        }
    }

    @Override // o7
    public final void k(int i) {
        float[] fArr = FragmentContextView.W0;
        if (i >= 0) {
            float[] fArr2 = FragmentContextView.W0;
            if (i < 6) {
                MediaController z = MediaController.z();
                FragmentContextView fragmentContextView = this.a;
                float A = z.A(fragmentContextView.W);
                float f = fArr2[i];
                MediaController.z().o0(fragmentContextView.W, f);
                if (A != f) {
                    fragmentContextView.l(A, f, false);
                }
            }
        }
    }

    @Override // vd
    public final void m(de deVar, int i) {
        FragmentContextView fragmentContextView = this.a;
        float[] fArr = FragmentContextView.W0;
        e eVar = fragmentContextView.h;
        if (!(eVar instanceof bm3)) {
            ej6.f(eVar.getCurrentAccount()).k(fragmentContextView.n.a());
            return;
        }
        for (int i2 = 0; i2 < 4; i2++) {
            Utilities.d.b(new vi6(ej6.f(i2), (byte) 5));
        }
    }

    @Override // zi9
    public final void a() {
    }
}
