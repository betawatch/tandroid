// default package

import android.view.MotionEvent;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class zp9 implements kp9 {
    public RecyclerView a;
    public boolean c;
    public int d;
    public int e;
    public int f;
    public boolean g;
    public boolean h;
    public int i;
    public final yp9 k;
    public int b = -1;
    public final int j = cn.M(80.0f);
    public final kk7 l = new kk7(this, (byte) 15);

    public zp9(yp9 yp9Var) {
        this.k = yp9Var;
    }

    @Override // kp9
    public final void a(RecyclerView recyclerView, MotionEvent motionEvent) {
        View H = recyclerView.H(motionEvent.getX(), motionEvent.getY());
        int U = H != null ? RecyclerView.U(H) : -1;
        float y = motionEvent.getY();
        int action = motionEvent.getAction();
        yp9 yp9Var = this.k;
        kk7 kk7Var = this.l;
        if (action == 1) {
            this.c = false;
            this.g = false;
            this.h = false;
            cn.r(kk7Var);
            yp9Var.g(false);
            return;
        }
        if (action == 2) {
            if (this.j > -1) {
                if (y >= 0.0f && y <= this.d) {
                    this.h = false;
                    if (!this.g) {
                        this.g = true;
                        cn.r(kk7Var);
                        cn.g3(kk7Var);
                    }
                    this.i = ((int) (this.d - (y - 0.0f))) / 2;
                } else if (y >= this.e && y <= this.f) {
                    this.g = false;
                    if (!this.h) {
                        this.h = true;
                        cn.r(kk7Var);
                        cn.g3(kk7Var);
                    }
                    this.i = ((int) ((y + this.f) - (this.e + r11))) / 2;
                } else if (this.g || this.h) {
                    cn.r(kk7Var);
                    this.g = false;
                    this.h = false;
                }
            }
            if (U == -1 || this.b == U) {
                return;
            }
            this.b = U;
            yp9Var.O(H, !yp9Var.T(U));
        }
    }

    @Override // kp9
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
        yp9 yp9Var = this.k;
        if (!yp9Var.p(i)) {
            this.c = false;
            return;
        }
        yp9Var.g(true);
        yp9Var.O(view, z);
        this.c = true;
        this.b = i;
    }

    @Override // kp9
    public final void c(boolean z) {
    }
}
