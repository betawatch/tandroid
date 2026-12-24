// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class zoc extends gtc {
    static {
        gtc.h(new zoc());
    }

    public static htc i(int i, String str, String str2, String str3, xoc xocVar) {
        return j(i, str, str2, str3, xocVar, false, null, null);
    }

    public static htc j(int i, String str, String str2, String str3, View.OnClickListener onClickListener, boolean z, View.OnClickListener onClickListener2, a0 a0Var) {
        htc M = htc.M(zoc.class);
        M.d = i;
        M.m = str;
        M.n = str2;
        M.o = str3;
        M.E = onClickListener;
        M.e = z;
        M.F = onClickListener2;
        M.H = a0Var;
        return M;
    }

    @Override // gtc
    public final void b(View view, htc htcVar, boolean z, suc sucVar, yuc yucVar) {
        apc apcVar = (apc) view;
        CharSequence charSequence = htcVar.m;
        CharSequence charSequence2 = htcVar.n;
        CharSequence charSequence3 = htcVar.o;
        View.OnClickListener onClickListener = htcVar.E;
        boolean z2 = htcVar.e;
        View.OnClickListener onClickListener2 = htcVar.F;
        Object obj = htcVar.H;
        apcVar.a(charSequence, charSequence2, charSequence3, onClickListener, z2, onClickListener2, obj instanceof View.OnClickListener ? (View.OnClickListener) obj : null);
    }

    @Override // gtc
    public final boolean c(htc htcVar, htc htcVar2) {
        return TextUtils.equals(htcVar.m, htcVar2.m) && TextUtils.equals(htcVar.n, htcVar2.n) && TextUtils.equals(htcVar.o, htcVar2.o) && htcVar.F == htcVar2.F;
    }

    @Override // gtc
    public final View d(Context context, uo9 uo9Var, int i, h8c h8cVar) {
        return new apc(context, h8cVar);
    }

    @Override // gtc
    public final boolean e(htc htcVar, htc htcVar2) {
        return htcVar.d == htcVar2.d;
    }

    @Override // gtc
    public final boolean f() {
        return false;
    }
}
