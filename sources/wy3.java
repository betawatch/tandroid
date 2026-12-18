// default package

import android.os.Build;
import android.widget.EdgeEffect;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class wy3 extends kn9 {
    public final vy3[] a = new vy3[4];
    public final ArrayList b = new ArrayList();

    @Override // kn9
    public final EdgeEffect a(RecyclerView recyclerView, int i) {
        vy3[] vy3VarArr = this.a;
        vy3 vy3Var = vy3VarArr[i];
        byte b = 0;
        if (vy3Var != null) {
            vy3Var.c.removeCallbacks(vy3Var.d);
            if (vy3Var.e) {
                vy3Var.e = false;
                uy3 uy3Var = vy3Var.b;
                if (uy3Var != null) {
                    uy3Var.a(vy3Var.a, false);
                }
            }
            vy3Var.f = true;
        }
        vy3 vy3Var2 = new vy3(recyclerView, i, new uy3(this, b));
        vy3VarArr[i] = vy3Var2;
        return vy3Var2;
    }

    public final float b(int i) {
        vy3 vy3Var = this.a[i];
        if (Build.VERSION.SDK_INT < 31 || vy3Var == null || vy3Var.isFinished()) {
            return 0.0f;
        }
        return vy3Var.getDistance();
    }
}
