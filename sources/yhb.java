// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final /* synthetic */ class yhb implements r3b {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gd5 b;

    public /* synthetic */ yhb(gd5 gd5Var, byte b) {
        this.a = b;
        this.b = gd5Var;
    }

    @Override // r3b
    public final void c(Canvas canvas, RectF rectF, RecyclerView recyclerView) {
        byte b = this.a;
        gd5 gd5Var = this.b;
        switch (b) {
            case 0:
                uo9 uo9Var = (uo9) recyclerView;
                vn0.a(uo9Var, canvas, rectF, uo9Var, gd5Var);
                break;
            default:
                uo9 uo9Var2 = (uo9) recyclerView;
                vn0.a(uo9Var2, canvas, rectF, uo9Var2, gd5Var);
                break;
        }
    }
}
