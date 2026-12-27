// default package

import android.content.DialogInterface;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zg implements DialogInterface.OnCancelListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ zg(int i, int[] iArr, fc6 fc6Var) {
        this.a = (byte) 1;
        this.b = i;
        this.c = iArr;
        this.d = fc6Var;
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
                qo1 qo1Var = (qo1) obj;
                for (int i2 : (int[]) obj2) {
                    if (i2 != 0) {
                        ConnectionsManager.getInstance(i).cancelRequest(i2, true);
                    }
                }
                if (qo1Var != null) {
                    qo1Var.run();
                    break;
                }
                break;
            case 1:
                fc6 fc6Var = (fc6) obj;
                String str = LaunchActivity.I1;
                ConnectionsManager.getInstance(i).cancelRequest(((int[]) obj2)[0], true);
                if (fc6Var != null) {
                    fc6Var.run();
                    break;
                }
                break;
            case 2:
                ((wp7) obj2).getConnectionsManager().cancelRequest(i, true);
                ((e) obj).setVisibleDialog(null);
                break;
            default:
                efe efeVar = (efe) obj;
                ((boolean[]) obj2)[0] = true;
                int i3 = efeVar.b;
                ConnectionsManager.getInstance(i3).cancelRequest(i, true);
                vz4 vz4Var = efeVar.c;
                String str2 = efeVar.d;
                c0 c0Var = new c0(vz4Var, i3, b2);
                g1d g1dVar = new g1d();
                z2c z2cVar = new z2c();
                z2cVar.username = str2;
                g1dVar.collectible = z2cVar;
                ConnectionsManager.getInstance(i3).sendRequest(g1dVar, new dd5(c0Var, (byte) 2));
                break;
        }
    }

    public /* synthetic */ zg(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }

    public /* synthetic */ zg(boolean[] zArr, efe efeVar, int i) {
        this.a = (byte) 3;
        this.c = zArr;
        this.d = efeVar;
        this.b = i;
    }
}
