// default package

import android.view.MotionEvent;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class ye9 implements je9 {
    public RecyclerView a;
    public boolean c;
    public int d;
    public int e;
    public int f;
    public boolean g;
    public boolean h;
    public int i;
    public final xe9 k;
    public int b = -1;
    public final int j = pl.M(80.0f);
    public final k97 l = new k97(this, (byte) 16);

    public ye9(xe9 xe9Var) {
        this.k = xe9Var;
    }

    @Override // je9
    public final void a(RecyclerView recyclerView, MotionEvent motionEvent) {
        View F = recyclerView.F(motionEvent.getX(), motionEvent.getY());
        int S = F != null ? RecyclerView.S(F) : -1;
        float y = motionEvent.getY();
        int action = motionEvent.getAction();
        xe9 xe9Var = this.k;
        k97 k97Var = this.l;
        if (action == 1) {
            this.c = false;
            this.g = false;
            this.h = false;
            pl.r(k97Var);
            xe9Var.c(false);
            return;
        }
        if (action == 2) {
            if (this.j > -1) {
                if (y >= 0.0f && y <= this.d) {
                    this.h = false;
                    if (!this.g) {
                        this.g = true;
                        pl.r(k97Var);
                        pl.e3(k97Var);
                    }
                    this.i = ((int) (this.d - (y - 0.0f))) / 2;
                } else if (y >= this.e && y <= this.f) {
                    this.g = false;
                    if (!this.h) {
                        this.h = true;
                        pl.r(k97Var);
                        pl.e3(k97Var);
                    }
                    this.i = ((int) ((y + this.f) - (this.e + r11))) / 2;
                } else if (this.g || this.h) {
                    pl.r(k97Var);
                    this.g = false;
                    this.h = false;
                }
            }
            if (S == -1 || this.b == S) {
                return;
            }
            this.b = S;
            xe9Var.h0(F, !xe9Var.r0(S));
        }
    }

    @Override // je9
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
            pl.r(this.l);
            this.k.c(false);
        }
        return z;
    }

    public final void d(int i, View view, boolean z) {
        if (this.c) {
            return;
        }
        this.b = -1;
        pl.r(this.l);
        this.g = false;
        this.h = false;
        xe9 xe9Var = this.k;
        if (!xe9Var.h(i)) {
            this.c = false;
            return;
        }
        xe9Var.c(true);
        xe9Var.h0(view, z);
        this.c = true;
        this.b = i;
    }

    @Override // je9
    public final void c(boolean z) {
    }
}
