// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class wka extends jic {
    public static final /* synthetic */ int b = 0;

    static {
        jic.h(new wka());
    }

    @Override // jic
    public final void b(View view, kic kicVar, boolean z, vjc vjcVar, akc akcVar) {
        ((xka) view).set(kicVar.A);
    }

    @Override // jic
    public final boolean c(kic kicVar, kic kicVar2) {
        return kicVar.A == kicVar2.A;
    }

    @Override // jic
    public final View d(Context context, gg9 gg9Var, int i, cyb cybVar) {
        return new xka(context, cybVar);
    }

    @Override // jic
    public final boolean e(kic kicVar, kic kicVar2) {
        return kicVar.d == kicVar2.d;
    }
}
