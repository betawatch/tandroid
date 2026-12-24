// default package

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class v64 extends fp9 {
    public final /* synthetic */ p94 a;

    public v64(p94 p94Var) {
        this.a = p94Var;
    }

    @Override // fp9
    public final void d(Rect rect, View view, RecyclerView recyclerView, sp9 sp9Var) {
        int U = RecyclerView.U(view);
        p94 p94Var = this.a;
        zo9 adapter = p94Var.l0.getAdapter();
        u84 u84Var = p94Var.r0;
        if (adapter == u84Var && U == u84Var.M) {
            rect.set(0, 0, 0, 0);
            return;
        }
        if (U == 0) {
            u84Var.getClass();
        }
        rect.left = 0;
        rect.bottom = 0;
        rect.top = cn.M(2.0f);
        v84 v84Var = p94Var.m0;
        u84Var.getClass();
        rect.right = v84Var.C1(U) ? 0 : cn.M(2.0f);
    }
}
