// default package

import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vg6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xg6 b;

    public /* synthetic */ vg6(xg6 xg6Var, byte b) {
        this.a = b;
        this.b = xg6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        xg6 xg6Var = this.b;
        switch (b) {
            case 0:
                l7 l7Var = xg6Var.c;
                l7Var.requestFocus();
                String str = xg6Var.L;
                if (str != null && str.length() > 1) {
                    String obj = l7Var.getText().toString();
                    int length = obj.length();
                    int i = 0;
                    while (i < length && obj.charAt(i) <= ' ') {
                        i++;
                    }
                    int length2 = xg6Var.L.length() + i;
                    l7Var.setSelection(Utilities.j(length2 + ((length2 < 0 || length2 >= obj.length() || obj.charAt(length2) != ' ') ? 0 : 1), obj.length(), 0), l7Var.getText().length());
                    break;
                } else {
                    l7Var.setSelection(0, l7Var.getText().length());
                    break;
                }
                break;
            case 1:
                xg6Var.p(true);
                break;
            case 2:
                xg6Var.n(false);
                break;
            default:
                l7 l7Var2 = xg6Var.c;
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
