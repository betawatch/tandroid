// default package

import java.util.HashMap;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class y38 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ a48 b;

    public /* synthetic */ y38(a48 a48Var, byte b) {
        this.a = b;
        this.b = a48Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        a48 a48Var = this.b;
        switch (b) {
            case 0:
                EditTextBoldCursor editTextBoldCursor = a48Var.q1;
                editTextBoldCursor.requestFocus();
                nm.J3(editTextBoldCursor);
                break;
            case 1:
                f1b f1bVar = a48Var.m1;
                if (f1bVar != null) {
                    f1bVar.run();
                }
                a48Var.dismiss();
                break;
            default:
                int i = a48Var.a;
                String str = a48Var.k1.slug;
                HashMap hashMap = d38.a;
                cn7 c0 = cn7.c0(i);
                c0.a.b(new fk7(c0, str, (byte) 14));
                break;
        }
    }
}
