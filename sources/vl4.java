// default package

import android.util.SparseIntArray;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final /* synthetic */ class vl4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zl4 b;

    public /* synthetic */ vl4(zl4 zl4Var, byte b) {
        this.a = b;
        this.b = zl4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = 0;
        zl4 zl4Var = this.b;
        switch (b) {
            case 0:
                zl4Var.L = a.b.getSharedPreferences("uploadinfo", 0);
                zl4Var.i = a.p();
                if (z31.a) {
                    lk4.b("start upload on slow network = " + zl4Var.i);
                }
                int i2 = zl4Var.i ? 1 : 8;
                while (i < i2) {
                    zl4Var.d();
                    i++;
                }
                zl4Var.e();
                break;
            case 1:
                SparseIntArray sparseIntArray = zl4Var.p;
                while (i < sparseIntArray.size()) {
                    ConnectionsManager.getInstance(zl4Var.a).cancelRequest(sparseIntArray.valueAt(i), true);
                    i++;
                }
                break;
            case 2:
                zl4Var.q.clear();
                break;
            default:
                zl4Var.e();
                break;
        }
    }
}
