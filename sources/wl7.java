// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class wl7 implements DialogInterface.OnCancelListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ep7 b;
    public final /* synthetic */ int c;

    public /* synthetic */ wl7(ep7 ep7Var, int i, byte b) {
        this.a = b;
        this.b = ep7Var;
        this.c = i;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        byte b = this.a;
        int i = this.c;
        ep7 ep7Var = this.b;
        switch (b) {
            case 0:
                ep7Var.getConnectionsManager().cancelRequest(i, true);
                break;
            default:
                ep7Var.getConnectionsManager().cancelRequest(i, true);
                break;
        }
    }
}
