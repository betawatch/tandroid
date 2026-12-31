// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final class wj9 extends zef {
    public static final /* synthetic */ int b = 0;

    static {
        zef.h(new wj9());
    }

    @Override // zef
    public final void b(View view, aff affVar, boolean z, kgf kgfVar, pgf pgfVar) {
        ((xj9) view).c = (hm0) affVar.H;
    }

    @Override // zef
    public final View d(Context context, rb9 rb9Var, int i, wue wueVar) {
        return new xj9(context, wueVar);
    }

    @Override // zef
    public final boolean f() {
        return false;
    }
}
