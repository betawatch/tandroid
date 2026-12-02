// default package

import android.view.View;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
