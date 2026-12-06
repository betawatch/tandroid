// default package

import java.util.HashMap;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class zz7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ b08 b;

    public /* synthetic */ zz7(b08 b08Var, byte b) {
        this.a = b;
        this.b = b08Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        b08 b08Var = this.b;
        switch (b) {
            case 0:
                EditTextBoldCursor editTextBoldCursor = b08Var.n1;
                editTextBoldCursor.requestFocus();
                ul.G3(editTextBoldCursor);
                break;
            case 1:
                yya yyaVar = b08Var.j1;
                if (yyaVar != null) {
                    yyaVar.run();
                }
                b08Var.dismiss();
                break;
            default:
                int i = b08Var.a;
                String str = b08Var.h1.slug;
                HashMap hashMap = jz7.a;
                gk7 a0 = gk7.a0(i);
                a0.a.b(new od7(a0, str, (byte) 28));
                break;
        }
    }
}
