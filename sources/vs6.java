// default package

import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vs6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ys6 b;

    public /* synthetic */ vs6(ys6 ys6Var, byte b) {
        this.a = b;
        this.b = ys6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ys6 ys6Var = this.b;
        switch (b) {
            case 0:
                n7 n7Var = ys6Var.c;
                n7Var.requestFocus();
                String str = ys6Var.O;
                if (str != null && str.length() > 1) {
                    String obj = n7Var.getText().toString();
                    int length = obj.length();
                    int i = 0;
                    while (i < length && obj.charAt(i) <= ' ') {
                        i++;
                    }
                    int length2 = ys6Var.O.length() + i;
                    n7Var.setSelection(Utilities.j(length2 + ((length2 < 0 || length2 >= obj.length() || obj.charAt(length2) != ' ') ? 0 : 1), obj.length(), 0), n7Var.getText().length());
                    break;
                } else {
                    n7Var.setSelection(0, n7Var.getText().length());
                    break;
                }
                break;
            case 1:
                ys6Var.p(true);
                break;
            case 2:
                ys6Var.n(false);
                break;
            default:
                n7 n7Var2 = ys6Var.c;
                if (n7Var2 != null) {
                    n7Var2.requestFocus();
                    n7Var2.setSelection(n7Var2.length());
                    an.J3(n7Var2);
                    break;
                }
                break;
        }
    }
}
