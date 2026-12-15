// default package

import android.content.Context;
import android.view.View;
import j$.util.Objects;
import java.util.ArrayList;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class yc4 extends hic {
    public static final /* synthetic */ int b = 0;

    static {
        hic.h(new yc4());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // hic
    public final void b(View view, iic iicVar, boolean z, tjc tjcVar, yjc yjcVar) {
        fd4 fd4Var = (fd4) view;
        fd4Var.b0 = z;
        fd4Var.setHost(yjcVar instanceof bd4 ? (bd4) yjcVar : null);
        if (fd4Var.J0 != 0.0f) {
            fd4Var.J0 = 0.0f;
            fd4Var.invalidate();
        }
        fd4Var.setScrimHidden(false);
        fd4Var.x((bb7) iicVar.H, (ArrayList) iicVar.I);
        fd4Var.invalidate();
    }

    @Override // hic
    public final boolean c(iic iicVar, iic iicVar2) {
        return iicVar.H == iicVar2.H && Objects.equals(iicVar.I, iicVar2.I) && iicVar.j == iicVar2.j;
    }

    @Override // hic
    public final View d(Context context, eg9 eg9Var, int i, ayb aybVar) {
        return new fd4(i, aybVar, context);
    }

    @Override // hic
    public final boolean e(iic iicVar, iic iicVar2) {
        return iicVar.d == iicVar2.d && iicVar.C == iicVar2.C;
    }
}
