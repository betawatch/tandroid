// default package

import android.content.DialogInterface;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class xg implements DialogInterface.OnCancelListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ xg(int i, int[] iArr, b36 b36Var) {
        this.a = (byte) 1;
        this.b = i;
        this.c = iArr;
        this.d = b36Var;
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
                om1 om1Var = (om1) obj;
                for (int i2 : (int[]) obj2) {
                    if (i2 != 0) {
                        ConnectionsManager.getInstance(i).cancelRequest(i2, true);
                    }
                }
                if (om1Var != null) {
                    om1Var.run();
                    break;
                }
                break;
            case 1:
                b36 b36Var = (b36) obj;
                String str = LaunchActivity.I1;
                ConnectionsManager.getInstance(i).cancelRequest(((int[]) obj2)[0], true);
                if (b36Var != null) {
                    b36Var.run();
                    break;
                }
                break;
            case 2:
                ((gg7) obj2).getConnectionsManager().cancelRequest(i, true);
                ((e) obj).setVisibleDialog(null);
                break;
            default:
                zif zifVar = (zif) obj;
                ((boolean[]) obj2)[0] = true;
                int i3 = zifVar.b;
                ConnectionsManager.getInstance(i3).cancelRequest(i, true);
                jt4 jt4Var = zifVar.c;
                String str2 = zifVar.d;
                c0 c0Var = new c0(jt4Var, i3, b2);
                o6e o6eVar = new o6e();
                w0c w0cVar = new w0c();
                w0cVar.username = str2;
                o6eVar.collectible = w0cVar;
                ConnectionsManager.getInstance(i3).sendRequest(o6eVar, new h65(c0Var, (byte) 2));
                break;
        }
    }

    public /* synthetic */ xg(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }

    public /* synthetic */ xg(boolean[] zArr, zif zifVar, int i) {
        this.a = (byte) 3;
        this.c = zArr;
        this.d = zifVar;
        this.b = i;
    }
}
