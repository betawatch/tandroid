// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class wn2 extends yef {
    public static final /* synthetic */ int b = 0;

    static {
        yef.h(new wn2());
    }

    @Override // yef
    public final void b(View view, zef zefVar, boolean z, jgf jgfVar, ogf ogfVar) {
        long j = zefVar.C;
        ((xn2) view).a((int) j, (int) (j >>> 32), zefVar.k, zefVar.m, zefVar.o, zefVar.r);
    }

    @Override // yef
    public final View d(Context context, a89 a89Var, int i, ave aveVar) {
        return new xn2(aveVar, context, false);
    }
}
