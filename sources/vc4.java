// default package

import android.content.Context;
import android.view.View;
import j$.util.Objects;
import java.util.ArrayList;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class vc4 extends yhc {
    public static final /* synthetic */ int b = 0;

    static {
        yhc.h(new vc4());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // yhc
    public final void b(View view, zhc zhcVar, boolean z, kjc kjcVar, pjc pjcVar) {
        cd4 cd4Var = (cd4) view;
        cd4Var.b0 = z;
        cd4Var.setHost(pjcVar instanceof yc4 ? (yc4) pjcVar : null);
        if (cd4Var.J0 != 0.0f) {
            cd4Var.J0 = 0.0f;
            cd4Var.invalidate();
        }
        cd4Var.setScrimHidden(false);
        cd4Var.x((xa7) zhcVar.H, (ArrayList) zhcVar.I);
        cd4Var.invalidate();
    }

    @Override // yhc
    public final boolean c(zhc zhcVar, zhc zhcVar2) {
        return zhcVar.H == zhcVar2.H && Objects.equals(zhcVar.I, zhcVar2.I) && zhcVar.j == zhcVar2.j;
    }

    @Override // yhc
    public final View d(Context context, ag9 ag9Var, int i, rxb rxbVar) {
        return new cd4(i, rxbVar, context);
    }

    @Override // yhc
    public final boolean e(zhc zhcVar, zhc zhcVar2) {
        return zhcVar.d == zhcVar2.d && zhcVar.C == zhcVar2.C;
    }
}
