// default package

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class x28 extends lu2 {
    public final /* synthetic */ byte d;

    public x28(qb6 qb6Var, byte b) {
        this.d = b;
        this.a = TLObject.FLAG_31;
        this.c = new Rect();
        this.b = qb6Var;
    }

    @Override // lu2
    public final int a(View view) {
        int x;
        int i;
        switch (this.d) {
            case 0:
                tg9 tg9Var = (tg9) view.getLayoutParams();
                x = sg9.x(view);
                i = ((ViewGroup.MarginLayoutParams) tg9Var).rightMargin;
                break;
            default:
                tg9 tg9Var2 = (tg9) view.getLayoutParams();
                x = sg9.v(view);
                i = ((ViewGroup.MarginLayoutParams) tg9Var2).bottomMargin;
                break;
        }
        return x + i;
    }

    @Override // lu2
    public final int b(View view) {
        int measuredWidth;
        int i;
        switch (this.d) {
            case 0:
                tg9 tg9Var = (tg9) view.getLayoutParams();
                Rect rect = ((tg9) view.getLayoutParams()).b;
                measuredWidth = view.getMeasuredWidth() + rect.left + rect.right + ((ViewGroup.MarginLayoutParams) tg9Var).leftMargin;
                i = ((ViewGroup.MarginLayoutParams) tg9Var).rightMargin;
                break;
            default:
                tg9 tg9Var2 = (tg9) view.getLayoutParams();
                Rect rect2 = ((tg9) view.getLayoutParams()).b;
                measuredWidth = view.getMeasuredHeight() + rect2.top + rect2.bottom + ((ViewGroup.MarginLayoutParams) tg9Var2).topMargin;
                i = ((ViewGroup.MarginLayoutParams) tg9Var2).bottomMargin;
                break;
        }
        return measuredWidth + i;
    }

    @Override // lu2
    public final int c(View view) {
        int measuredHeight;
        int i;
        switch (this.d) {
            case 0:
                tg9 tg9Var = (tg9) view.getLayoutParams();
                Rect rect = ((tg9) view.getLayoutParams()).b;
                measuredHeight = view.getMeasuredHeight() + rect.top + rect.bottom + ((ViewGroup.MarginLayoutParams) tg9Var).topMargin;
                i = ((ViewGroup.MarginLayoutParams) tg9Var).bottomMargin;
                break;
            default:
                tg9 tg9Var2 = (tg9) view.getLayoutParams();
                Rect rect2 = ((tg9) view.getLayoutParams()).b;
                measuredHeight = view.getMeasuredWidth() + rect2.left + rect2.right + ((ViewGroup.MarginLayoutParams) tg9Var2).leftMargin;
                i = ((ViewGroup.MarginLayoutParams) tg9Var2).rightMargin;
                break;
        }
        return measuredHeight + i;
    }

    @Override // lu2
    public final int d(View view) {
        int w;
        int i;
        switch (this.d) {
            case 0:
                tg9 tg9Var = (tg9) view.getLayoutParams();
                w = sg9.w(view);
                i = ((ViewGroup.MarginLayoutParams) tg9Var).leftMargin;
                break;
            default:
                tg9 tg9Var2 = (tg9) view.getLayoutParams();
                w = sg9.y(view);
                i = ((ViewGroup.MarginLayoutParams) tg9Var2).topMargin;
                break;
        }
        return w - i;
    }

    @Override // lu2
    public final int e() {
        switch (this.d) {
            case 0:
                return ((qb6) this.b).m;
            default:
                return ((qb6) this.b).n;
        }
    }

    @Override // lu2
    public final int f() {
        int i;
        int D;
        switch (this.d) {
            case 0:
                qb6 qb6Var = (qb6) this.b;
                i = qb6Var.m;
                D = qb6Var.D();
                break;
            default:
                qb6 qb6Var2 = (qb6) this.b;
                i = qb6Var2.n;
                D = qb6Var2.B();
                break;
        }
        return i - D;
    }

    @Override // lu2
    public final int g() {
        switch (this.d) {
            case 0:
                return ((qb6) this.b).D();
            default:
                return ((qb6) this.b).B();
        }
    }

    @Override // lu2
    public final int h() {
        switch (this.d) {
            case 0:
                return ((qb6) this.b).k;
            default:
                return ((qb6) this.b).l;
        }
    }

    @Override // lu2
    public final int i() {
        switch (this.d) {
            case 0:
                return ((qb6) this.b).l;
            default:
                return ((qb6) this.b).k;
        }
    }

    @Override // lu2
    public final int j() {
        switch (this.d) {
            case 0:
                return ((qb6) this.b).C();
            default:
                return ((qb6) this.b).I();
        }
    }

    @Override // lu2
    public final int k() {
        switch (this.d) {
            case 0:
                qb6 qb6Var = (qb6) this.b;
                return (qb6Var.m - qb6Var.C()) - qb6Var.D();
            default:
                return ((qb6) this.b).J();
        }
    }

    @Override // lu2
    public final int l(View view) {
        switch (this.d) {
            case 0:
                qb6 qb6Var = (qb6) this.b;
                Rect rect = (Rect) this.c;
                qb6Var.K(view, rect);
                return rect.right;
            default:
                qb6 qb6Var2 = (qb6) this.b;
                Rect rect2 = (Rect) this.c;
                qb6Var2.K(view, rect2);
                return rect2.bottom;
        }
    }

    @Override // lu2
    public final int m(View view) {
        switch (this.d) {
            case 0:
                qb6 qb6Var = (qb6) this.b;
                Rect rect = (Rect) this.c;
                qb6Var.K(view, rect);
                return rect.left;
            default:
                qb6 qb6Var2 = (qb6) this.b;
                Rect rect2 = (Rect) this.c;
                qb6Var2.K(view, rect2);
                return rect2.top;
        }
    }

    @Override // lu2
    public final void p(int i) {
        int i2 = 0;
        switch (this.d) {
            case 0:
                RecyclerView recyclerView = ((qb6) this.b).b;
                if (recyclerView != null) {
                    int K = recyclerView.e.K();
                    while (i2 < K) {
                        recyclerView.e.J(i2).offsetLeftAndRight(i);
                        i2++;
                    }
                    break;
                }
                break;
            default:
                RecyclerView recyclerView2 = ((qb6) this.b).b;
                if (recyclerView2 != null) {
                    int K2 = recyclerView2.e.K();
                    while (i2 < K2) {
                        recyclerView2.e.J(i2).offsetTopAndBottom(i);
                        i2++;
                    }
                    break;
                }
                break;
        }
    }
}
