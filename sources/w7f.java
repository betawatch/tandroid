// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class w7f extends yef {
    public static final /* synthetic */ int b = 0;

    static {
        yef.h(new w7f());
    }

    @Override // yef
    public final void b(View view, zef zefVar, boolean z, jgf jgfVar, ogf ogfVar) {
        x7f x7fVar = (x7f) view;
        boolean z2 = false;
        if (zefVar.s) {
            x7fVar.f();
        } else {
            Object obj = zefVar.H;
            if (obj == null) {
                if (zefVar.d == -2) {
                    x7fVar.c();
                } else {
                    x7fVar.d((zefVar.z & 1) != 0, zefVar.r, zefVar.e);
                }
            } else if (obj instanceof xvb) {
                boolean z3 = zefVar.J;
                long j = zefVar.y;
                if (z3) {
                    x7fVar.b(j, (xvb) obj, zefVar.e);
                } else {
                    x7fVar.g(j, (xvb) obj, zefVar.e);
                }
            }
        }
        x7fVar.P = h3h.a(zefVar.z, 8) ? pm.M(10.0f) : 0;
        if (ogfVar != null && ogfVar.n3 && x7fVar.s) {
            z2 = true;
        }
        x7fVar.setReorder(z2);
    }

    @Override // yef
    public final View d(Context context, a89 a89Var, int i, ave aveVar) {
        return new x7f(i, aveVar, context);
    }
}
