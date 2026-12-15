// default package

import android.content.Context;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class xx4 extends of9 {
    public final /* synthetic */ dy4 c;

    public xx4(dy4 dy4Var) {
        this.c = dy4Var;
    }

    @Override // fg9
    public final boolean D(hh9 hh9Var) {
        return hh9Var.f == 2;
    }

    @Override // of9
    public final String F(int i) {
        wu6 wu6Var;
        int i2 = i - 2;
        dy4 dy4Var = this.c;
        ArrayList arrayList = dy4Var.c0;
        if (dy4Var.d0) {
            if (i2 == 0) {
                return null;
            }
            i2 = i - 3;
        } else if (dy4Var.e0) {
            if (i2 >= 0 && i2 < arrayList.size()) {
                return ki6.e0(((iib) arrayList.get(i2)).d / 1000, true);
            }
            i2 -= arrayList.size();
        }
        List list = dy4Var.g0;
        if (list == null || i2 < 0 || i2 >= list.size() || (wu6Var = (wu6) dy4Var.g0.get(i2)) == null) {
            return null;
        }
        long j = wu6Var.D;
        if (Build.VERSION.SDK_INT <= 28) {
            j /= 1000;
        }
        return ki6.e0(j, true);
    }

    @Override // of9
    public final void G(gg9 gg9Var, float f, int[] iArr) {
        int e = e();
        float width = (gg9Var.getWidth() - gg9Var.getPaddingLeft()) - gg9Var.getPaddingRight();
        dy4 dy4Var = this.c;
        js0 js0Var = dy4Var.e;
        float f2 = js0Var.J;
        int i = (int) (((int) (width / f2)) * dy4Var.P);
        int ceil = (int) Math.ceil(e / f2);
        float X1 = (bm.X1(f, 0, Math.max(0, r1 - ((bm.q.y - gg9Var.getPaddingTop()) - gg9Var.getPaddingBottom()))) / (ceil * i)) * ceil;
        int round = Math.round(X1);
        iArr[0] = Math.max(0, js0Var.J * round) + 2;
        iArr[1] = gg9Var.getPaddingTop() + ((int) ((X1 - round) * i));
    }

    @Override // of9
    public final float H(gg9 gg9Var) {
        int e = e();
        float width = (gg9Var.getWidth() - gg9Var.getPaddingLeft()) - gg9Var.getPaddingRight();
        float f = this.c.e.J;
        return (Math.max(0, gg9Var.computeVerticalScrollOffset() - r4.getPadding()) - gg9Var.getPaddingTop()) / ((((int) Math.ceil(e / f)) * ((int) (((int) (width / f)) * r4.P))) - (bm.q.y - gg9Var.getPaddingTop()));
    }

    @Override // lg9
    public final int b() {
        return e() + 3;
    }

    @Override // lg9
    public final int d(int i) {
        if (i == 0 || i == b() - 1) {
            return 0;
        }
        return i == 1 ? 1 : 2;
    }

    @Override // lg9
    public final int e() {
        dy4 dy4Var = this.c;
        List list = dy4Var.g0;
        int size = list == null ? 0 : list.size();
        return dy4Var.d0 ? size + 1 : dy4Var.e0 ? dy4Var.c0.size() + size : size;
    }

    @Override // lg9
    public final void t(hh9 hh9Var, int i) {
        dy4 dy4Var = this.c;
        ArrayList arrayList = dy4Var.k0;
        ArrayList arrayList2 = dy4Var.c0;
        int i2 = hh9Var.f;
        View view = hh9Var.a;
        if (i2 == 0) {
            ((ay4) view).a = i == 0 ? dy4Var.getPadding() : -1;
            return;
        }
        if (i2 == 2) {
            zx4 zx4Var = (zx4) view;
            char c = 1;
            byte b = 0;
            boolean z = i == 2;
            boolean z2 = i == 4;
            zx4Var.V = z;
            zx4Var.W = z2;
            zx4Var.N = new vx4(this, zx4Var, b);
            zx4Var.O = new vx4(this, zx4Var, c == true ? 1 : 0);
            int i3 = i - 2;
            if (dy4Var.d0) {
                if (i3 == 0) {
                    zx4Var.f(-1, false, false);
                    zx4Var.e(arrayList2.size(), (iib) arrayList2.get(0));
                    return;
                }
                i3 = i - 3;
            } else if (dy4Var.e0) {
                if (i3 >= 0 && i3 < arrayList2.size()) {
                    zx4Var.f(-1, false, false);
                    zx4Var.e(0, (iib) arrayList2.get(i3));
                    return;
                }
                i3 -= arrayList2.size();
            }
            List list = dy4Var.g0;
            if (list == null || i3 < 0 || i3 >= list.size()) {
                return;
            }
            wu6 wu6Var = (wu6) dy4Var.g0.get(i3);
            zx4Var.f(arrayList.indexOf(wu6Var), !arrayList.isEmpty() || dy4Var.R, zx4Var.T == wu6Var);
            zx4Var.T = wu6Var;
            zx4Var.g((wu6Var == null || !wu6Var.b || wu6Var.d()) ? null : bm.h0(wu6Var.E, false, false));
            zx4Var.G = null;
            if (wu6Var == null) {
                zx4Var.P = null;
            } else if (wu6Var.b) {
                zx4Var.P = ki6.M0(2131753918, null) + ", " + ki6.z(wu6Var.E);
            } else {
                zx4Var.P = ki6.M0(2131753933, null);
            }
            zx4Var.b(wu6Var);
            zx4Var.invalidate();
            if (dy4Var.N) {
                zx4Var.J.setOnClickListener(new wx4(this, wu6Var, zx4Var, b));
            }
        }
    }

    @Override // lg9
    public final hh9 x(ViewGroup viewGroup, int i) {
        View zx4Var;
        dy4 dy4Var = this.c;
        if (i == 0) {
            zx4Var = new ay4(dy4Var, dy4Var.getContext());
        } else if (i == 1) {
            Context context = dy4Var.getContext();
            boolean z = dy4Var.M;
            b6 b6Var = new b6(context, (byte) 15);
            b6Var.setPadding(bm.M(z ? 14.0f : 16.0f), bm.M(16.0f), bm.M(8.0f), bm.M(10.0f));
            TextView textView = new TextView(context);
            textView.setTextSize(1, 16.0f);
            textView.setTextColor(-1);
            textView.setTypeface(bm.o());
            textView.setText(dy4Var.getTitle());
            b6Var.addView(textView, l3f.d(-1, -1.0f, uv7.D1, 0.0f, 0.0f, z ? 32.0f : 0.0f, 0.0f));
            dy4Var.l0 = b6Var;
            zx4Var = b6Var;
        } else {
            zx4Var = new zx4(dy4Var.getContext(), dy4Var.b, dy4Var.P, dy4Var.N);
        }
        return new qf9(zx4Var);
    }

    @Override // lg9
    public final void y(hh9 hh9Var) {
        dy4 dy4Var = this.c;
        ArrayList arrayList = dy4Var.k0;
        if (hh9Var.f == 2) {
            zx4 zx4Var = (zx4) hh9Var.a;
            Object obj = zx4Var.T;
            if (!(obj instanceof wu6)) {
                zx4Var.f(-1, false, false);
            } else {
                zx4Var.f(arrayList.indexOf((wu6) obj), !arrayList.isEmpty() || dy4Var.R, false);
            }
        }
    }
}
