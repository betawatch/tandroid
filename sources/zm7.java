// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final /* synthetic */ class zm7 implements DialogInterface.OnCancelListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kq7 b;
    public final /* synthetic */ int c;

    public /* synthetic */ zm7(kq7 kq7Var, int i, byte b) {
        this.a = b;
        this.b = kq7Var;
        this.c = i;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        byte b = this.a;
        int i = this.c;
        kq7 kq7Var = this.b;
        switch (b) {
            case 0:
                kq7Var.getConnectionsManager().cancelRequest(i, true);
                break;
            default:
                kq7Var.getConnectionsManager().cancelRequest(i, true);
                break;
        }
    }
}
