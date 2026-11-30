// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class y0b implements hna {
    public final /* synthetic */ byte a;
    public final /* synthetic */ i25 b;

    public /* synthetic */ y0b(i25 i25Var, byte b) {
        this.a = b;
        this.b = i25Var;
    }

    @Override // hna
    public final void b(Canvas canvas, RectF rectF, RecyclerView recyclerView) {
        byte b = this.a;
        i25 i25Var = this.b;
        switch (b) {
            case 0:
                l99 l99Var = (l99) recyclerView;
                uk0.a(l99Var, canvas, rectF, l99Var, i25Var);
                break;
            default:
                l99 l99Var2 = (l99) recyclerView;
                uk0.a(l99Var2, canvas, rectF, l99Var2, i25Var);
                break;
        }
    }
}
