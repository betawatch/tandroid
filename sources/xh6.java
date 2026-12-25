// default package

import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class xh6 {
    public sw2 a;
    public int b;
    public int c;
    public boolean d;
    public boolean e;

    public final void a() {
        boolean z = this.d;
        sw2 sw2Var = this.a;
        this.c = z ? sw2Var.f() : sw2Var.j();
    }

    public final void b(int i, View view) {
        sw2 sw2Var = this.a;
        int k = Integer.MIN_VALUE == sw2Var.a ? 0 : sw2Var.k() - sw2Var.a;
        if (k >= 0) {
            boolean z = this.d;
            sw2 sw2Var2 = this.a;
            if (z) {
                int a = sw2Var2.a(view);
                sw2 sw2Var3 = this.a;
                this.c = (Integer.MIN_VALUE != sw2Var3.a ? sw2Var3.k() - sw2Var3.a : 0) + a;
            } else {
                this.c = sw2Var2.d(view);
            }
            this.b = i;
            return;
        }
        this.b = i;
        boolean z2 = this.d;
        sw2 sw2Var4 = this.a;
        if (!z2) {
            int d = sw2Var4.d(view);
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
        int f2 = (sw2Var4.f() - k) - this.a.a(view);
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
