// default package

import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class wd7 extends ie7 {
    public final /* synthetic */ byte E = 0;
    public final /* synthetic */ Object F;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wd7(hx0 hx0Var, hx0 hx0Var2, FrameLayout frameLayout, long j) {
        super(hx0Var2, frameLayout, j, true);
        this.F = hx0Var;
    }

    @Override // ie7
    public final void f(String str, boolean z, boolean z2) {
        a aVar;
        byte b = this.E;
        Object obj = this.F;
        switch (b) {
            case 0:
                if (!z2) {
                    super.f(str, z, z2);
                    break;
                } else {
                    aVar = ((e) ((hx0) obj)).actionBar;
                    aVar.setSearchFieldText("");
                    break;
                }
            default:
                m22 m22Var = (m22) obj;
                hmb hmbVar = m22Var.P1;
                if (!this.e.isEmpty()) {
                    if (!z2) {
                        super.f(str, z, z2);
                        break;
                    } else {
                        m22Var.u1.O.setText("");
                        break;
                    }
                } else if (hmbVar.getVisibility() != 4) {
                    hmbVar.setVisibility(4);
                    break;
                }
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wd7(m22 m22Var, e eVar, uz0 uz0Var, long j) {
        super(eVar, uz0Var, j, false);
        this.F = m22Var;
    }
}
