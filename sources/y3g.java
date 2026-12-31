// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final class y3g extends zef {
    public static final /* synthetic */ int b = 0;

    static {
        zef.h(new y3g());
    }

    @Override // zef
    public final void b(View view, aff affVar, boolean z, kgf kgfVar, pgf pgfVar) {
        z3g z3gVar = (z3g) view;
        u1d u1dVar = (u1d) affVar.H;
        z3gVar.getClass();
        r1d r1dVar = u1dVar.manifest;
        if (r1dVar != null) {
            ocd ocdVar = r1dVar.icon;
            if (ocdVar != null) {
                z3gVar.b.q(tq5.p(o6g.c(ocdVar)), "28_28", null, u1dVar.manifest);
            }
            z3gVar.c.setText(u1dVar.manifest.name);
            z3gVar.d.setText(pm.L0(u1dVar.manifest.url, false));
        }
    }

    @Override // zef
    public final View d(Context context, rb9 rb9Var, int i, wue wueVar) {
        return new z3g(context, wueVar);
    }
}
