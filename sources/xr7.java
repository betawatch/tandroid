// default package

import android.view.View;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xr7 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zs7 b;

    public /* synthetic */ xr7(zs7 zs7Var, byte b) {
        this.a = b;
        this.b = zs7Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        zs7 zs7Var = this.b;
        switch (b) {
            case 0:
                zs7Var.f1();
                break;
            default:
                zs7Var.finishPreviewFragment();
                break;
        }
    }
}
