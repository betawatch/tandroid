// default package

import android.util.SparseArray;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class xh9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yh9 b;

    public /* synthetic */ xh9(yh9 yh9Var, byte b) {
        this.a = b;
        this.b = yh9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        yh9 yh9Var = this.b;
        switch (b) {
            case 0:
                SparseArray sparseArray = yh9Var.n;
                int size = sparseArray.size();
                for (int i = 0; i < size; i++) {
                    ((bi9) sparseArray.valueAt(i)).getClass();
                    bi9.a(null, null);
                }
                sparseArray.clear();
                break;
            default:
                ei9 ei9Var = yh9Var.r;
                if (ei9Var.E == yh9Var) {
                    ei9Var.p();
                    break;
                }
                break;
        }
    }
}
