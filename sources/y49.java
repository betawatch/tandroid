// default package

import android.content.Context;
import android.view.View;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class y49 extends xkc {
    public static final /* synthetic */ int b = 0;

    static {
        xkc.h(new y49());
    }

    @Override // xkc
    public final void b(View view, ykc ykcVar, boolean z, jmc jmcVar, pmc pmcVar) {
        ud6 ud6Var = (ud6) view;
        ud6Var.setGravity(ykcVar.A);
        Object obj = ykcVar.I;
        if (obj instanceof Integer) {
            int intValue = ((Integer) obj).intValue();
            Object obj2 = ykcVar.H;
            r1c.X(ud6Var, intValue, obj2 instanceof k0c ? (k0c) obj2 : null);
        } else {
            q1c q1cVar = r1c.a;
            ud6Var.setTag(R.id.theme_bind, null);
            ud6Var.setTextColor((int) ykcVar.C);
        }
        ud6Var.setTextSize(1, ykcVar.B);
        ud6Var.setTypeface(ykcVar.r ? bm.o() : null);
        int i = ykcVar.i;
        ud6Var.setPadding(i, 0, i, ykcVar.k);
        ud6Var.setText(ykcVar.m);
    }

    @Override // xkc
    public final View d(Context context, bi9 bi9Var, int i, k0c k0cVar) {
        return new h31(context, null, (byte) 7);
    }
}
