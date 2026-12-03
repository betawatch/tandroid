// default package

import android.view.View;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zp7 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xq7 b;

    public /* synthetic */ zp7(xq7 xq7Var, byte b) {
        this.a = b;
        this.b = xq7Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        xq7 xq7Var = this.b;
        switch (b) {
            case 0:
                xq7Var.g1();
                break;
            default:
                xq7Var.finishPreviewFragment();
                break;
        }
    }
}
