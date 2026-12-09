// default package

import android.os.Build;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class v7c extends yf9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ f8c b;

    public /* synthetic */ v7c(f8c f8cVar, byte b) {
        this.a = b;
        this.b = f8cVar;
    }

    @Override // yf9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        et3 et3Var;
        byte b = this.a;
        f8c f8cVar = this.b;
        switch (b) {
            case 0:
                f8cVar.z0();
                break;
            default:
                if (Build.VERSION.SDK_INT >= 31 && (et3Var = f8cVar.i1) != null) {
                    et3Var.f(i, i2);
                    f8cVar.y0();
                    break;
                }
                break;
        }
    }
}
