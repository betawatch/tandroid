// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class vma extends ug9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tna b;

    public /* synthetic */ vma(tna tnaVar, byte b) {
        this.a = b;
        this.b = tnaVar;
    }

    @Override // ug9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        i31 i31Var;
        byte b = this.a;
        tna tnaVar = this.b;
        switch (b) {
            case 0:
                if (i2 != 0) {
                    tnaVar.P0();
                    tnaVar.h2 = tnaVar.g2;
                }
                e41 e41Var = e41.x;
                if (e41Var != null && (i31Var = e41Var.e) != null && (i31Var.getParent() instanceof View) && ((View) e41.x.e.getParent()).getParent() == tnaVar.s1) {
                    e41.e();
                    break;
                }
                break;
            case 1:
                if (i2 != 0) {
                    tnaVar.P0();
                    tnaVar.h2 = tnaVar.g2;
                    break;
                }
                break;
            default:
                if (i2 != 0) {
                    tnaVar.P0();
                    tnaVar.h2 = tnaVar.g2;
                    break;
                }
                break;
        }
    }
}
