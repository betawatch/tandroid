// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final /* synthetic */ class zb7 implements DialogInterface.OnCancelListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ef7 b;
    public final /* synthetic */ int c;

    public /* synthetic */ zb7(ef7 ef7Var, int i, byte b) {
        this.a = b;
        this.b = ef7Var;
        this.c = i;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        byte b = this.a;
        int i = this.c;
        ef7 ef7Var = this.b;
        switch (b) {
            case 0:
                ef7Var.getConnectionsManager().cancelRequest(i, true);
                break;
            default:
                ef7Var.getConnectionsManager().cancelRequest(i, true);
                break;
        }
    }
}
