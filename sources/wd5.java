// default package

import android.graphics.RenderNode;
import android.view.View;
import android.view.ViewGroup;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class wd5 extends sd5 {
    public final /* synthetic */ zd5 h;

    public wd5(zd5 zd5Var) {
        this.h = zd5Var;
        this.e = -1;
    }

    @Override // sc9
    public final pd9 x(ViewGroup viewGroup, int i) {
        rd5 rd5Var = new rd5(viewGroup.getContext());
        rd5Var.setPadding(pl.M(22.0f), 0, pl.M(22.0f), 0);
        qd5 qd5Var = new qd5(rd5Var);
        zd5 zd5Var = this.h;
        View view = zd5Var.X0;
        RenderNode renderNode = zd5Var.V0;
        float f = zd5Var.W0;
        rd5 rd5Var2 = qd5Var.v;
        rd5Var2.H = view;
        rd5Var2.F = renderNode;
        rd5Var2.G = f;
        rd5Var2.setDelegate(zd5Var.Z0);
        return qd5Var;
    }
}
