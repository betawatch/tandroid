// default package

import android.os.Build;
import android.widget.EdgeEffect;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class yt3 extends h89 {
    public final xt3[] a = new xt3[4];
    public final ArrayList b = new ArrayList();

    @Override // h89
    public final EdgeEffect a(RecyclerView recyclerView, int i) {
        xt3[] xt3VarArr = this.a;
        xt3 xt3Var = xt3VarArr[i];
        byte b = 0;
        if (xt3Var != null) {
            xt3Var.c.removeCallbacks(xt3Var.d);
            if (xt3Var.e) {
                xt3Var.e = false;
                wt3 wt3Var = xt3Var.b;
                if (wt3Var != null) {
                    wt3Var.a(xt3Var.a, false);
                }
            }
            xt3Var.f = true;
        }
        xt3 xt3Var2 = new xt3(recyclerView, i, new wt3(this, b));
        xt3VarArr[i] = xt3Var2;
        return xt3Var2;
    }

    public final float b(int i) {
        xt3 xt3Var = this.a[i];
        if (Build.VERSION.SDK_INT < 31 || xt3Var == null || xt3Var.isFinished()) {
            return 0.0f;
        }
        return xt3Var.getDistance();
    }
}
