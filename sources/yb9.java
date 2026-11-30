// default package

import android.view.MotionEvent;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class yb9 implements jb9 {
    public RecyclerView a;
    public boolean c;
    public int d;
    public int e;
    public int f;
    public boolean g;
    public boolean h;
    public int i;
    public final xb9 k;
    public int b = -1;
    public final int j = hl.M(80.0f);
    public final wk7 l = new wk7(this, (byte) 14);

    public yb9(xb9 xb9Var) {
        this.k = xb9Var;
    }

    @Override // jb9
    public final void a(RecyclerView recyclerView, MotionEvent motionEvent) {
        View F = recyclerView.F(motionEvent.getX(), motionEvent.getY());
        int S = F != null ? RecyclerView.S(F) : -1;
        float y = motionEvent.getY();
        int action = motionEvent.getAction();
        xb9 xb9Var = this.k;
        wk7 wk7Var = this.l;
        if (action == 1) {
            this.c = false;
            this.g = false;
            this.h = false;
            hl.r(wk7Var);
            xb9Var.s(false);
            return;
        }
        if (action == 2) {
            if (this.j > -1) {
                if (y >= 0.0f && y <= this.d) {
                    this.h = false;
                    if (!this.g) {
                        this.g = true;
                        hl.r(wk7Var);
                        hl.d3(wk7Var);
                    }
                    this.i = ((int) (this.d - (y - 0.0f))) / 2;
                } else if (y >= this.e && y <= this.f) {
                    this.g = false;
                    if (!this.h) {
                        this.h = true;
                        hl.r(wk7Var);
                        hl.d3(wk7Var);
                    }
                    this.i = ((int) ((y + this.f) - (this.e + r11))) / 2;
                } else if (this.g || this.h) {
                    hl.r(wk7Var);
                    this.g = false;
                    this.h = false;
                }
            }
            if (S == -1 || this.b == S) {
                return;
            }
            this.b = S;
            xb9Var.k0(F, !xb9Var.q0(S));
        }
    }

    @Override // jb9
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
            hl.r(this.l);
            this.k.s(false);
        }
        return z;
    }

    public final void d(int i, View view, boolean z) {
        if (this.c) {
            return;
        }
        this.b = -1;
        hl.r(this.l);
        this.g = false;
        this.h = false;
        xb9 xb9Var = this.k;
        if (!xb9Var.w(i)) {
            this.c = false;
            return;
        }
        xb9Var.s(true);
        xb9Var.k0(view, z);
        this.c = true;
        this.b = i;
    }

    @Override // jb9
    public final void c(boolean z) {
    }
}
