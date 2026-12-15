// default package

import android.content.Context;
import android.view.View;
import j$.util.Objects;
import java.util.ArrayList;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class xc4 extends fic {
    public static final /* synthetic */ int b = 0;

    static {
        fic.h(new xc4());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // fic
    public final void b(View view, gic gicVar, boolean z, rjc rjcVar, wjc wjcVar) {
        ed4 ed4Var = (ed4) view;
        ed4Var.b0 = z;
        ed4Var.setHost(wjcVar instanceof ad4 ? (ad4) wjcVar : null);
        if (ed4Var.J0 != 0.0f) {
            ed4Var.J0 = 0.0f;
            ed4Var.invalidate();
        }
        ed4Var.setScrimHidden(false);
        ed4Var.x((ab7) gicVar.H, (ArrayList) gicVar.I);
        ed4Var.invalidate();
    }

    @Override // fic
    public final boolean c(gic gicVar, gic gicVar2) {
        return gicVar.H == gicVar2.H && Objects.equals(gicVar.I, gicVar2.I) && gicVar.j == gicVar2.j;
    }

    @Override // fic
    public final View d(Context context, dg9 dg9Var, int i, yxb yxbVar) {
        return new ed4(i, yxbVar, context);
    }

    @Override // fic
    public final boolean e(gic gicVar, gic gicVar2) {
        return gicVar.d == gicVar2.d && gicVar.C == gicVar2.C;
    }
}
