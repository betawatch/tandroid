// default package

import android.content.Context;
import android.view.View;
import j$.util.Objects;
import java.util.ArrayList;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class yc4 extends jic {
    public static final /* synthetic */ int b = 0;

    static {
        jic.h(new yc4());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // jic
    public final void b(View view, kic kicVar, boolean z, vjc vjcVar, akc akcVar) {
        fd4 fd4Var = (fd4) view;
        fd4Var.b0 = z;
        fd4Var.setHost(akcVar instanceof bd4 ? (bd4) akcVar : null);
        if (fd4Var.J0 != 0.0f) {
            fd4Var.J0 = 0.0f;
            fd4Var.invalidate();
        }
        fd4Var.setScrimHidden(false);
        fd4Var.x((db7) kicVar.H, (ArrayList) kicVar.I);
        fd4Var.invalidate();
    }

    @Override // jic
    public final boolean c(kic kicVar, kic kicVar2) {
        return kicVar.H == kicVar2.H && Objects.equals(kicVar.I, kicVar2.I) && kicVar.j == kicVar2.j;
    }

    @Override // jic
    public final View d(Context context, gg9 gg9Var, int i, cyb cybVar) {
        return new fd4(i, cybVar, context);
    }

    @Override // jic
    public final boolean e(kic kicVar, kic kicVar2) {
        return kicVar.d == kicVar2.d && kicVar.C == kicVar2.C;
    }
}
