// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class wma extends vg9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ una b;

    public /* synthetic */ wma(una unaVar, byte b) {
        this.a = b;
        this.b = unaVar;
    }

    @Override // vg9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        i31 i31Var;
        byte b = this.a;
        una unaVar = this.b;
        switch (b) {
            case 0:
                if (i2 != 0) {
                    unaVar.P0();
                    unaVar.h2 = unaVar.g2;
                }
                e41 e41Var = e41.x;
                if (e41Var != null && (i31Var = e41Var.e) != null && (i31Var.getParent() instanceof View) && ((View) e41.x.e.getParent()).getParent() == unaVar.s1) {
                    e41.e();
                    break;
                }
                break;
            case 1:
                if (i2 != 0) {
                    unaVar.P0();
                    unaVar.h2 = unaVar.g2;
                    break;
                }
                break;
            default:
                if (i2 != 0) {
                    unaVar.P0();
                    unaVar.h2 = unaVar.g2;
                    break;
                }
                break;
        }
    }
}
