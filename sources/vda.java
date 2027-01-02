// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class vda extends yef {
    public static final /* synthetic */ int b = 0;

    static {
        yef.h(new vda());
    }

    public static zef i(np6 np6Var, yjf yjfVar) {
        zef M = zef.M(vda.class);
        M.H = np6Var;
        M.I = yjfVar;
        return M;
    }

    @Override // yef
    public final void b(View view, zef zefVar, boolean z, jgf jgfVar, ogf ogfVar) {
        wda wdaVar = (wda) view;
        Object obj = zefVar.H;
        if (obj instanceof n57) {
            wdaVar.g((n57) obj, z);
        } else if (obj instanceof np6) {
            np6 np6Var = (np6) obj;
            wdaVar.setTag(np6Var);
            wdaVar.g(np6Var.e, z);
        }
        Object obj2 = zefVar.I;
        if (obj2 instanceof yjf) {
            wdaVar.setNeedPlayMessageListener((yjf) obj2);
        }
        wdaVar.e(zefVar.e, false);
    }

    @Override // yef
    public final boolean c(zef zefVar, zef zefVar2) {
        return zefVar.d == zefVar2.d && zefVar.H == zefVar2.H;
    }

    @Override // yef
    public final View d(Context context, a89 a89Var, int i, ave aveVar) {
        wda wdaVar = new wda(0, aveVar, context);
        wdaVar.setCheckForButtonPress(true);
        return wdaVar;
    }

    @Override // yef
    public final boolean e(zef zefVar, zef zefVar2) {
        return zefVar.d == zefVar2.d && zefVar.H == zefVar2.H;
    }
}
