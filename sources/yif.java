// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class yif extends zef {
    static {
        zef.h(new yif());
    }

    public static aff i(TLObject tLObject, String str, CharSequence charSequence, boolean z) {
        aff M = aff.M(yif.class);
        M.H = tLObject;
        M.y = tLObject instanceof s8d ? ((s8d) tLObject).id : tLObject instanceof iqb ? -((iqb) tLObject).id : 0L;
        M.m = str;
        if (z) {
            charSequence = rf6.M0(2131750413, null);
        }
        M.n = charSequence;
        M.e = z;
        return M;
    }

    @Override // zef
    public final void b(View view, aff affVar, boolean z, kgf kgfVar, pgf pgfVar) {
        xif xifVar = (xif) view;
        xifVar.getClass();
        int i = ave.s6;
        wue wueVar = xifVar.f0;
        int u0 = ave.u0(i, wueVar);
        int u02 = ave.u0(ave.Rl, wueVar);
        if (affVar.e) {
            u0 = u02;
        }
        xifVar.e0 = true;
        xifVar.U = u0;
        xifVar.V = u02;
        boolean z2 = affVar.H == null;
        xifVar.h0 = z2;
        if (z2 && xifVar.g0 == null) {
            xifVar.g0 = bjf.m(xifVar.getContext(), wueVar);
        }
        xifVar.e(affVar.H, affVar.m, affVar.n, z);
    }

    @Override // zef
    public final boolean c(aff affVar, aff affVar2) {
        return affVar.y == affVar2.y && affVar.e == affVar2.e && TextUtils.equals(affVar.n, affVar2.n);
    }

    @Override // zef
    public final View d(Context context, rb9 rb9Var, int i, wue wueVar) {
        return new xif(context, wueVar);
    }

    @Override // zef
    public final boolean e(aff affVar, aff affVar2) {
        return affVar.y == affVar2.y;
    }
}
