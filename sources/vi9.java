// default package

import android.util.SparseArray;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class vi9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wi9 b;

    public /* synthetic */ vi9(wi9 wi9Var, byte b) {
        this.a = b;
        this.b = wi9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        wi9 wi9Var = this.b;
        switch (b) {
            case 0:
                SparseArray sparseArray = wi9Var.n;
                int size = sparseArray.size();
                for (int i = 0; i < size; i++) {
                    ((zi9) sparseArray.valueAt(i)).getClass();
                    zi9.a(null, null);
                }
                sparseArray.clear();
                break;
            default:
                cj9 cj9Var = wi9Var.r;
                if (cj9Var.H == wi9Var) {
                    cj9Var.p();
                    break;
                }
                break;
        }
    }
}
