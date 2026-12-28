// default package

import android.view.View;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final /* synthetic */ class wb5 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fs7 b;

    public /* synthetic */ wb5(fs7 fs7Var, byte b) {
        this.a = b;
        this.b = fs7Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        fs7 fs7Var = this.b;
        switch (b) {
            case 0:
                fs7Var.dismiss();
                break;
            default:
                fs7Var.dismiss();
                break;
        }
    }
}
