// default package

import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xi6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zi6 b;

    public /* synthetic */ xi6(zi6 zi6Var, byte b) {
        this.a = b;
        this.b = zi6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        zi6 zi6Var = this.b;
        switch (b) {
            case 0:
                l7 l7Var = zi6Var.c;
                l7Var.requestFocus();
                String str = zi6Var.L;
                if (str != null && str.length() > 1) {
                    String obj = l7Var.getText().toString();
                    int length = obj.length();
                    int i = 0;
                    while (i < length && obj.charAt(i) <= ' ') {
                        i++;
                    }
                    int length2 = zi6Var.L.length() + i;
                    l7Var.setSelection(Utilities.j(length2 + ((length2 < 0 || length2 >= obj.length() || obj.charAt(length2) != ' ') ? 0 : 1), obj.length(), 0), l7Var.getText().length());
                    break;
                } else {
                    l7Var.setSelection(0, l7Var.getText().length());
                    break;
                }
                break;
            case 1:
                zi6Var.p(true);
                break;
            case 2:
                zi6Var.n(false);
                break;
            default:
                l7 l7Var2 = zi6Var.c;
                if (l7Var2 != null) {
                    l7Var2.requestFocus();
                    l7Var2.setSelection(l7Var2.length());
                    gl.F3(l7Var2);
                    break;
                }
                break;
        }
    }
}
