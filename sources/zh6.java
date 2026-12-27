// default package

import android.view.View;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zh6 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hi6 b;

    public /* synthetic */ zh6(hi6 hi6Var, byte b) {
        this.a = b;
        this.b = hi6Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        hi6 hi6Var = this.b;
        switch (b) {
            case 0:
                o8 o8Var = hi6Var.s;
                if (o8Var != null) {
                    o8Var.d(true);
                }
                hi6Var.r.a();
                break;
            case 1:
                hi6Var.g();
                break;
            case 2:
                o8 o8Var2 = hi6Var.s;
                if (o8Var2 != null) {
                    o8Var2.d(true);
                }
                hi6Var.d();
                break;
            default:
                hi6Var.r.e();
                break;
        }
    }
}
