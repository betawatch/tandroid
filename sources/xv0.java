// default package

import android.content.DialogInterface;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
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
                ((uh1) obj).p0(i);
                break;
            case 2:
                ((bx1) obj).a.getConnectionsManager().cancelRequest(i, true);
                break;
            case 3:
                float f = ChatActivityEnterView.s9;
                ((ChatActivityEnterView) obj).H3.getConnectionsManager().cancelRequest(i, true);
                break;
            case 4:
                cd2 cd2Var = (cd2) obj;
                cd2Var.S0 = false;
                cd2Var.b = null;
                cd2Var.getConnectionsManager().cancelRequest(i, true);
                break;
            case 5:
                ConnectionsManager.getInstance(((j84) ((g84) obj).c.b).J.g1).cancelRequest(i, true);
                break;
            case 6:
                ConnectionsManager.getInstance(((pl5) obj).m1.a).cancelRequest(i, true);
                break;
            case 7:
                ((xp6) obj).getConnectionsManager().cancelRequest(i, true);
                break;
            case 8:
                ((tfa) obj).getConnectionsManager().cancelRequest(i, true);
                break;
            case 9:
                ((tud) obj).l0(i);
                break;
            default:
                rge rgeVar = (rge) obj;
                rgeVar.p = false;
                ConnectionsManager.getInstance(rgeVar.b).cancelRequest(i, true);
                break;
        }
    }
}
