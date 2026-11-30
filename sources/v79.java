// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class v79 extends sac {
    public static final /* synthetic */ int b = 0;

    static {
        sac.h(new v79());
    }

    @Override // sac
    public final void b(View view, tac tacVar, boolean z, ccc cccVar, hcc hccVar) {
        g77 g77Var = (g77) view;
        g77Var.a((TLObject) tacVar.H, tacVar.A, true);
        g77Var.setOnClickListener(tacVar.E);
    }

    @Override // sac
    public final boolean c(tac tacVar, tac tacVar2) {
        return tacVar.C == tacVar2.C;
    }

    @Override // sac
    public final View d(Context context, l99 l99Var, int i, kqb kqbVar) {
        g77 g77Var = new g77(context);
        g77Var.setBackground(pqb.L0(false));
        return g77Var;
    }

    @Override // sac
    public final boolean e(tac tacVar, tac tacVar2) {
        return tacVar.C == tacVar2.C;
    }
}
