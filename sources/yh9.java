// default package

import android.util.SparseArray;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class yh9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zh9 b;

    public /* synthetic */ yh9(zh9 zh9Var, byte b) {
        this.a = b;
        this.b = zh9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        zh9 zh9Var = this.b;
        switch (b) {
            case 0:
                SparseArray sparseArray = zh9Var.n;
                int size = sparseArray.size();
                for (int i = 0; i < size; i++) {
                    ((ci9) sparseArray.valueAt(i)).getClass();
                    ci9.a(null, null);
                }
                sparseArray.clear();
                break;
            default:
                fi9 fi9Var = zh9Var.r;
                if (fi9Var.E == zh9Var) {
                    fi9Var.p();
                    break;
                }
                break;
        }
    }
}
