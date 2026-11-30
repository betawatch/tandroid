// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class vfa extends zbc {
    public static final /* synthetic */ int b = 0;

    static {
        zbc.h(new vfa());
    }

    @Override // zbc
    public final void b(View view, acc accVar, boolean z, jdc jdcVar, odc odcVar) {
        Object obj = accVar.H;
        if (obj instanceof tv8) {
            tv8 tv8Var = (tv8) obj;
            ((xfa) view).b(accVar.m, tv8Var.d, tv8Var.e, z);
        } else if (obj instanceof re7) {
            ((xfa) view).a(accVar.m, ((re7) obj).b, true, z);
        }
    }

    @Override // zbc
    public final View d(Context context, ra9 ra9Var, int i, trb trbVar) {
        return new xfa(context);
    }
}
