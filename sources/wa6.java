// default package

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wa6 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cb6 b;

    public /* synthetic */ wa6(cb6 cb6Var, byte b) {
        this.a = b;
        this.b = cb6Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        cb6 cb6Var = this.b;
        byte b2 = 1;
        switch (b) {
            case 0:
                cb6Var.r.f();
                break;
            case 1:
                o8 o8Var = cb6Var.s;
                if (o8Var != null) {
                    o8Var.d(true);
                }
                cb6Var.r.a();
                break;
            case 2:
                cb6 cb6Var2 = this.b;
                String str = cb6Var2.b;
                boolean z = str != null && str.endsWith("?direct");
                Context context = cb6Var2.getContext();
                String M0 = kh6.M0(2131748908, null);
                String str2 = cb6Var2.b;
                String str3 = cb6Var2.K;
                if (str3 == null) {
                    str3 = kh6.M0(cb6Var2.I ? z ? 2131746173 : 2131746174 : 2131746171, null);
                }
                za6 za6Var = new za6(cb6Var2, context, M0, str2, str3);
                cb6Var2.F = za6Var;
                za6Var.y0();
                cb6Var2.F.show();
                o8 o8Var2 = cb6Var2.s;
                if (o8Var2 != null) {
                    o8Var2.d(true);
                    break;
                }
                break;
            default:
                o8 o8Var3 = cb6Var.s;
                if (o8Var3 != null) {
                    o8Var3.d(true);
                }
                e eVar = cb6Var.c;
                if (eVar.getParentActivity() != null) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(eVar.getParentActivity());
                    String M02 = kh6.M0(2131745686, null);
                    de deVar = alertDialog$Builder.a;
                    deVar.S = M02;
                    deVar.U = kh6.M0(2131745689, null);
                    alertDialog$Builder.j(kh6.M0(2131745687, null), new va6(cb6Var, b2));
                    alertDialog$Builder.g(kh6.M0(2131752563, null), null);
                    TextView textView = (TextView) deVar.d(-1);
                    if (textView != null) {
                        lxb.X(textView, nwb.q7, null);
                    }
                    alertDialog$Builder.o();
                    break;
                }
                break;
        }
    }
}
