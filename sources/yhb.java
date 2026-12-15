// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class yhb extends jic {
    public static final /* synthetic */ int c = 0;
    public it2 b;

    static {
        jic.h(new yhb());
    }

    @Override // jic
    public final void a(gg9 gg9Var, View view, kic kicVar) {
        ((wsa) view).l(kicVar != null && kicVar.h, false);
    }

    @Override // jic
    public final void b(View view, kic kicVar, boolean z, vjc vjcVar, akc akcVar) {
        wsa wsaVar = (wsa) view;
        wsaVar.k(kicVar.w, (db7) kicVar.H, false);
        wsaVar.i(kicVar.e, false);
        wsaVar.l(kicVar.h, false);
    }

    @Override // jic
    public final View d(Context context, gg9 gg9Var, int i, cyb cybVar) {
        if (this.b == null) {
            this.b = new it2(context, cybVar);
        }
        wsa wsaVar = new wsa(context, this.b, i);
        wsaVar.x0 = true;
        wsaVar.e0 = true;
        return wsaVar;
    }

    @Override // jic
    public final boolean e(kic kicVar, kic kicVar2) {
        return kicVar.r == kicVar2.r && kicVar.e == kicVar2.e && kicVar.C == kicVar2.C;
    }
}
