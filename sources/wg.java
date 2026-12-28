// default package

import android.content.DialogInterface;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wg implements DialogInterface.OnCancelListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ wg(int i, int[] iArr, j66 j66Var) {
        this.a = (byte) 1;
        this.b = i;
        this.c = iArr;
        this.d = j66Var;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        byte b = this.a;
        int i = this.b;
        Object obj = this.d;
        Object obj2 = this.c;
        byte b2 = 1;
        switch (b) {
            case 0:
                gn1 gn1Var = (gn1) obj;
                for (int i2 : (int[]) obj2) {
                    if (i2 != 0) {
                        ConnectionsManager.getInstance(i).cancelRequest(i2, true);
                    }
                }
                if (gn1Var != null) {
                    gn1Var.run();
                    break;
                }
                break;
            case 1:
                j66 j66Var = (j66) obj;
                String str = LaunchActivity.I1;
                ConnectionsManager.getInstance(i).cancelRequest(((int[]) obj2)[0], true);
                if (j66Var != null) {
                    j66Var.run();
                    break;
                }
                break;
            case 2:
                ((gj7) obj2).getConnectionsManager().cancelRequest(i, true);
                ((e) obj).setVisibleDialog(null);
                break;
            default:
                d7f d7fVar = (d7f) obj;
                ((boolean[]) obj2)[0] = true;
                int i3 = d7fVar.b;
                ConnectionsManager.getInstance(i3).cancelRequest(i, true);
                wv4 wv4Var = d7fVar.c;
                String str2 = d7fVar.d;
                c0 c0Var = new c0(wv4Var, i3, b2);
                rud rudVar = new rud();
                b3c b3cVar = new b3c();
                b3cVar.username = str2;
                rudVar.collectible = b3cVar;
                ConnectionsManager.getInstance(i3).sendRequest(rudVar, new b95(c0Var, (byte) 2));
                break;
        }
    }

    public /* synthetic */ wg(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }

    public /* synthetic */ wg(boolean[] zArr, d7f d7fVar, int i) {
        this.a = (byte) 3;
        this.c = zArr;
        this.d = d7fVar;
        this.b = i;
    }
}
