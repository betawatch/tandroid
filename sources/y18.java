// default package

import java.util.HashMap;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class y18 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ a28 b;

    public /* synthetic */ y18(a28 a28Var, byte b) {
        this.a = b;
        this.b = a28Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        a28 a28Var = this.b;
        switch (b) {
            case 0:
                EditTextBoldCursor editTextBoldCursor = a28Var.n1;
                editTextBoldCursor.requestFocus();
                bm.H3(editTextBoldCursor);
                break;
            case 1:
                a1b a1bVar = a28Var.j1;
                if (a1bVar != null) {
                    a1bVar.run();
                }
                a28Var.dismiss();
                break;
            default:
                int i = a28Var.a;
                String str = a28Var.h1.slug;
                HashMap hashMap = d18.a;
                zl7 a0 = zl7.a0(i);
                a0.a.b(new fl7(a0, str, (byte) 1));
                break;
        }
    }
}
