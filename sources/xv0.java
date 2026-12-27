// default package

import android.content.DialogInterface;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xv0 implements DialogInterface.OnCancelListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;

    public /* synthetic */ xv0(Object obj, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        byte b = this.a;
        int i = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                ConnectionsManager.getInstance(((bw0) obj).a).cancelRequest(i, true);
                break;
            case 1:
                ((th1) obj).p0(i);
                break;
            case 2:
                ((ax1) obj).a.getConnectionsManager().cancelRequest(i, true);
                break;
            case 3:
                float f = ChatActivityEnterView.s9;
                ((ChatActivityEnterView) obj).H3.getConnectionsManager().cancelRequest(i, true);
                break;
            case 4:
                bd2 bd2Var = (bd2) obj;
                bd2Var.S0 = false;
                bd2Var.b = null;
                bd2Var.getConnectionsManager().cancelRequest(i, true);
                break;
            case 5:
                ConnectionsManager.getInstance(((i84) ((f84) obj).c.b).J.g1).cancelRequest(i, true);
                break;
            case 6:
                ConnectionsManager.getInstance(((nl5) obj).m1.a).cancelRequest(i, true);
                break;
            case 7:
                ((vp6) obj).getConnectionsManager().cancelRequest(i, true);
                break;
            case 8:
                ((uea) obj).getConnectionsManager().cancelRequest(i, true);
                break;
            case 9:
                ((jtd) obj).l0(i);
                break;
            default:
                efe efeVar = (efe) obj;
                efeVar.p = false;
                ConnectionsManager.getInstance(efeVar.b).cancelRequest(i, true);
                break;
        }
    }
}
