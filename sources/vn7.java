// default package

import android.text.TextUtils;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class vn7 extends p89 {
    public final /* synthetic */ int a;
    public final /* synthetic */ zn7 b;
    public final /* synthetic */ ao7 c;
    public final /* synthetic */ eo7 d;

    public vn7(eo7 eo7Var, int i, zn7 zn7Var, ao7 ao7Var) {
        this.d = eo7Var;
        this.a = i;
        this.b = zn7Var;
        this.c = ao7Var;
    }

    @Override // p89
    public final void a(RecyclerView recyclerView, int i) {
        if (i == 1) {
            eo7 eo7Var = this.d;
            wn7[] wn7VarArr = eo7Var.b0;
            int i2 = this.a;
            wn7VarArr[i2] = null;
            if (i2 == 2) {
                if (eo7Var.getParentActivity() != null) {
                    pm.x1(eo7Var.getParentActivity().getCurrentFocus());
                }
            } else if (eo7Var.Q && TextUtils.isEmpty(eo7Var.U)) {
                eo7Var.E0();
            }
        }
    }

    @Override // p89
    public final void b(RecyclerView recyclerView, int i, int i2) {
        eo7 eo7Var = this.d;
        yh5 yh5Var = eo7Var.F0;
        if (yh5Var != null) {
            yh5Var.invalidate();
        }
        int i3 = this.a;
        if (i3 == 0) {
            eo7Var.B1();
        }
        if (i3 != 2) {
            eo7Var.m2();
            eo7Var.d2(i3);
            eo7Var.j2(i3, true);
        }
        ao7 ao7Var = this.c;
        if (i2 >= 0) {
            if (this.b.i3.M0() >= r2.j3.H.size() - 5 && !ao7Var.w) {
                eo7Var.y1(i3, false);
            }
        }
        if (i3 == 1) {
            eo7Var.z1(ao7Var);
        }
        if (eo7Var.c1()) {
            return;
        }
        eo7Var.e2(i3);
        eo7Var.l2(i3);
        eo7Var.J1(i3);
        eo7Var.H1(i3);
    }
}
