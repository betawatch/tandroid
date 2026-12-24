// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class z91 implements DialogInterface.OnCancelListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ta1 b;
    public final /* synthetic */ int c;

    public /* synthetic */ z91(ta1 ta1Var, int i, byte b) {
        this.a = b;
        this.b = ta1Var;
        this.c = i;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        byte b = this.a;
        int i = this.c;
        ta1 ta1Var = this.b;
        switch (b) {
            case 0:
                ta1Var.getConnectionsManager().cancelRequest(i, true);
                break;
            default:
                ta1Var.getConnectionsManager().cancelRequest(i, true);
                break;
        }
    }
}
