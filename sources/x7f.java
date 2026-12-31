// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class x7f extends zef {
    public static final /* synthetic */ int b = 0;

    static {
        zef.h(new x7f());
    }

    @Override // zef
    public final void b(View view, aff affVar, boolean z, kgf kgfVar, pgf pgfVar) {
        y7f y7fVar = (y7f) view;
        boolean z2 = false;
        if (affVar.s) {
            y7fVar.e();
        } else {
            Object obj = affVar.H;
            if (obj == null) {
                if (affVar.C == -2) {
                    y7fVar.b(affVar.r, affVar.e);
                } else {
                    y7fVar.c((affVar.z & 1) != 0, affVar.r, affVar.e);
                }
            } else if (obj instanceof fyb) {
                if (affVar.J) {
                    y7fVar.a(affVar.y, (fyb) obj, affVar.e);
                } else {
                    y7fVar.f((fyb) obj, affVar.e);
                }
            }
        }
        if (pgfVar != null && pgfVar.n3 && y7fVar.I) {
            z2 = true;
        }
        y7fVar.setReorder(z2);
    }

    @Override // zef
    public final View d(Context context, rb9 rb9Var, int i, wue wueVar) {
        return new y7f(i, wueVar, context);
    }
}
