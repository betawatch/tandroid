// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class vl9 extends yef {
    public static final /* synthetic */ int b = 0;

    static {
        yef.h(new vl9());
    }

    @Override // yef
    public final void b(View view, zef zefVar, boolean z, jgf jgfVar, ogf ogfVar) {
        ((wl9) view).d((em0) zefVar.H, (ai9) zefVar.I, zefVar.s);
    }

    @Override // yef
    public final View d(Context context, a89 a89Var, int i, ave aveVar) {
        wl9 wl9Var = new wl9(context, aveVar);
        wl9Var.setBackground(new zg9(eve.u0(eve.X5, aveVar)));
        return wl9Var;
    }

    @Override // yef
    public final boolean f() {
        return false;
    }
}
