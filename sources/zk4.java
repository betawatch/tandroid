// default package

import android.util.SparseIntArray;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class zk4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dl4 b;

    public /* synthetic */ zk4(dl4 dl4Var, byte b) {
        this.a = b;
        this.b = dl4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = 0;
        dl4 dl4Var = this.b;
        switch (b) {
            case 0:
                dl4Var.L = a.b.getSharedPreferences("uploadinfo", 0);
                dl4Var.i = a.p();
                if (g31.a) {
                    pj4.b("start upload on slow network = " + dl4Var.i);
                }
                int i2 = dl4Var.i ? 1 : 8;
                while (i < i2) {
                    dl4Var.d();
                    i++;
                }
                dl4Var.e();
                break;
            case 1:
                SparseIntArray sparseIntArray = dl4Var.p;
                while (i < sparseIntArray.size()) {
                    ConnectionsManager.getInstance(dl4Var.a).cancelRequest(sparseIntArray.valueAt(i), true);
                    i++;
                }
                break;
            case 2:
                dl4Var.q.clear();
                break;
            default:
                dl4Var.e();
                break;
        }
    }
}
