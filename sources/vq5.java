// default package

import android.view.View;
import java.io.Serializable;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vq5 implements cge, dge {
    public final /* synthetic */ wq5 a;

    public /* synthetic */ vq5(wq5 wq5Var) {
        this.a = wq5Var;
    }

    @Override // dge
    public final Boolean e(zae zaeVar, View view, Integer num, Float f, Float f2) {
        int i = zaeVar.d;
        boolean z = false;
        if (i != 0) {
            wq5 wq5Var = this.a;
            String str = (String) wq5Var.c.get(i - 1);
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, wq5Var.b, wq5Var.getContext());
            String M0 = oo6.M0(2131751977, null);
            df dfVar = alertDialog$Builder.a;
            dfVar.V = M0;
            dfVar.X = oo6.a0(null, null, 2131751975, str);
            alertDialog$Builder.j(oo6.M0(2131751978, null), new i04(wq5Var, str, (byte) 11));
            alertDialog$Builder.g(oo6.M0(2131752532, null), null);
            dfVar.show();
            z = true;
        }
        return Boolean.valueOf(z);
    }

    @Override // cge
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        int i = ((zae) obj).d;
        wq5 wq5Var = this.a;
        if (i == 0) {
            dr5 a = dr5.a(wq5Var.a);
            a.f.clear();
            a.d();
            wq5Var.f.O(true);
            return;
        }
        ege egeVar = wq5Var.h;
        if (egeVar != null) {
            egeVar.a((String) wq5Var.c.get(i - 1));
        }
    }
}
