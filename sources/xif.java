// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class xif extends yef {
    static {
        yef.h(new xif());
    }

    public static zef i(TLObject tLObject, String str, CharSequence charSequence, boolean z) {
        zef M = zef.M(xif.class);
        M.H = tLObject;
        M.y = tLObject instanceof w8d ? ((w8d) tLObject).id : tLObject instanceof jlb ? -((jlb) tLObject).id : 0L;
        M.m = str;
        if (z) {
            charSequence = md6.M0(2131750413, null);
        }
        M.n = charSequence;
        M.e = z;
        return M;
    }

    @Override // yef
    public final void b(View view, zef zefVar, boolean z, jgf jgfVar, ogf ogfVar) {
        wif wifVar = (wif) view;
        wifVar.getClass();
        int i = eve.s6;
        ave aveVar = wifVar.f0;
        int u0 = eve.u0(i, aveVar);
        int u02 = eve.u0(eve.Rl, aveVar);
        if (zefVar.e) {
            u0 = u02;
        }
        wifVar.e0 = true;
        wifVar.U = u0;
        wifVar.V = u02;
        boolean z2 = zefVar.H == null;
        wifVar.h0 = z2;
        if (z2 && wifVar.g0 == null) {
            wifVar.g0 = ajf.m(wifVar.getContext(), aveVar);
        }
        wifVar.e(zefVar.H, zefVar.m, zefVar.n, z);
    }

    @Override // yef
    public final boolean c(zef zefVar, zef zefVar2) {
        return zefVar.y == zefVar2.y && zefVar.e == zefVar2.e && TextUtils.equals(zefVar.n, zefVar2.n);
    }

    @Override // yef
    public final View d(Context context, a89 a89Var, int i, ave aveVar) {
        return new wif(context, aveVar);
    }

    @Override // yef
    public final boolean e(zef zefVar, zef zefVar2) {
        return zefVar.y == zefVar2.y;
    }
}
