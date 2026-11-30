// default package

import android.os.Build;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class y1c extends da9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ k2c b;

    public /* synthetic */ y1c(k2c k2cVar, byte b) {
        this.a = b;
        this.b = k2cVar;
    }

    @Override // da9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        dr3 dr3Var;
        byte b = this.a;
        k2c k2cVar = this.b;
        switch (b) {
            case 0:
                k2cVar.y0();
                break;
            default:
                if (Build.VERSION.SDK_INT >= 31 && (dr3Var = k2cVar.i1) != null) {
                    dr3Var.f(i, i2);
                    k2cVar.x0();
                    break;
                }
                break;
        }
    }
}
