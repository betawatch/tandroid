// default package

import android.content.Context;
import android.view.View;
import j$.util.Objects;
import java.util.ArrayList;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class y94 extends yef {
    public static final /* synthetic */ int b = 0;

    static {
        yef.h(new y94());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // yef
    public final void b(View view, zef zefVar, boolean z, jgf jgfVar, ogf ogfVar) {
        ea4 ea4Var = (ea4) view;
        ea4Var.f0 = z;
        ea4Var.setHost(ogfVar instanceof ba4 ? (ba4) ogfVar : null);
        if (ea4Var.N0 != 0.0f) {
            ea4Var.N0 = 0.0f;
            ea4Var.invalidate();
        }
        ea4Var.setScrimHidden(false);
        ea4Var.x((n57) zefVar.H, (ArrayList) zefVar.I);
        ea4Var.invalidate();
    }

    @Override // yef
    public final boolean c(zef zefVar, zef zefVar2) {
        return zefVar.H == zefVar2.H && Objects.equals(zefVar.I, zefVar2.I) && zefVar.j == zefVar2.j;
    }

    @Override // yef
    public final View d(Context context, a89 a89Var, int i, ave aveVar) {
        return new ea4(i, aveVar, context);
    }

    @Override // yef
    public final boolean e(zef zefVar, zef zefVar2) {
        return zefVar.d == zefVar2.d && zefVar.C == zefVar2.C;
    }
}
