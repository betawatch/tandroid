// default package

import android.view.View;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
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
