// default package

import android.util.SparseArray;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class vj9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wj9 b;

    public /* synthetic */ vj9(wj9 wj9Var, byte b) {
        this.a = b;
        this.b = wj9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        wj9 wj9Var = this.b;
        switch (b) {
            case 0:
                SparseArray sparseArray = wj9Var.n;
                int size = sparseArray.size();
                for (int i = 0; i < size; i++) {
                    ((zj9) sparseArray.valueAt(i)).getClass();
                    zj9.a(null, null);
                }
                sparseArray.clear();
                break;
            default:
                ck9 ck9Var = wj9Var.r;
                if (ck9Var.E == wj9Var) {
                    ck9Var.p();
                    break;
                }
                break;
        }
    }
}
