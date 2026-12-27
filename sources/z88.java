// default package

import java.util.HashMap;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class z88 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ b98 b;

    public /* synthetic */ z88(b98 b98Var, byte b) {
        this.a = b;
        this.b = b98Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        b98 b98Var = this.b;
        switch (b) {
            case 0:
                EditTextBoldCursor editTextBoldCursor = b98Var.q1;
                editTextBoldCursor.requestFocus();
                an.J3(editTextBoldCursor);
                break;
            case 1:
                n9b n9bVar = b98Var.m1;
                if (n9bVar != null) {
                    n9bVar.run();
                }
                b98Var.dismiss();
                break;
            default:
                int i = b98Var.a;
                String str = b98Var.k1.slug;
                HashMap hashMap = e88.a;
                ms7 b0 = ms7.b0(i);
                b0.a.b(new qq7(b0, str, (byte) 11));
                break;
        }
    }
}
