// default package

import android.content.Context;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final class w25 extends wn9 {
    public final /* synthetic */ c35 c;

    public w25(c35 c35Var) {
        this.c = c35Var;
    }

    @Override // no9
    public final boolean D(pp9 pp9Var) {
        return pp9Var.f == 2;
    }

    @Override // wn9
    public final String F(int i) {
        t17 t17Var;
        int i2 = i - 2;
        c35 c35Var = this.c;
        ArrayList arrayList = c35Var.f0;
        if (c35Var.g0) {
            if (i2 == 0) {
                return null;
            }
            i2 = i - 3;
        } else if (c35Var.h0) {
            if (i2 >= 0 && i2 < arrayList.size()) {
                return qo6.e0(((urb) arrayList.get(i2)).d / 1000, true);
            }
            i2 -= arrayList.size();
        }
        List list = c35Var.j0;
        if (list == null || i2 < 0 || i2 >= list.size() || (t17Var = (t17) c35Var.j0.get(i2)) == null) {
            return null;
        }
        long j = t17Var.D;
        if (Build.VERSION.SDK_INT <= 28) {
            j /= 1000;
        }
        return qo6.e0(j, true);
    }

    @Override // wn9
    public final void G(oo9 oo9Var, float f, int[] iArr) {
        int e = e();
        float width = (oo9Var.getWidth() - oo9Var.getPaddingLeft()) - oo9Var.getPaddingRight();
        c35 c35Var = this.c;
        p52 p52Var = c35Var.e;
        float f2 = p52Var.J;
        int i = (int) (((int) (width / f2)) * c35Var.S);
        int ceil = (int) Math.ceil(e / f2);
        float Y1 = (an.Y1(f, 0, Math.max(0, r1 - ((an.q.y - oo9Var.getPaddingTop()) - oo9Var.getPaddingBottom()))) / (ceil * i)) * ceil;
        int round = Math.round(Y1);
        iArr[0] = Math.max(0, p52Var.J * round) + 2;
        iArr[1] = oo9Var.getPaddingTop() + ((int) ((Y1 - round) * i));
    }

    @Override // wn9
    public final float H(oo9 oo9Var) {
        int e = e();
        float width = (oo9Var.getWidth() - oo9Var.getPaddingLeft()) - oo9Var.getPaddingRight();
        float f = this.c.e.J;
        return (Math.max(0, oo9Var.computeVerticalScrollOffset() - r4.getPadding()) - oo9Var.getPaddingTop()) / ((((int) Math.ceil(e / f)) * ((int) (((int) (width / f)) * r4.S))) - (an.q.y - oo9Var.getPaddingTop()));
    }

    @Override // to9
    public final int b() {
        return e() + 3;
    }

    @Override // to9
    public final int d(int i) {
        if (i == 0 || i == b() - 1) {
            return 0;
        }
        return i == 1 ? 1 : 2;
    }

    @Override // to9
    public final int e() {
        c35 c35Var = this.c;
        List list = c35Var.j0;
        int size = list == null ? 0 : list.size();
        return c35Var.g0 ? size + 1 : c35Var.h0 ? c35Var.f0.size() + size : size;
    }

    @Override // to9
    public final void t(pp9 pp9Var, int i) {
        c35 c35Var = this.c;
        ArrayList arrayList = c35Var.n0;
        ArrayList arrayList2 = c35Var.f0;
        int i2 = pp9Var.f;
        View view = pp9Var.a;
        if (i2 == 0) {
            ((z25) view).a = i == 0 ? c35Var.getPadding() : -1;
            return;
        }
        if (i2 == 2) {
            y25 y25Var = (y25) view;
            char c = 1;
            byte b = 0;
            boolean z = i == 2;
            boolean z2 = i == 4;
            y25Var.b0 = z;
            y25Var.c0 = z2;
            y25Var.Q = new v25(this, y25Var, b);
            y25Var.R = new v25(this, y25Var, c == true ? 1 : 0);
            int i3 = i - 2;
            if (c35Var.g0) {
                if (i3 == 0) {
                    y25Var.f(-1, false, false);
                    y25Var.e(arrayList2.size(), (urb) arrayList2.get(0));
                    return;
                }
                i3 = i - 3;
            } else if (c35Var.h0) {
                if (i3 >= 0 && i3 < arrayList2.size()) {
                    y25Var.f(-1, false, false);
                    y25Var.e(0, (urb) arrayList2.get(i3));
                    return;
                }
                i3 -= arrayList2.size();
            }
            List list = c35Var.j0;
            if (list == null || i3 < 0 || i3 >= list.size()) {
                return;
            }
            t17 t17Var = (t17) c35Var.j0.get(i3);
            y25Var.f(arrayList.indexOf(t17Var), !arrayList.isEmpty() || c35Var.U, y25Var.W == t17Var);
            y25Var.W = t17Var;
            y25Var.g((t17Var == null || !t17Var.b || t17Var.d()) ? null : an.h0(t17Var.E, false, false));
            y25Var.J = null;
            if (t17Var == null) {
                y25Var.S = null;
            } else if (t17Var.b) {
                y25Var.S = qo6.M0(2131753886, null) + ", " + qo6.z(t17Var.E);
            } else {
                y25Var.S = qo6.M0(2131753901, null);
            }
            y25Var.b(t17Var);
            y25Var.invalidate();
            if (c35Var.Q) {
                y25Var.M.setOnClickListener(new b0(this, t17Var, y25Var, (byte) 29));
            }
        }
    }

    @Override // to9
    public final pp9 x(ViewGroup viewGroup, int i) {
        View y25Var;
        c35 c35Var = this.c;
        if (i == 0) {
            y25Var = new z25(c35Var, c35Var.getContext());
        } else if (i == 1) {
            Context context = c35Var.getContext();
            boolean z = c35Var.P;
            b6 b6Var = new b6(context, (byte) 16);
            b6Var.setPadding(an.M(z ? 14.0f : 16.0f), an.M(16.0f), an.M(8.0f), an.M(10.0f));
            TextView textView = new TextView(context);
            textView.setTextSize(1, 16.0f);
            textView.setTextColor(-1);
            textView.setTypeface(an.o());
            textView.setText(c35Var.getTitle());
            b6Var.addView(textView, tzg.d(-1, -1.0f, e38.D1, 0.0f, 0.0f, z ? 32.0f : 0.0f, 0.0f));
            c35Var.o0 = b6Var;
            y25Var = b6Var;
        } else {
            y25Var = new y25(c35Var.getContext(), c35Var.b, c35Var.S, c35Var.Q);
        }
        return new yn9(y25Var);
    }

    @Override // to9
    public final void y(pp9 pp9Var) {
        c35 c35Var = this.c;
        ArrayList arrayList = c35Var.n0;
        if (pp9Var.f == 2) {
            y25 y25Var = (y25) pp9Var.a;
            Object obj = y25Var.W;
            if (!(obj instanceof t17)) {
                y25Var.f(-1, false, false);
            } else {
                y25Var.f(arrayList.indexOf((t17) obj), !arrayList.isEmpty() || c35Var.U, false);
            }
        }
    }
}
