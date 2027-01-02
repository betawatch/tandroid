// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.view.View;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class yf9 extends yef {
    public static final /* synthetic */ int b = 0;

    static {
        yef.h(new yf9());
    }

    @Override // yef
    public final void b(View view, zef zefVar, boolean z, jgf jgfVar, ogf ogfVar) {
        zf9 zf9Var = (zf9) view;
        em0 em0Var = (em0) zefVar.H;
        zh9 zh9Var = (zh9) zefVar.I;
        kg9 kg9Var = zf9Var.d;
        boolean z2 = zf9Var.f != em0Var;
        zf9Var.f = em0Var;
        zf9Var.h = zh9Var;
        oic oicVar = em0Var.b;
        if (oicVar instanceof ejc) {
            ejc ejcVar = (ejc) oicVar;
            zf9Var.c.a(ejcVar.open ? 0.0f : 1.0f);
            SpannableStringBuilder r = gqg.r(ejcVar.title, null, true);
            if (!em0Var.s) {
                em0Var.s = true;
                em0Var.r = r.length() == 0 || (gqg.q(0, r.length(), r) & 1) != 0;
            }
            kg9Var.setAutoBold(em0Var.r);
            if (z2 || !String.valueOf(kg9Var.getText()).equals(gqg.l(ejcVar.title))) {
                kg9Var.setTextSilently(r);
                kg9Var.f();
            }
        }
    }

    @Override // yef
    public final View d(Context context, a89 a89Var, int i, ave aveVar) {
        return new zf9(context, aveVar);
    }

    @Override // yef
    public final boolean f() {
        return false;
    }
}
