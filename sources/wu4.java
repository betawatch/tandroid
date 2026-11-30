// default package

import android.content.Context;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class wu4 extends z99 {
    public final /* synthetic */ cv4 c;

    public wu4(cv4 cv4Var) {
        this.c = cv4Var;
    }

    @Override // qa9
    public final boolean D(ub9 ub9Var) {
        return ub9Var.f == 2;
    }

    @Override // z99
    public final String F(int i) {
        uq6 uq6Var;
        int i2 = i - 2;
        cv4 cv4Var = this.c;
        ArrayList arrayList = cv4Var.c0;
        if (cv4Var.d0) {
            if (i2 == 0) {
                return null;
            }
            i2 = i - 3;
        } else if (cv4Var.e0) {
            if (i2 >= 0 && i2 < arrayList.size()) {
                return xd6.e0(((zbb) arrayList.get(i2)).d / 1000, true);
            }
            i2 -= arrayList.size();
        }
        List list = cv4Var.g0;
        if (list == null || i2 < 0 || i2 >= list.size() || (uq6Var = (uq6) cv4Var.g0.get(i2)) == null) {
            return null;
        }
        long j = uq6Var.D;
        if (Build.VERSION.SDK_INT <= 28) {
            j /= 1000;
        }
        return xd6.e0(j, true);
    }

    @Override // z99
    public final void G(ra9 ra9Var, float f, int[] iArr) {
        int e = e();
        float width = (ra9Var.getWidth() - ra9Var.getPaddingLeft()) - ra9Var.getPaddingRight();
        cv4 cv4Var = this.c;
        ar0 ar0Var = cv4Var.e;
        float f2 = ar0Var.J;
        int i = (int) (((int) (width / f2)) * cv4Var.P);
        int ceil = (int) Math.ceil(e / f2);
        float V1 = (hl.V1(f, 0, Math.max(0, r1 - ((hl.q.y - ra9Var.getPaddingTop()) - ra9Var.getPaddingBottom()))) / (ceil * i)) * ceil;
        int round = Math.round(V1);
        iArr[0] = Math.max(0, ar0Var.J * round) + 2;
        iArr[1] = ra9Var.getPaddingTop() + ((int) ((V1 - round) * i));
    }

    @Override // z99
    public final float H(ra9 ra9Var) {
        int e = e();
        float width = (ra9Var.getWidth() - ra9Var.getPaddingLeft()) - ra9Var.getPaddingRight();
        float f = this.c.e.J;
        return (Math.max(0, ra9Var.computeVerticalScrollOffset() - r4.getPadding()) - ra9Var.getPaddingTop()) / ((((int) Math.ceil(e / f)) * ((int) (((int) (width / f)) * r4.P))) - (hl.q.y - ra9Var.getPaddingTop()));
    }

    @Override // xa9
    public final int b() {
        return e() + 3;
    }

    @Override // xa9
    public final int d(int i) {
        if (i == 0 || i == b() - 1) {
            return 0;
        }
        return i == 1 ? 1 : 2;
    }

    @Override // xa9
    public final int e() {
        cv4 cv4Var = this.c;
        List list = cv4Var.g0;
        int size = list == null ? 0 : list.size();
        return cv4Var.d0 ? size + 1 : cv4Var.e0 ? cv4Var.c0.size() + size : size;
    }

    @Override // xa9
    public final void t(ub9 ub9Var, int i) {
        cv4 cv4Var = this.c;
        ArrayList arrayList = cv4Var.k0;
        ArrayList arrayList2 = cv4Var.c0;
        int i2 = ub9Var.f;
        View view = ub9Var.a;
        if (i2 == 0) {
            ((zu4) view).a = i == 0 ? cv4Var.getPadding() : -1;
            return;
        }
        if (i2 == 2) {
            yu4 yu4Var = (yu4) view;
            char c = 1;
            byte b = 0;
            boolean z = i == 2;
            boolean z2 = i == 4;
            yu4Var.V = z;
            yu4Var.W = z2;
            yu4Var.N = new vu4(this, yu4Var, b);
            yu4Var.O = new vu4(this, yu4Var, c == true ? 1 : 0);
            int i3 = i - 2;
            if (cv4Var.d0) {
                if (i3 == 0) {
                    yu4Var.f(-1, false, false);
                    yu4Var.e(arrayList2.size(), (zbb) arrayList2.get(0));
                    return;
                }
                i3 = i - 3;
            } else if (cv4Var.e0) {
                if (i3 >= 0 && i3 < arrayList2.size()) {
                    yu4Var.f(-1, false, false);
                    yu4Var.e(0, (zbb) arrayList2.get(i3));
                    return;
                }
                i3 -= arrayList2.size();
            }
            List list = cv4Var.g0;
            if (list == null || i3 < 0 || i3 >= list.size()) {
                return;
            }
            uq6 uq6Var = (uq6) cv4Var.g0.get(i3);
            yu4Var.f(arrayList.indexOf(uq6Var), !arrayList.isEmpty() || cv4Var.R, yu4Var.T == uq6Var);
            yu4Var.T = uq6Var;
            yu4Var.g((uq6Var == null || !uq6Var.b || uq6Var.d()) ? null : hl.h0(uq6Var.E, false, false));
            yu4Var.G = null;
            if (uq6Var == null) {
                yu4Var.P = null;
            } else if (uq6Var.b) {
                yu4Var.P = xd6.M0(2131753918, null) + ", " + xd6.z(uq6Var.E);
            } else {
                yu4Var.P = xd6.M0(2131753933, null);
            }
            yu4Var.b(uq6Var);
            yu4Var.invalidate();
            if (cv4Var.N) {
                yu4Var.J.setOnClickListener(new c0(this, uq6Var, yu4Var, (byte) 29));
            }
        }
    }

    @Override // xa9
    public final ub9 x(ViewGroup viewGroup, int i) {
        View yu4Var;
        cv4 cv4Var = this.c;
        if (i == 0) {
            yu4Var = new zu4(cv4Var, cv4Var.getContext());
        } else if (i == 1) {
            Context context = cv4Var.getContext();
            boolean z = cv4Var.M;
            b6 b6Var = new b6(context, (byte) 15);
            b6Var.setPadding(hl.M(z ? 14.0f : 16.0f), hl.M(16.0f), hl.M(8.0f), hl.M(10.0f));
            TextView textView = new TextView(context);
            textView.setTextSize(1, 16.0f);
            textView.setTextColor(-1);
            textView.setTypeface(hl.o());
            textView.setText(cv4Var.getTitle());
            b6Var.addView(textView, rwe.d(-1, -1.0f, lq7.D1, 0.0f, 0.0f, z ? 32.0f : 0.0f, 0.0f));
            cv4Var.l0 = b6Var;
            yu4Var = b6Var;
        } else {
            yu4Var = new yu4(cv4Var.getContext(), cv4Var.b, cv4Var.P, cv4Var.N);
        }
        return new ba9(yu4Var);
    }

    @Override // xa9
    public final void y(ub9 ub9Var) {
        cv4 cv4Var = this.c;
        ArrayList arrayList = cv4Var.k0;
        if (ub9Var.f == 2) {
            yu4 yu4Var = (yu4) ub9Var.a;
            Object obj = yu4Var.T;
            if (!(obj instanceof uq6)) {
                yu4Var.f(-1, false, false);
            } else {
                yu4Var.f(arrayList.indexOf((uq6) obj), !arrayList.isEmpty() || cv4Var.R, false);
            }
        }
    }
}
