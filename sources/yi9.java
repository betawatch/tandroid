// default package

import android.graphics.PointF;
import android.util.Log;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public abstract class yi9 {
    public int a = -1;
    public RecyclerView b;
    public ni9 c;
    public boolean d;
    public boolean e;
    public View f;
    public final xi9 g;
    public boolean h;

    public yi9() {
        xi9 xi9Var = new xi9();
        xi9Var.d = -1;
        xi9Var.f = false;
        xi9Var.g = 0;
        xi9Var.a = 0;
        xi9Var.b = 0;
        xi9Var.c = TLObject.FLAG_31;
        xi9Var.e = null;
        this.g = xi9Var;
    }

    public static void b(PointF pointF) {
        float f = pointF.x;
        float f2 = pointF.y;
        float sqrt = (float) Math.sqrt((f2 * f2) + (f * f));
        pointF.x /= sqrt;
        pointF.y /= sqrt;
    }

    public PointF a(int i) {
        ni9 ni9Var = this.c;
        if (ni9Var instanceof cc6) {
            return ((cc6) ni9Var).D0(i);
        }
        Log.w("RecyclerView", "You should override computeScrollVectorForPosition when the LayoutManager does not implement " + cc6.class.getCanonicalName());
        return null;
    }

    public final void c(int i, int i2) {
        PointF a;
        RecyclerView recyclerView = this.b;
        if (this.a == -1 || recyclerView == null) {
            h();
        }
        if (this.d && this.f == null && this.c != null && (a = a(this.a)) != null) {
            float f = a.x;
            if (f != 0.0f || a.y != 0.0f) {
                recyclerView.A0((int) Math.signum(f), (int) Math.signum(a.y), null);
            }
        }
        this.d = false;
        View view = this.f;
        xi9 xi9Var = this.g;
        if (view != null) {
            this.b.getClass();
            if (RecyclerView.V(view) == this.a) {
                View view2 = this.f;
                zi9 zi9Var = recyclerView.v0;
                g(view2, xi9Var);
                xi9Var.a(recyclerView);
                h();
            } else {
                Log.e("RecyclerView", "Passed over target position while smooth scrolling.");
                this.f = null;
            }
        }
        if (this.e) {
            zi9 zi9Var2 = recyclerView.v0;
            d(i, i2, xi9Var);
            boolean z = xi9Var.d >= 0;
            xi9Var.a(recyclerView);
            if (z && this.e) {
                this.d = true;
                recyclerView.s0.a();
            }
        }
    }

    public abstract void d(int i, int i2, xi9 xi9Var);

    public abstract void f();

    public abstract void g(View view, xi9 xi9Var);

    public final void h() {
        if (this.e) {
            this.e = false;
            f();
            this.b.v0.a = -1;
            this.f = null;
            this.a = -1;
            this.d = false;
            ni9 ni9Var = this.c;
            if (ni9Var.e == this) {
                ni9Var.e = null;
            }
            this.c = null;
            this.b = null;
        }
    }

    public void e() {
    }
}
