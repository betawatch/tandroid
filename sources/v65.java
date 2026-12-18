// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class v65 extends yqc {
    public static final /* synthetic */ int b = 0;

    static {
        yqc.h(new v65());
    }

    @Override // yqc
    public final void b(View view, zqc zqcVar, boolean z, ksc kscVar, qsc qscVar) {
        yja yjaVar = (yja) view;
        pq2 pq2Var = zqcVar.l;
        CharSequence charSequence = zqcVar.m;
        CharSequence charSequence2 = zqcVar.n;
        yjaVar.x.setVisibility(8);
        yjaVar.L = null;
        yjaVar.M = null;
        xf0 xf0Var = yjaVar.c;
        xf0Var.setRoundRadius(cm.M(20.0f));
        xf0Var.setImageDrawable(pq2Var);
        zg0 zg0Var = yjaVar.d;
        zg0Var.k(charSequence);
        boolean[] zArr = yjaVar.s;
        zArr[0] = false;
        yjaVar.setSubtitle(charSequence2);
        m7c.W(yjaVar.e, zArr[0] ? j6c.h5 : j6c.l5, yjaVar.a);
        ck2 ck2Var = yjaVar.w;
        if (ck2Var != null) {
            ck2Var.setAlpha(1.0f);
        }
        zg0Var.i(null);
        yjaVar.setDivider(z);
    }

    @Override // yqc
    public final View d(Context context, bn9 bn9Var, int i, f6c f6cVar) {
        yja yjaVar = new yja(context, false, false, f6cVar, false);
        yjaVar.setCellBackgroundVisible(false);
        return yjaVar;
    }
}
