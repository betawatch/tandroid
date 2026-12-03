// default package

import android.view.View;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class z6 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ a8 b;

    public /* synthetic */ z6(a8 a8Var, byte b) {
        this.a = b;
        this.b = a8Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        a8 a8Var = this.b;
        switch (b) {
            case 0:
                a8Var.b();
                break;
            default:
                a8Var.b();
                break;
        }
    }
}
