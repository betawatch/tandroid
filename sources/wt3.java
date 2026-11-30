// default package

import android.os.Build;
import android.widget.EdgeEffect;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class wt3 extends bb9 {
    public final vt3[] a = new vt3[4];
    public final ArrayList b = new ArrayList();

    @Override // bb9
    public final EdgeEffect a(RecyclerView recyclerView, int i) {
        vt3 vt3Var = new vt3(recyclerView, i, new ut3(this, (byte) 0));
        this.a[i] = vt3Var;
        return vt3Var;
    }

    public final float b(int i) {
        vt3 vt3Var = this.a[i];
        if (Build.VERSION.SDK_INT < 31 || vt3Var == null || vt3Var.isFinished()) {
            return 0.0f;
        }
        return vt3Var.getDistance();
    }
}
