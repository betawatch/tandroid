// default package

import android.util.SparseArray;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class vo9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wo9 b;

    public /* synthetic */ vo9(wo9 wo9Var, byte b) {
        this.a = b;
        this.b = wo9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        wo9 wo9Var = this.b;
        switch (b) {
            case 0:
                SparseArray sparseArray = wo9Var.n;
                int size = sparseArray.size();
                for (int i = 0; i < size; i++) {
                    ((zo9) sparseArray.valueAt(i)).getClass();
                    zo9.a(null, null);
                }
                sparseArray.clear();
                break;
            default:
                cp9 cp9Var = wo9Var.r;
                if (cp9Var.H == wo9Var) {
                    cp9Var.p();
                    break;
                }
                break;
        }
    }
}
