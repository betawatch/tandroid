// default package

import android.content.Context;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class vx4 extends mf9 {
    public final /* synthetic */ by4 c;

    public vx4(by4 by4Var) {
        this.c = by4Var;
    }

    @Override // dg9
    public final boolean D(fh9 fh9Var) {
        return fh9Var.f == 2;
    }

    @Override // mf9
    public final String F(int i) {
        uu6 uu6Var;
        int i2 = i - 2;
        by4 by4Var = this.c;
        ArrayList arrayList = by4Var.c0;
        if (by4Var.d0) {
            if (i2 == 0) {
                return null;
            }
            i2 = i - 3;
        } else if (by4Var.e0) {
            if (i2 >= 0 && i2 < arrayList.size()) {
                return ii6.e0(((gib) arrayList.get(i2)).d / 1000, true);
            }
            i2 -= arrayList.size();
        }
        List list = by4Var.g0;
        if (list == null || i2 < 0 || i2 >= list.size() || (uu6Var = (uu6) by4Var.g0.get(i2)) == null) {
            return null;
        }
        long j = uu6Var.D;
        if (Build.VERSION.SDK_INT <= 28) {
            j /= 1000;
        }
        return ii6.e0(j, true);
    }

    @Override // mf9
    public final void G(eg9 eg9Var, float f, int[] iArr) {
        int e = e();
        float width = (eg9Var.getWidth() - eg9Var.getPaddingLeft()) - eg9Var.getPaddingRight();
        by4 by4Var = this.c;
        js0 js0Var = by4Var.e;
        float f2 = js0Var.J;
        int i = (int) (((int) (width / f2)) * by4Var.P);
        int ceil = (int) Math.ceil(e / f2);
        float X1 = (bm.X1(f, 0, Math.max(0, r1 - ((bm.q.y - eg9Var.getPaddingTop()) - eg9Var.getPaddingBottom()))) / (ceil * i)) * ceil;
        int round = Math.round(X1);
        iArr[0] = Math.max(0, js0Var.J * round) + 2;
        iArr[1] = eg9Var.getPaddingTop() + ((int) ((X1 - round) * i));
    }

    @Override // mf9
    public final float H(eg9 eg9Var) {
        int e = e();
        float width = (eg9Var.getWidth() - eg9Var.getPaddingLeft()) - eg9Var.getPaddingRight();
        float f = this.c.e.J;
        return (Math.max(0, eg9Var.computeVerticalScrollOffset() - r4.getPadding()) - eg9Var.getPaddingTop()) / ((((int) Math.ceil(e / f)) * ((int) (((int) (width / f)) * r4.P))) - (bm.q.y - eg9Var.getPaddingTop()));
    }

    @Override // jg9
    public final int b() {
        return e() + 3;
    }

    @Override // jg9
    public final int d(int i) {
        if (i == 0 || i == b() - 1) {
            return 0;
        }
        return i == 1 ? 1 : 2;
    }

    @Override // jg9
    public final int e() {
        by4 by4Var = this.c;
        List list = by4Var.g0;
        int size = list == null ? 0 : list.size();
        return by4Var.d0 ? size + 1 : by4Var.e0 ? by4Var.c0.size() + size : size;
    }

    @Override // jg9
    public final void t(fh9 fh9Var, int i) {
        by4 by4Var = this.c;
        ArrayList arrayList = by4Var.k0;
        ArrayList arrayList2 = by4Var.c0;
        int i2 = fh9Var.f;
        View view = fh9Var.a;
        if (i2 == 0) {
            ((yx4) view).a = i == 0 ? by4Var.getPadding() : -1;
            return;
        }
        if (i2 == 2) {
            xx4 xx4Var = (xx4) view;
            char c = 1;
            byte b = 0;
            boolean z = i == 2;
            boolean z2 = i == 4;
            xx4Var.V = z;
            xx4Var.W = z2;
            xx4Var.N = new tx4(this, xx4Var, b);
            xx4Var.O = new tx4(this, xx4Var, c == true ? 1 : 0);
            int i3 = i - 2;
            if (by4Var.d0) {
                if (i3 == 0) {
                    xx4Var.f(-1, false, false);
                    xx4Var.e(arrayList2.size(), (gib) arrayList2.get(0));
                    return;
                }
                i3 = i - 3;
            } else if (by4Var.e0) {
                if (i3 >= 0 && i3 < arrayList2.size()) {
                    xx4Var.f(-1, false, false);
                    xx4Var.e(0, (gib) arrayList2.get(i3));
                    return;
                }
                i3 -= arrayList2.size();
            }
            List list = by4Var.g0;
            if (list == null || i3 < 0 || i3 >= list.size()) {
                return;
            }
            uu6 uu6Var = (uu6) by4Var.g0.get(i3);
            xx4Var.f(arrayList.indexOf(uu6Var), !arrayList.isEmpty() || by4Var.R, xx4Var.T == uu6Var);
            xx4Var.T = uu6Var;
            xx4Var.g((uu6Var == null || !uu6Var.b || uu6Var.d()) ? null : bm.h0(uu6Var.E, false, false));
            xx4Var.G = null;
            if (uu6Var == null) {
                xx4Var.P = null;
            } else if (uu6Var.b) {
                xx4Var.P = ii6.M0(2131753918, null) + ", " + ii6.z(uu6Var.E);
            } else {
                xx4Var.P = ii6.M0(2131753933, null);
            }
            xx4Var.b(uu6Var);
            xx4Var.invalidate();
            if (by4Var.N) {
                xx4Var.J.setOnClickListener(new ux4(this, uu6Var, xx4Var, b));
            }
        }
    }

    @Override // jg9
    public final fh9 x(ViewGroup viewGroup, int i) {
        View xx4Var;
        by4 by4Var = this.c;
        if (i == 0) {
            xx4Var = new yx4(by4Var, by4Var.getContext());
        } else if (i == 1) {
            Context context = by4Var.getContext();
            boolean z = by4Var.M;
            b6 b6Var = new b6(context, (byte) 15);
            b6Var.setPadding(bm.M(z ? 14.0f : 16.0f), bm.M(16.0f), bm.M(8.0f), bm.M(10.0f));
            TextView textView = new TextView(context);
            textView.setTextSize(1, 16.0f);
            textView.setTextColor(-1);
            textView.setTypeface(bm.o());
            textView.setText(by4Var.getTitle());
            b6Var.addView(textView, j3f.d(-1, -1.0f, sv7.D1, 0.0f, 0.0f, z ? 32.0f : 0.0f, 0.0f));
            by4Var.l0 = b6Var;
            xx4Var = b6Var;
        } else {
            xx4Var = new xx4(by4Var.getContext(), by4Var.b, by4Var.P, by4Var.N);
        }
        return new of9(xx4Var);
    }

    @Override // jg9
    public final void y(fh9 fh9Var) {
        by4 by4Var = this.c;
        ArrayList arrayList = by4Var.k0;
        if (fh9Var.f == 2) {
            xx4 xx4Var = (xx4) fh9Var.a;
            Object obj = xx4Var.T;
            if (!(obj instanceof uu6)) {
                xx4Var.f(-1, false, false);
            } else {
                xx4Var.f(arrayList.indexOf((uu6) obj), !arrayList.isEmpty() || by4Var.R, false);
            }
        }
    }
}
