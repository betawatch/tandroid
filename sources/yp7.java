// default package

import android.view.View;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class yp7 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wq7 b;

    public /* synthetic */ yp7(wq7 wq7Var, byte b) {
        this.a = b;
        this.b = wq7Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        wq7 wq7Var = this.b;
        switch (b) {
            case 0:
                wq7Var.g1();
                break;
            default:
                wq7Var.finishPreviewFragment();
                break;
        }
    }
}
