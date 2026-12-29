// default package

import android.content.DialogInterface;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class wg implements DialogInterface.OnCancelListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ wg(int i, int[] iArr, m66 m66Var) {
        this.a = (byte) 1;
        this.b = i;
        this.c = iArr;
        this.d = m66Var;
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
                hn1 hn1Var = (hn1) obj;
                for (int i2 : (int[]) obj2) {
                    if (i2 != 0) {
                        ConnectionsManager.getInstance(i).cancelRequest(i2, true);
                    }
                }
                if (hn1Var != null) {
                    hn1Var.run();
                    break;
                }
                break;
            case 1:
                m66 m66Var = (m66) obj;
                String str = LaunchActivity.I1;
                ConnectionsManager.getInstance(i).cancelRequest(((int[]) obj2)[0], true);
                if (m66Var != null) {
                    m66Var.run();
                    break;
                }
                break;
            case 2:
                ((mk7) obj2).getConnectionsManager().cancelRequest(i, true);
                ((e) obj).setVisibleDialog(null);
                break;
            default:
                waf wafVar = (waf) obj;
                ((boolean[]) obj2)[0] = true;
                int i3 = wafVar.b;
                ConnectionsManager.getInstance(i3).cancelRequest(i, true);
                xv4 xv4Var = wafVar.c;
                String str2 = wafVar.d;
                c0 c0Var = new c0(xv4Var, i3, b2);
                mxd mxdVar = new mxd();
                s5c s5cVar = new s5c();
                s5cVar.username = str2;
                mxdVar.collectible = s5cVar;
                ConnectionsManager.getInstance(i3).sendRequest(mxdVar, new c95(c0Var, (byte) 2));
                break;
        }
    }

    public /* synthetic */ wg(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }

    public /* synthetic */ wg(boolean[] zArr, waf wafVar, int i) {
        this.a = (byte) 3;
        this.c = zArr;
        this.d = wafVar;
        this.b = i;
    }
}
