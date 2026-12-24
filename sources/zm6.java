// default package

import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zm6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cn6 b;

    public /* synthetic */ zm6(cn6 cn6Var, byte b) {
        this.a = b;
        this.b = cn6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        cn6 cn6Var = this.b;
        switch (b) {
            case 0:
                n7 n7Var = cn6Var.c;
                n7Var.requestFocus();
                String str = cn6Var.L;
                if (str != null && str.length() > 1) {
                    String obj = n7Var.getText().toString();
                    int length = obj.length();
                    int i = 0;
                    while (i < length && obj.charAt(i) <= ' ') {
                        i++;
                    }
                    int length2 = cn6Var.L.length() + i;
                    n7Var.setSelection(Utilities.j(length2 + ((length2 < 0 || length2 >= obj.length() || obj.charAt(length2) != ' ') ? 0 : 1), obj.length(), 0), n7Var.getText().length());
                    break;
                } else {
                    n7Var.setSelection(0, n7Var.getText().length());
                    break;
                }
                break;
            case 1:
                cn6Var.p(true);
                break;
            case 2:
                cn6Var.n(false);
                break;
            default:
                n7 n7Var2 = cn6Var.c;
                if (n7Var2 != null) {
                    n7Var2.requestFocus();
                    n7Var2.setSelection(n7Var2.length());
                    bm.I3(n7Var2);
                    break;
                }
                break;
        }
    }
}
