// default package

import android.view.View;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class yg6 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gh6 b;

    public /* synthetic */ yg6(gh6 gh6Var, byte b) {
        this.a = b;
        this.b = gh6Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        gh6 gh6Var = this.b;
        switch (b) {
            case 0:
                o8 o8Var = gh6Var.s;
                if (o8Var != null) {
                    o8Var.d(true);
                }
                gh6Var.r.a();
                break;
            case 1:
                gh6Var.g();
                break;
            case 2:
                o8 o8Var2 = gh6Var.s;
                if (o8Var2 != null) {
                    o8Var2.d(true);
                }
                gh6Var.d();
                break;
            default:
                gh6Var.r.f();
                break;
        }
    }
}
