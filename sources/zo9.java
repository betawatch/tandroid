// default package

import android.view.MotionEvent;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class zo9 implements ko9 {
    public RecyclerView a;
    public boolean c;
    public int d;
    public int e;
    public int f;
    public boolean g;
    public boolean h;
    public int i;
    public final yo9 k;
    public int b = -1;
    public final int j = cn.M(80.0f);
    public final vj7 l = new vj7(this, (byte) 15);

    public zo9(yo9 yo9Var) {
        this.k = yo9Var;
    }

    @Override // ko9
    public final void a(RecyclerView recyclerView, MotionEvent motionEvent) {
        View H = recyclerView.H(motionEvent.getX(), motionEvent.getY());
        int U = H != null ? RecyclerView.U(H) : -1;
        float y = motionEvent.getY();
        int action = motionEvent.getAction();
        yo9 yo9Var = this.k;
        vj7 vj7Var = this.l;
        if (action == 1) {
            this.c = false;
            this.g = false;
            this.h = false;
            cn.r(vj7Var);
            yo9Var.g(false);
            return;
        }
        if (action == 2) {
            if (this.j > -1) {
                if (y >= 0.0f && y <= this.d) {
                    this.h = false;
                    if (!this.g) {
                        this.g = true;
                        cn.r(vj7Var);
                        cn.g3(vj7Var);
                    }
                    this.i = ((int) (this.d - (y - 0.0f))) / 2;
                } else if (y >= this.e && y <= this.f) {
                    this.g = false;
                    if (!this.h) {
                        this.h = true;
                        cn.r(vj7Var);
                        cn.g3(vj7Var);
                    }
                    this.i = ((int) ((y + this.f) - (this.e + r11))) / 2;
                } else if (this.g || this.h) {
                    cn.r(vj7Var);
                    this.g = false;
                    this.h = false;
                }
            }
            if (U == -1 || this.b == U) {
                return;
            }
            this.b = U;
            yo9Var.O(H, !yo9Var.T(U));
        }
    }

    @Override // ko9
    public final boolean b(RecyclerView recyclerView, MotionEvent motionEvent) {
        boolean z = this.c && !(recyclerView.getAdapter() == null || recyclerView.getAdapter().b() == 0);
        if (z) {
            this.a = recyclerView;
            int i = this.j;
            if (i > -1) {
                this.d = i;
                this.e = recyclerView.getMeasuredHeight() - i;
                this.f = recyclerView.getMeasuredHeight();
            }
        }
        if (z && motionEvent.getAction() == 1) {
            this.c = false;
            this.g = false;
            this.h = false;
            cn.r(this.l);
            this.k.g(false);
        }
        return z;
    }

    public final void d(int i, View view, boolean z) {
        if (this.c) {
            return;
        }
        this.b = -1;
        cn.r(this.l);
        this.g = false;
        this.h = false;
        yo9 yo9Var = this.k;
        if (!yo9Var.p(i)) {
            this.c = false;
            return;
        }
        yo9Var.g(true);
        yo9Var.O(view, z);
        this.c = true;
        this.b = i;
    }

    @Override // ko9
    public final void c(boolean z) {
    }
}
