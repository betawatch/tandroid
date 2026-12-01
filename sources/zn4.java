// default package

import android.view.View;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zn4 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jo4 b;

    public /* synthetic */ zn4(jo4 jo4Var, byte b) {
        this.a = b;
        this.b = jo4Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        jo4 jo4Var = this.b;
        switch (b) {
            case 0:
                jo4Var.f();
                break;
            case 1:
                jo4Var.f();
                break;
            default:
                jo4Var.f();
                break;
        }
    }
}
