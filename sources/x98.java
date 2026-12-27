// default package

import java.util.HashMap;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class x98 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ z98 b;

    public /* synthetic */ x98(z98 z98Var, byte b) {
        this.a = b;
        this.b = z98Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        z98 z98Var = this.b;
        switch (b) {
            case 0:
                EditTextBoldCursor editTextBoldCursor = z98Var.q1;
                editTextBoldCursor.requestFocus();
                an.J3(editTextBoldCursor);
                break;
            case 1:
                mab mabVar = z98Var.m1;
                if (mabVar != null) {
                    mabVar.run();
                }
                z98Var.dismiss();
                break;
            default:
                int i = z98Var.a;
                String str = z98Var.k1.slug;
                HashMap hashMap = b98.a;
                at7 b0 = at7.b0(i);
                b0.a.b(new vq7(b0, str, (byte) 12));
                break;
        }
    }
}
