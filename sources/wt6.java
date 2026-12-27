// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wt6 implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ au6 b;

    public /* synthetic */ wt6(au6 au6Var, byte b) {
        this.a = b;
        this.b = au6Var;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        au6 au6Var = this.b;
        switch (b) {
            case 0:
                au6Var.y0.finishFragment();
                break;
            case 1:
                au6Var.y0.finishFragment();
                break;
            case 2:
                au6Var.y0.finishFragment();
                break;
            default:
                au6Var.y0.finishFragment();
                break;
        }
    }
}
