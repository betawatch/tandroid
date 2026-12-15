// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class yma extends xg9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wna b;

    public /* synthetic */ yma(wna wnaVar, byte b) {
        this.a = b;
        this.b = wnaVar;
    }

    @Override // xg9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        i31 i31Var;
        byte b = this.a;
        wna wnaVar = this.b;
        switch (b) {
            case 0:
                if (i2 != 0) {
                    wnaVar.P0();
                    wnaVar.h2 = wnaVar.g2;
                }
                e41 e41Var = e41.x;
                if (e41Var != null && (i31Var = e41Var.e) != null && (i31Var.getParent() instanceof View) && ((View) e41.x.e.getParent()).getParent() == wnaVar.s1) {
                    e41.e();
                    break;
                }
                break;
            case 1:
                if (i2 != 0) {
                    wnaVar.P0();
                    wnaVar.h2 = wnaVar.g2;
                    break;
                }
                break;
            default:
                if (i2 != 0) {
                    wnaVar.P0();
                    wnaVar.h2 = wnaVar.g2;
                    break;
                }
                break;
        }
    }
}
