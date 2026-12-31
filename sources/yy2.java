// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class yy2 extends zef {
    public static final /* synthetic */ int b = 0;

    static {
        zef.h(new yy2());
    }

    @Override // zef
    public final void b(View view, aff affVar, boolean z, kgf kgfVar, pgf pgfVar) {
        s6a s6aVar = (s6a) view;
        s6aVar.w = (qjd) affVar.H;
        s6aVar.f();
        s6aVar.setDivider(z);
        s6aVar.c(affVar.e, false);
    }

    @Override // zef
    public final boolean c(aff affVar, aff affVar2) {
        return affVar.K(affVar2);
    }

    @Override // zef
    public final View d(Context context, rb9 rb9Var, int i, wue wueVar) {
        s6a s6aVar = new s6a(context, wueVar);
        s6aVar.setBackground(null);
        return s6aVar;
    }

    @Override // zef
    public final boolean e(aff affVar, aff affVar2) {
        return affVar.L(affVar2);
    }
}
