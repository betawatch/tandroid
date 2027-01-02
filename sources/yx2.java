// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class yx2 extends yef {
    public static final /* synthetic */ int b = 0;

    static {
        yef.h(new yx2());
    }

    @Override // yef
    public final void b(View view, zef zefVar, boolean z, jgf jgfVar, ogf ogfVar) {
        g2a g2aVar = (g2a) view;
        g2aVar.w = (ujd) zefVar.H;
        g2aVar.f();
        g2aVar.setDivider(z);
        g2aVar.c(zefVar.e, false);
    }

    @Override // yef
    public final boolean c(zef zefVar, zef zefVar2) {
        return zefVar.K(zefVar2);
    }

    @Override // yef
    public final View d(Context context, a89 a89Var, int i, ave aveVar) {
        g2a g2aVar = new g2a(context, aveVar);
        g2aVar.setBackground(null);
        return g2aVar;
    }

    @Override // yef
    public final boolean e(zef zefVar, zef zefVar2) {
        return zefVar.L(zefVar2);
    }
}
