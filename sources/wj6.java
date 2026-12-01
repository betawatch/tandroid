// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wj6 implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bk6 b;

    public /* synthetic */ wj6(bk6 bk6Var, byte b) {
        this.a = b;
        this.b = bk6Var;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        bk6 bk6Var = this.b;
        switch (b) {
            case 0:
                bk6Var.v0.finishFragment();
                break;
            default:
                bk6Var.v0.finishFragment();
                break;
        }
    }
}
