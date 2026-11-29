// default package

import android.view.View;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final /* synthetic */ class w55 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pn7 b;

    public /* synthetic */ w55(pn7 pn7Var, byte b) {
        this.a = b;
        this.b = pn7Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        pn7 pn7Var = this.b;
        switch (b) {
            case 0:
                pn7Var.dismiss();
                break;
            default:
                pn7Var.dismiss();
                break;
        }
    }
}
