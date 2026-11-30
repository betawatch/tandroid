// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final /* synthetic */ class xa7 implements DialogInterface.OnCancelListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ce7 b;
    public final /* synthetic */ int c;

    public /* synthetic */ xa7(ce7 ce7Var, int i, byte b) {
        this.a = b;
        this.b = ce7Var;
        this.c = i;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        byte b = this.a;
        int i = this.c;
        ce7 ce7Var = this.b;
        switch (b) {
            case 0:
                ce7Var.getConnectionsManager().cancelRequest(i, true);
                break;
            default:
                ce7Var.getConnectionsManager().cancelRequest(i, true);
                break;
        }
    }
}
