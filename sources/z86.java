// default package

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class z86 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ f96 b;

    public /* synthetic */ z86(f96 f96Var, byte b) {
        this.a = b;
        this.b = f96Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        f96 f96Var = this.b;
        byte b2 = 1;
        switch (b) {
            case 0:
                f96Var.r.h();
                break;
            case 1:
                m8 m8Var = f96Var.s;
                if (m8Var != null) {
                    m8Var.d(true);
                }
                f96Var.r.b();
                break;
            case 2:
                f96 f96Var2 = this.b;
                String str = f96Var2.b;
                boolean z = str != null && str.endsWith("?direct");
                Context context = f96Var2.getContext();
                String M0 = of6.M0(2131748916, null);
                String str2 = f96Var2.b;
                String str3 = f96Var2.K;
                if (str3 == null) {
                    str3 = of6.M0(f96Var2.I ? z ? 2131746221 : 2131746222 : 2131746219, null);
                }
                c96 c96Var = new c96(f96Var2, context, M0, str2, str3);
                f96Var2.F = c96Var;
                c96Var.y0();
                f96Var2.F.show();
                m8 m8Var2 = f96Var2.s;
                if (m8Var2 != null) {
                    m8Var2.d(true);
                    break;
                }
                break;
            default:
                m8 m8Var3 = f96Var.s;
                if (m8Var3 != null) {
                    m8Var3.d(true);
                }
                e eVar = f96Var.c;
                if (eVar.getParentActivity() != null) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(eVar.getParentActivity());
                    String M02 = of6.M0(2131745737, null);
                    pd pdVar = alertDialog$Builder.a;
                    pdVar.S = M02;
                    pdVar.U = of6.M0(2131745740, null);
                    alertDialog$Builder.j(of6.M0(2131745738, null), new y86(f96Var, b2));
                    alertDialog$Builder.g(of6.M0(2131752562, null), null);
                    TextView textView = (TextView) pdVar.c(-1);
                    if (textView != null) {
                        uub.X(textView, wtb.q7, null);
                    }
                    alertDialog$Builder.o();
                    break;
                }
                break;
        }
    }
}
