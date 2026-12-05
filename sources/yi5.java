// default package

import android.view.View;
import java.io.Serializable;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class yi5 implements dkc, ekc {
    public final /* synthetic */ zi5 a;

    public /* synthetic */ yi5(zi5 zi5Var) {
        this.a = zi5Var;
    }

    @Override // ekc
    public final Boolean e(rfc rfcVar, View view, Integer num, Float f, Float f2) {
        int i = rfcVar.d;
        boolean z = false;
        if (i != 0) {
            zi5 zi5Var = this.a;
            String str = (String) zi5Var.c.get(i - 1);
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, zi5Var.b, zi5Var.getContext());
            String M0 = ag6.M0(2131752011, null);
            qd qdVar = alertDialog$Builder.a;
            qdVar.S = M0;
            qdVar.U = ag6.a0(null, null, 2131752009, str);
            alertDialog$Builder.j(ag6.M0(2131752012, null), new y54(zi5Var, str, (byte) 8));
            alertDialog$Builder.g(ag6.M0(2131752562, null), null);
            qdVar.show();
            z = true;
        }
        return Boolean.valueOf(z);
    }

    @Override // dkc
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        int i = ((rfc) obj).d;
        zi5 zi5Var = this.a;
        if (i == 0) {
            gj5 a = gj5.a(zi5Var.a);
            a.f.clear();
            a.d();
            zi5Var.f.O(true);
            return;
        }
        fkc fkcVar = zi5Var.h;
        if (fkcVar != null) {
            fkcVar.a((String) zi5Var.c.get(i - 1));
        }
    }
}
