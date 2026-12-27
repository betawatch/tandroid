// default package

import android.content.DialogInterface;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zg implements DialogInterface.OnCancelListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ zg(int i, int[] iArr, hc6 hc6Var) {
        this.a = (byte) 1;
        this.b = i;
        this.c = iArr;
        this.d = hc6Var;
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
                ro1 ro1Var = (ro1) obj;
                for (int i2 : (int[]) obj2) {
                    if (i2 != 0) {
                        ConnectionsManager.getInstance(i).cancelRequest(i2, true);
                    }
                }
                if (ro1Var != null) {
                    ro1Var.run();
                    break;
                }
                break;
            case 1:
                hc6 hc6Var = (hc6) obj;
                String str = LaunchActivity.I1;
                ConnectionsManager.getInstance(i).cancelRequest(((int[]) obj2)[0], true);
                if (hc6Var != null) {
                    hc6Var.run();
                    break;
                }
                break;
            case 2:
                ((kq7) obj2).getConnectionsManager().cancelRequest(i, true);
                ((e) obj).setVisibleDialog(null);
                break;
            default:
                rge rgeVar = (rge) obj;
                ((boolean[]) obj2)[0] = true;
                int i3 = rgeVar.b;
                ConnectionsManager.getInstance(i3).cancelRequest(i, true);
                wz4 wz4Var = rgeVar.c;
                String str2 = rgeVar.d;
                c0 c0Var = new c0(wz4Var, i3, b2);
                o2d o2dVar = new o2d();
                g4c g4cVar = new g4c();
                g4cVar.username = str2;
                o2dVar.collectible = g4cVar;
                ConnectionsManager.getInstance(i3).sendRequest(o2dVar, new ed5(c0Var, (byte) 2));
                break;
        }
    }

    public /* synthetic */ zg(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }

    public /* synthetic */ zg(boolean[] zArr, rge rgeVar, int i) {
        this.a = (byte) 3;
        this.c = zArr;
        this.d = rgeVar;
        this.b = i;
    }
}
