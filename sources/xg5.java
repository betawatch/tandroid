// default package

import android.view.View;
import java.io.Serializable;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xg5 implements lgc, mgc {
    public final /* synthetic */ yg5 a;

    public /* synthetic */ xg5(yg5 yg5Var) {
        this.a = yg5Var;
    }

    @Override // mgc
    public final Boolean e(acc accVar, View view, Integer num, Float f, Float f2) {
        int i = accVar.d;
        boolean z = false;
        if (i != 0) {
            yg5 yg5Var = this.a;
            String str = (String) yg5Var.c.get(i - 1);
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, yg5Var.b, yg5Var.getContext());
            String M0 = xd6.M0(2131752011, null);
            id idVar = alertDialog$Builder.a;
            idVar.S = M0;
            idVar.U = xd6.a0(null, null, 2131752009, str);
            alertDialog$Builder.j(xd6.M0(2131752012, null), new g44(yg5Var, str, (byte) 8));
            alertDialog$Builder.g(xd6.M0(2131752562, null), null);
            idVar.show();
            z = true;
        }
        return Boolean.valueOf(z);
    }

    @Override // lgc
    public final void f(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        int i = ((acc) obj).d;
        yg5 yg5Var = this.a;
        if (i == 0) {
            fh5 a = fh5.a(yg5Var.a);
            a.f.clear();
            a.d();
            yg5Var.f.O(true);
            return;
        }
        ngc ngcVar = yg5Var.h;
        if (ngcVar != null) {
            ngcVar.a((String) yg5Var.c.get(i - 1));
        }
    }
}
