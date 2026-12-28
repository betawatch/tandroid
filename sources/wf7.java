// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class wf7 implements DialogInterface.OnCancelListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gj7 b;
    public final /* synthetic */ int c;

    public /* synthetic */ wf7(gj7 gj7Var, int i, byte b) {
        this.a = b;
        this.b = gj7Var;
        this.c = i;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        byte b = this.a;
        int i = this.c;
        gj7 gj7Var = this.b;
        switch (b) {
            case 0:
                gj7Var.getConnectionsManager().cancelRequest(i, true);
                break;
            default:
                gj7Var.getConnectionsManager().cancelRequest(i, true);
                break;
        }
    }
}
