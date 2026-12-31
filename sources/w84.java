// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class w84 extends zef {
    static {
        zef.h(new w84());
    }

    public static aff i(String str, CharSequence charSequence, int i) {
        aff M = aff.M(w84.class);
        M.b = false;
        M.A = i;
        M.m = str;
        M.n = charSequence;
        return M;
    }

    @Override // zef
    public final void b(View view, aff affVar, boolean z, kgf kgfVar, pgf pgfVar) {
        ((x84) view).a(affVar.A, affVar.m, affVar.n);
    }

    @Override // zef
    public final View d(Context context, rb9 rb9Var, int i, wue wueVar) {
        return new x84(0, wueVar, context);
    }
}
