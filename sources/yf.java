// default package

import android.content.DialogInterface;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class yf implements DialogInterface.OnCancelListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ yf(int i, int[] iArr, b76 b76Var) {
        this.a = (byte) 1;
        this.b = i;
        this.c = iArr;
        this.d = b76Var;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        byte b = this.a;
        Object obj = this.d;
        int i = this.b;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                pn1 pn1Var = (pn1) obj;
                for (int i2 : (int[]) obj2) {
                    if (i2 != 0) {
                        ConnectionsManager.getInstance(i).cancelRequest(i2, true);
                    }
                }
                if (pn1Var != null) {
                    pn1Var.run();
                    break;
                }
                break;
            case 1:
                b76 b76Var = (b76) obj;
                String str = LaunchActivity.D1;
                ConnectionsManager.getInstance(i).cancelRequest(((int[]) obj2)[0], true);
                if (b76Var != null) {
                    b76Var.run();
                    break;
                }
                break;
            default:
                ((li7) obj2).getConnectionsManager().cancelRequest(i, true);
                ((e) obj).setVisibleDialog(null);
                break;
        }
    }

    public /* synthetic */ yf(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }
}
