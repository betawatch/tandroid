// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class vxa extends gtc {
    public static final /* synthetic */ int b = 0;

    static {
        gtc.h(new vxa());
    }

    public static htc i(r17 r17Var, lyc lycVar) {
        htc M = htc.M(vxa.class);
        M.H = r17Var;
        M.I = lycVar;
        return M;
    }

    @Override // gtc
    public final void b(View view, htc htcVar, boolean z, suc sucVar, yuc yucVar) {
        wxa wxaVar = (wxa) view;
        Object obj = htcVar.H;
        if (obj instanceof fi7) {
            wxaVar.f((fi7) obj, z);
        } else if (obj instanceof r17) {
            r17 r17Var = (r17) obj;
            wxaVar.setTag(r17Var);
            wxaVar.f(r17Var.e, z);
        }
        Object obj2 = htcVar.I;
        if (obj2 instanceof lyc) {
            wxaVar.setNeedPlayMessageListener((lyc) obj2);
        }
        wxaVar.e(htcVar.e, false);
    }

    @Override // gtc
    public final boolean c(htc htcVar, htc htcVar2) {
        return htcVar.d == htcVar2.d && htcVar.H == htcVar2.H;
    }

    @Override // gtc
    public final View d(Context context, uo9 uo9Var, int i, h8c h8cVar) {
        wxa wxaVar = new wxa(0, h8cVar, context);
        wxaVar.setCheckForButtonPress(true);
        return wxaVar;
    }

    @Override // gtc
    public final boolean e(htc htcVar, htc htcVar2) {
        return htcVar.d == htcVar2.d && htcVar.H == htcVar2.H;
    }
}
