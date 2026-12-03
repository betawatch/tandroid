// default package

import android.view.View;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final /* synthetic */ class v75 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lp7 b;

    public /* synthetic */ v75(lp7 lp7Var, byte b) {
        this.a = b;
        this.b = lp7Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        lp7 lp7Var = this.b;
        switch (b) {
            case 0:
                lp7Var.dismiss();
                break;
            default:
                lp7Var.dismiss();
                break;
        }
    }
}
