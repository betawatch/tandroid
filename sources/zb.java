// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class zb extends sac {
    static {
        sac.h(new zb());
    }

    public static tac i(int i, String str, String str2) {
        tac K = tac.K(zb.class);
        K.k = i;
        K.m = str;
        K.n = str2;
        return K;
    }

    @Override // sac
    public final void b(View view, tac tacVar, boolean z, ccc cccVar, hcc hccVar) {
        ((ac) view).a(tacVar.k, tacVar.m, tacVar.n);
    }

    @Override // sac
    public final View d(Context context, l99 l99Var, int i, kqb kqbVar) {
        return new ac(kqbVar, context, false);
    }

    @Override // sac
    public final boolean f() {
        return false;
    }
}
