// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class vmc extends yqc {
    static {
        yqc.h(new vmc());
    }

    public static zqc i(int i, String str, String str2, String str3, tmc tmcVar) {
        return j(i, str, str2, str3, tmcVar, false, null, null);
    }

    public static zqc j(int i, String str, String str2, String str3, View.OnClickListener onClickListener, boolean z, View.OnClickListener onClickListener2, a0 a0Var) {
        zqc M = zqc.M(vmc.class);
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

    @Override // yqc
    public final void b(View view, zqc zqcVar, boolean z, ksc kscVar, qsc qscVar) {
        wmc wmcVar = (wmc) view;
        CharSequence charSequence = zqcVar.m;
        CharSequence charSequence2 = zqcVar.n;
        CharSequence charSequence3 = zqcVar.o;
        View.OnClickListener onClickListener = zqcVar.E;
        boolean z2 = zqcVar.e;
        View.OnClickListener onClickListener2 = zqcVar.F;
        Object obj = zqcVar.H;
        wmcVar.a(charSequence, charSequence2, charSequence3, onClickListener, z2, onClickListener2, obj instanceof View.OnClickListener ? (View.OnClickListener) obj : null);
    }

    @Override // yqc
    public final boolean c(zqc zqcVar, zqc zqcVar2) {
        return TextUtils.equals(zqcVar.m, zqcVar2.m) && TextUtils.equals(zqcVar.n, zqcVar2.n) && TextUtils.equals(zqcVar.o, zqcVar2.o) && zqcVar.F == zqcVar2.F;
    }

    @Override // yqc
    public final View d(Context context, bn9 bn9Var, int i, f6c f6cVar) {
        return new wmc(context, f6cVar);
    }

    @Override // yqc
    public final boolean e(zqc zqcVar, zqc zqcVar2) {
        return zqcVar.d == zqcVar2.d;
    }

    @Override // yqc
    public final boolean f() {
        return false;
    }
}
