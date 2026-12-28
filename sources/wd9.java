// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class wd9 extends c3f {
    public static final /* synthetic */ int b = 0;

    static {
        c3f.h(new wd9());
    }

    @Override // c3f
    public final void b(View view, d3f d3fVar, boolean z, o4f o4fVar, t4f t4fVar) {
        dc7 dc7Var = (dc7) view;
        dc7Var.a((TLObject) d3fVar.H, d3fVar.A, true);
        dc7Var.setOnClickListener(d3fVar.E);
    }

    @Override // c3f
    public final boolean c(d3f d3fVar, d3f d3fVar2) {
        return d3fVar.C == d3fVar2.C;
    }

    @Override // c3f
    public final View d(Context context, kf9 kf9Var, int i, wie wieVar) {
        dc7 dc7Var = new dc7(context);
        dc7Var.setBackground(aje.L0(false));
        return dc7Var;
    }

    @Override // c3f
    public final boolean e(d3f d3fVar, d3f d3fVar2) {
        return d3fVar.C == d3fVar2.C;
    }
}
