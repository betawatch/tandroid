// default package

import android.util.SparseArray;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class xf9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yf9 b;

    public /* synthetic */ xf9(yf9 yf9Var, byte b) {
        this.a = b;
        this.b = yf9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        yf9 yf9Var = this.b;
        switch (b) {
            case 0:
                SparseArray sparseArray = yf9Var.n;
                int size = sparseArray.size();
                for (int i = 0; i < size; i++) {
                    ((bg9) sparseArray.valueAt(i)).getClass();
                    bg9.a(null, null);
                }
                sparseArray.clear();
                break;
            default:
                eg9 eg9Var = yf9Var.r;
                if (eg9Var.E == yf9Var) {
                    eg9Var.p();
                    break;
                }
                break;
        }
    }
}
