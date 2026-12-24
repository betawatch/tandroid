// default package

import android.content.Context;
import android.view.View;
import j$.util.Objects;
import java.util.ArrayList;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class vc4 extends xkc {
    public static final /* synthetic */ int b = 0;

    static {
        xkc.h(new vc4());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // xkc
    public final void b(View view, ykc ykcVar, boolean z, jmc jmcVar, pmc pmcVar) {
        cd4 cd4Var = (cd4) view;
        cd4Var.c0 = z;
        cd4Var.setHost(pmcVar instanceof yc4 ? (yc4) pmcVar : null);
        if (cd4Var.K0 != 0.0f) {
            cd4Var.K0 = 0.0f;
            cd4Var.invalidate();
        }
        cd4Var.setScrimHidden(false);
        cd4Var.x((fc7) ykcVar.H, (ArrayList) ykcVar.I);
        cd4Var.invalidate();
    }

    @Override // xkc
    public final boolean c(ykc ykcVar, ykc ykcVar2) {
        return ykcVar.H == ykcVar2.H && Objects.equals(ykcVar.I, ykcVar2.I) && ykcVar.j == ykcVar2.j;
    }

    @Override // xkc
    public final View d(Context context, bi9 bi9Var, int i, k0c k0cVar) {
        return new cd4(i, k0cVar, context);
    }

    @Override // xkc
    public final boolean e(ykc ykcVar, ykc ykcVar2) {
        return ykcVar.d == ykcVar2.d && ykcVar.C == ykcVar2.C;
    }
}
