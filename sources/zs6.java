// default package

import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class zs6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ct6 b;

    public /* synthetic */ zs6(ct6 ct6Var, byte b) {
        this.a = b;
        this.b = ct6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ct6 ct6Var = this.b;
        switch (b) {
            case 0:
                n7 n7Var = ct6Var.c;
                n7Var.requestFocus();
                String str = ct6Var.O;
                if (str != null && str.length() > 1) {
                    String obj = n7Var.getText().toString();
                    int length = obj.length();
                    int i = 0;
                    while (i < length && obj.charAt(i) <= ' ') {
                        i++;
                    }
                    int length2 = ct6Var.O.length() + i;
                    n7Var.setSelection(Utilities.j(length2 + ((length2 < 0 || length2 >= obj.length() || obj.charAt(length2) != ' ') ? 0 : 1), obj.length(), 0), n7Var.getText().length());
                    break;
                } else {
                    n7Var.setSelection(0, n7Var.getText().length());
                    break;
                }
                break;
            case 1:
                ct6Var.p(true);
                break;
            case 2:
                ct6Var.n(false);
                break;
            default:
                n7 n7Var2 = ct6Var.c;
                if (n7Var2 != null) {
                    n7Var2.requestFocus();
                    n7Var2.setSelection(n7Var2.length());
                    cn.I3(n7Var2);
                    break;
                }
                break;
        }
    }
}
