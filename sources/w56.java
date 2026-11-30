// default package

import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class w56 {
    public es2 a;
    public int b;
    public int c;
    public boolean d;
    public boolean e;

    public final void a() {
        boolean z = this.d;
        es2 es2Var = this.a;
        this.c = z ? es2Var.f() : es2Var.j();
    }

    public final void b(int i, View view) {
        es2 es2Var = this.a;
        int k = Integer.MIN_VALUE == es2Var.a ? 0 : es2Var.k() - es2Var.a;
        if (k >= 0) {
            boolean z = this.d;
            es2 es2Var2 = this.a;
            if (z) {
                int a = es2Var2.a(view);
                es2 es2Var3 = this.a;
                this.c = (Integer.MIN_VALUE != es2Var3.a ? es2Var3.k() - es2Var3.a : 0) + a;
            } else {
                this.c = es2Var2.d(view);
            }
            this.b = i;
            return;
        }
        this.b = i;
        boolean z2 = this.d;
        es2 es2Var4 = this.a;
        if (!z2) {
            int d = es2Var4.d(view);
            int j = d - this.a.j();
            this.c = d;
            if (j > 0) {
                int f = (this.a.f() - Math.min(0, (this.a.f() - k) - this.a.a(view))) - (this.a.b(view) + d);
                if (f < 0) {
                    this.c -= Math.min(j, -f);
                    return;
                }
                return;
            }
            return;
        }
        int f2 = (es2Var4.f() - k) - this.a.a(view);
        this.c = this.a.f() - f2;
        if (f2 > 0) {
            int b = this.c - this.a.b(view);
            int j2 = this.a.j();
            int min = b - (Math.min(this.a.d(view) - j2, 0) + j2);
            if (min < 0) {
                this.c = Math.min(f2, -min) + this.c;
            }
        }
    }

    public final void c() {
        this.b = -1;
        this.c = TLObject.FLAG_31;
        this.d = false;
        this.e = false;
    }

    public final String toString() {
        return "AnchorInfo{mPosition=" + this.b + ", mCoordinate=" + this.c + ", mLayoutFromEnd=" + this.d + ", mValid=" + this.e + '}';
    }
}
