// default package

import android.graphics.PointF;
import android.util.Log;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public abstract class xg9 {
    public int a = -1;
    public RecyclerView b;
    public mg9 c;
    public boolean d;
    public boolean e;
    public View f;
    public final wg9 g;
    public boolean h;

    public xg9() {
        wg9 wg9Var = new wg9();
        wg9Var.d = -1;
        wg9Var.f = false;
        wg9Var.g = 0;
        wg9Var.a = 0;
        wg9Var.b = 0;
        wg9Var.c = TLObject.FLAG_31;
        wg9Var.e = null;
        this.g = wg9Var;
    }

    public static void b(PointF pointF) {
        float f = pointF.x;
        float f2 = pointF.y;
        float sqrt = (float) Math.sqrt((f2 * f2) + (f * f));
        pointF.x /= sqrt;
        pointF.y /= sqrt;
    }

    public PointF a(int i) {
        mg9 mg9Var = this.c;
        if (mg9Var instanceof lb6) {
            return ((lb6) mg9Var).D0(i);
        }
        Log.w("RecyclerView", "You should override computeScrollVectorForPosition when the LayoutManager does not implement " + lb6.class.getCanonicalName());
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
                recyclerView.z0((int) Math.signum(f), (int) Math.signum(a.y), null);
            }
        }
        this.d = false;
        View view = this.f;
        wg9 wg9Var = this.g;
        if (view != null) {
            this.b.getClass();
            if (RecyclerView.U(view) == this.a) {
                View view2 = this.f;
                yg9 yg9Var = recyclerView.v0;
                g(view2, wg9Var);
                wg9Var.a(recyclerView);
                h();
            } else {
                Log.e("RecyclerView", "Passed over target position while smooth scrolling.");
                this.f = null;
            }
        }
        if (this.e) {
            yg9 yg9Var2 = recyclerView.v0;
            d(i, i2, wg9Var);
            boolean z = wg9Var.d >= 0;
            wg9Var.a(recyclerView);
            if (z && this.e) {
                this.d = true;
                recyclerView.s0.a();
            }
        }
    }

    public abstract void d(int i, int i2, wg9 wg9Var);

    public abstract void f();

    public abstract void g(View view, wg9 wg9Var);

    public final void h() {
        if (this.e) {
            this.e = false;
            f();
            this.b.v0.a = -1;
            this.f = null;
            this.a = -1;
            this.d = false;
            mg9 mg9Var = this.c;
            if (mg9Var.e == this) {
                mg9Var.e = null;
            }
            this.c = null;
            this.b = null;
        }
    }

    public void e() {
    }
}
