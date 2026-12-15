// default package

import java.util.HashMap;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class z18 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ b28 b;

    public /* synthetic */ z18(b28 b28Var, byte b) {
        this.a = b;
        this.b = b28Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        b28 b28Var = this.b;
        switch (b) {
            case 0:
                EditTextBoldCursor editTextBoldCursor = b28Var.n1;
                editTextBoldCursor.requestFocus();
                bm.H3(editTextBoldCursor);
                break;
            case 1:
                b1b b1bVar = b28Var.j1;
                if (b1bVar != null) {
                    b1bVar.run();
                }
                b28Var.dismiss();
                break;
            default:
                int i = b28Var.a;
                String str = b28Var.h1.slug;
                HashMap hashMap = e18.a;
                am7 a0 = am7.a0(i);
                a0.a.b(new gl7(a0, str, (byte) 1));
                break;
        }
    }
}
