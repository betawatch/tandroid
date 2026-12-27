// default package

import android.util.SparseIntArray;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final /* synthetic */ class wl4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ am4 b;

    public /* synthetic */ wl4(am4 am4Var, byte b) {
        this.a = b;
        this.b = am4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = 0;
        am4 am4Var = this.b;
        switch (b) {
            case 0:
                am4Var.L = a.b.getSharedPreferences("uploadinfo", 0);
                am4Var.i = a.p();
                if (a41.a) {
                    mk4.b("start upload on slow network = " + am4Var.i);
                }
                int i2 = am4Var.i ? 1 : 8;
                while (i < i2) {
                    am4Var.d();
                    i++;
                }
                am4Var.e();
                break;
            case 1:
                SparseIntArray sparseIntArray = am4Var.p;
                while (i < sparseIntArray.size()) {
                    ConnectionsManager.getInstance(am4Var.a).cancelRequest(sparseIntArray.valueAt(i), true);
                    i++;
                }
                break;
            case 2:
                am4Var.q.clear();
                break;
            default:
                am4Var.e();
                break;
        }
    }
}
