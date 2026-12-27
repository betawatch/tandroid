// default package

import android.view.View;
import android.view.animation.Interpolator;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public abstract class zn9 {
    public qr8 a;
    public ArrayList b;
    public short c;
    public short d;
    public short e;
    public short f;
    public short g;
    public Interpolator h;
    public Interpolator i;
    public Interpolator j;
    public Interpolator k;
    public short l;

    public static int b(qo9 qo9Var) {
        int i = qo9Var.l;
        int i2 = i & 14;
        if (qo9Var.h()) {
            return 4;
        }
        if ((i & 4) != 0) {
            return i2;
        }
        int i3 = qo9Var.d;
        int b = qo9Var.b();
        return (i3 == -1 || b == -1 || i3 == b) ? i2 : i2 | 2048;
    }

    public abstract boolean a(qo9 qo9Var, bh9 bh9Var, bh9 bh9Var2);

    public boolean c(qo9 qo9Var, List list) {
        return qo9Var.a instanceof wq3;
    }

    public final void d(qo9 qo9Var) {
        qr8 qr8Var = this.a;
        if (qr8Var != null) {
            RecyclerView recyclerView = (RecyclerView) qr8Var.b;
            boolean z = true;
            qo9Var.q(true);
            View view = qo9Var.a;
            if (qo9Var.j != null && qo9Var.k == null) {
                qo9Var.j = null;
            }
            qo9Var.k = null;
            if ((qo9Var.l & 16) == 0) {
                ul2 ul2Var = recyclerView.b;
                recyclerView.F0();
                fa7 fa7Var = recyclerView.e;
                fl2 fl2Var = (fl2) fa7Var.c;
                jc5 jc5Var = (jc5) fa7Var.b;
                int indexOfChild = ((RecyclerView) jc5Var.b).indexOfChild(view);
                if (indexOfChild == -1) {
                    fa7Var.F0(view);
                } else if (fl2Var.F(indexOfChild)) {
                    fl2Var.H(indexOfChild);
                    fa7Var.F0(view);
                    jc5Var.g1(indexOfChild);
                } else {
                    z = false;
                }
                if (z) {
                    qo9 X = RecyclerView.X(view);
                    ul2Var.l(X);
                    ul2Var.i(X);
                }
                recyclerView.G0(!z);
                if (z || !qo9Var.l()) {
                    return;
                }
                recyclerView.removeDetachedView(view, false);
            }
        }
    }

    public final void e() {
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            qm9 qm9Var = (qm9) arrayList.get(i);
            qm9Var.a.d(qm9Var.b, qm9Var.c, qm9Var.d, false);
        }
        arrayList.clear();
    }

    public abstract void f(qo9 qo9Var);

    public abstract void g();

    public long h() {
        return this.c;
    }

    public long i() {
        return Math.max(this.f, this.g);
    }

    public long j() {
        return this.e;
    }

    public abstract boolean k();

    public bh9 l(no9 no9Var, qo9 qo9Var, int i, List list) {
        bh9 bh9Var = new bh9((byte) 4);
        View view = qo9Var.a;
        bh9Var.b = view.getLeft();
        bh9Var.c = view.getTop();
        view.getRight();
        view.getBottom();
        return bh9Var;
    }

    public abstract void m();

    /* JADX WARN: Type inference failed for: r1v1, types: [int, short] */
    public final void n(long j) {
        ?? r1 = (int) j;
        this.c = r1;
        this.e = r1;
        this.d = r1;
        this.f = r1;
        this.g = r1;
    }

    public final void o(Interpolator interpolator) {
        this.h = interpolator;
        this.i = interpolator;
        this.j = interpolator;
        this.k = interpolator;
    }
}
