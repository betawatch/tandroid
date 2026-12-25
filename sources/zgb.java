// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final /* synthetic */ class zgb implements r2b {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dd5 b;

    public /* synthetic */ zgb(dd5 dd5Var, byte b) {
        this.a = b;
        this.b = dd5Var;
    }

    @Override // r2b
    public final void c(Canvas canvas, RectF rectF, RecyclerView recyclerView) {
        byte b = this.a;
        dd5 dd5Var = this.b;
        switch (b) {
            case 0:
                un9 un9Var = (un9) recyclerView;
                un0.a(un9Var, canvas, rectF, un9Var, dd5Var);
                break;
            default:
                un9 un9Var2 = (un9) recyclerView;
                un0.a(un9Var2, canvas, rectF, un9Var2, dd5Var);
                break;
        }
    }
}
