// default package

import android.os.Build;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class x1e extends go9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ h2e b;

    public /* synthetic */ x1e(h2e h2eVar, byte b) {
        this.a = b;
        this.b = h2eVar;
    }

    @Override // go9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        jx3 jx3Var;
        byte b = this.a;
        h2e h2eVar = this.b;
        switch (b) {
            case 0:
                h2eVar.H0();
                break;
            default:
                if (Build.VERSION.SDK_INT >= 31 && (jx3Var = h2eVar.l1) != null) {
                    jx3Var.f(i, i2);
                    h2eVar.G0();
                    break;
                }
                break;
        }
    }
}
