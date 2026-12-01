// default package

import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class yi6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ aj6 b;

    public /* synthetic */ yi6(aj6 aj6Var, byte b) {
        this.a = b;
        this.b = aj6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        aj6 aj6Var = this.b;
        switch (b) {
            case 0:
                l7 l7Var = aj6Var.c;
                l7Var.requestFocus();
                String str = aj6Var.L;
                if (str != null && str.length() > 1) {
                    String obj = l7Var.getText().toString();
                    int length = obj.length();
                    int i = 0;
                    while (i < length && obj.charAt(i) <= ' ') {
                        i++;
                    }
                    int length2 = aj6Var.L.length() + i;
                    l7Var.setSelection(Utilities.j(length2 + ((length2 < 0 || length2 >= obj.length() || obj.charAt(length2) != ' ') ? 0 : 1), obj.length(), 0), l7Var.getText().length());
                    break;
                } else {
                    l7Var.setSelection(0, l7Var.getText().length());
                    break;
                }
                break;
            case 1:
                aj6Var.p(true);
                break;
            case 2:
                aj6Var.n(false);
                break;
            default:
                l7 l7Var2 = aj6Var.c;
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
