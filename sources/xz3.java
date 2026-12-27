// default package

import android.os.Build;
import android.widget.EdgeEffect;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class xz3 extends yn9 {
    public final wz3[] a = new wz3[4];
    public final ArrayList b = new ArrayList();

    @Override // yn9
    public final EdgeEffect a(RecyclerView recyclerView, int i) {
        wz3[] wz3VarArr = this.a;
        wz3 wz3Var = wz3VarArr[i];
        byte b = 0;
        if (wz3Var != null) {
            wz3Var.c.removeCallbacks(wz3Var.d);
            if (wz3Var.e) {
                wz3Var.e = false;
                vz3 vz3Var = wz3Var.b;
                if (vz3Var != null) {
                    vz3Var.a(wz3Var.a, false);
                }
            }
            wz3Var.f = true;
        }
        wz3 wz3Var2 = new wz3(recyclerView, i, new vz3(this, b));
        wz3VarArr[i] = wz3Var2;
        return wz3Var2;
    }

    public final float b(int i) {
        wz3 wz3Var = this.a[i];
        if (Build.VERSION.SDK_INT < 31 || wz3Var == null || wz3Var.isFinished()) {
            return 0.0f;
        }
        return wz3Var.getDistance();
    }
}
