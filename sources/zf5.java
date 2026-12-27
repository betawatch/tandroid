// default package

import android.view.View;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zf5 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xy7 b;

    public /* synthetic */ zf5(xy7 xy7Var, byte b) {
        this.a = b;
        this.b = xy7Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        xy7 xy7Var = this.b;
        switch (b) {
            case 0:
                xy7Var.dismiss();
                break;
            default:
                xy7Var.dismiss();
                break;
        }
    }
}
