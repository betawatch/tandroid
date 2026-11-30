// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class zy2 extends sac {
    public static final /* synthetic */ int b = 0;

    static {
        sac.h(new zy2());
    }

    @Override // sac
    public final void b(View view, tac tacVar, boolean z, ccc cccVar, hcc hccVar) {
        g5a g5aVar = (g5a) view;
        g5aVar.w = (TLRPC.TL_help_country) tacVar.H;
        g5aVar.f();
        g5aVar.setDivider(z);
        g5aVar.c(tacVar.e, false);
    }

    @Override // sac
    public final boolean c(tac tacVar, tac tacVar2) {
        return tacVar.I(tacVar2);
    }

    @Override // sac
    public final View d(Context context, l99 l99Var, int i, kqb kqbVar) {
        g5a g5aVar = new g5a(context, kqbVar);
        g5aVar.setBackground(null);
        return g5aVar;
    }

    @Override // sac
    public final boolean e(tac tacVar, tac tacVar2) {
        return tacVar.J(tacVar2);
    }
}
