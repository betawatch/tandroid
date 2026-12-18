// default package

import android.content.Context;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class y15 extends jm9 {
    public final /* synthetic */ e25 c;

    public y15(e25 e25Var) {
        this.c = e25Var;
    }

    @Override // an9
    public final boolean D(co9 co9Var) {
        return co9Var.f == 2;
    }

    @Override // jm9
    public final String F(int i) {
        p07 p07Var;
        int i2 = i - 2;
        e25 e25Var = this.c;
        ArrayList arrayList = e25Var.f0;
        if (e25Var.g0) {
            if (i2 == 0) {
                return null;
            }
            i2 = i - 3;
        } else if (e25Var.h0) {
            if (i2 >= 0 && i2 < arrayList.size()) {
                return on6.e0(((aqb) arrayList.get(i2)).d / 1000, true);
            }
            i2 -= arrayList.size();
        }
        List list = e25Var.j0;
        if (list == null || i2 < 0 || i2 >= list.size() || (p07Var = (p07) e25Var.j0.get(i2)) == null) {
            return null;
        }
        long j = p07Var.D;
        if (Build.VERSION.SDK_INT <= 28) {
            j /= 1000;
        }
        return on6.e0(j, true);
    }

    @Override // jm9
    public final void G(bn9 bn9Var, float f, int[] iArr) {
        int e = e();
        float width = (bn9Var.getWidth() - bn9Var.getPaddingLeft()) - bn9Var.getPaddingRight();
        e25 e25Var = this.c;
        z42 z42Var = e25Var.e;
        float f2 = z42Var.J;
        int i = (int) (((int) (width / f2)) * e25Var.S);
        int ceil = (int) Math.ceil(e / f2);
        float X1 = (cm.X1(f, 0, Math.max(0, r1 - ((cm.q.y - bn9Var.getPaddingTop()) - bn9Var.getPaddingBottom()))) / (ceil * i)) * ceil;
        int round = Math.round(X1);
        iArr[0] = Math.max(0, z42Var.J * round) + 2;
        iArr[1] = bn9Var.getPaddingTop() + ((int) ((X1 - round) * i));
    }

    @Override // jm9
    public final float H(bn9 bn9Var) {
        int e = e();
        float width = (bn9Var.getWidth() - bn9Var.getPaddingLeft()) - bn9Var.getPaddingRight();
        float f = this.c.e.J;
        return (Math.max(0, bn9Var.computeVerticalScrollOffset() - r4.getPadding()) - bn9Var.getPaddingTop()) / ((((int) Math.ceil(e / f)) * ((int) (((int) (width / f)) * r4.S))) - (cm.q.y - bn9Var.getPaddingTop()));
    }

    @Override // gn9
    public final int b() {
        return e() + 3;
    }

    @Override // gn9
    public final int d(int i) {
        if (i == 0 || i == b() - 1) {
            return 0;
        }
        return i == 1 ? 1 : 2;
    }

    @Override // gn9
    public final int e() {
        e25 e25Var = this.c;
        List list = e25Var.j0;
        int size = list == null ? 0 : list.size();
        return e25Var.g0 ? size + 1 : e25Var.h0 ? e25Var.f0.size() + size : size;
    }

    @Override // gn9
    public final void t(co9 co9Var, int i) {
        e25 e25Var = this.c;
        ArrayList arrayList = e25Var.n0;
        ArrayList arrayList2 = e25Var.f0;
        int i2 = co9Var.f;
        View view = co9Var.a;
        if (i2 == 0) {
            ((b25) view).a = i == 0 ? e25Var.getPadding() : -1;
            return;
        }
        if (i2 == 2) {
            a25 a25Var = (a25) view;
            char c = 1;
            byte b = 0;
            boolean z = i == 2;
            boolean z2 = i == 4;
            a25Var.b0 = z;
            a25Var.c0 = z2;
            a25Var.Q = new x15(this, a25Var, b);
            a25Var.R = new x15(this, a25Var, c == true ? 1 : 0);
            int i3 = i - 2;
            if (e25Var.g0) {
                if (i3 == 0) {
                    a25Var.f(-1, false, false);
                    a25Var.e(arrayList2.size(), (aqb) arrayList2.get(0));
                    return;
                }
                i3 = i - 3;
            } else if (e25Var.h0) {
                if (i3 >= 0 && i3 < arrayList2.size()) {
                    a25Var.f(-1, false, false);
                    a25Var.e(0, (aqb) arrayList2.get(i3));
                    return;
                }
                i3 -= arrayList2.size();
            }
            List list = e25Var.j0;
            if (list == null || i3 < 0 || i3 >= list.size()) {
                return;
            }
            p07 p07Var = (p07) e25Var.j0.get(i3);
            a25Var.f(arrayList.indexOf(p07Var), !arrayList.isEmpty() || e25Var.U, a25Var.W == p07Var);
            a25Var.W = p07Var;
            a25Var.g((p07Var == null || !p07Var.b || p07Var.d()) ? null : cm.h0(p07Var.E, false, false));
            a25Var.J = null;
            if (p07Var == null) {
                a25Var.S = null;
            } else if (p07Var.b) {
                a25Var.S = on6.M0(2131753918, null) + ", " + on6.z(p07Var.E);
            } else {
                a25Var.S = on6.M0(2131753933, null);
            }
            a25Var.b(p07Var);
            a25Var.invalidate();
            if (e25Var.Q) {
                a25Var.M.setOnClickListener(new b0(this, p07Var, a25Var, (byte) 29));
            }
        }
    }

    @Override // gn9
    public final co9 x(ViewGroup viewGroup, int i) {
        View a25Var;
        e25 e25Var = this.c;
        if (i == 0) {
            a25Var = new b25(e25Var, e25Var.getContext());
        } else if (i == 1) {
            Context context = e25Var.getContext();
            boolean z = e25Var.P;
            b6 b6Var = new b6(context, (byte) 15);
            b6Var.setPadding(cm.M(z ? 14.0f : 16.0f), cm.M(16.0f), cm.M(8.0f), cm.M(10.0f));
            TextView textView = new TextView(context);
            textView.setTextSize(1, 16.0f);
            textView.setTextColor(-1);
            textView.setTypeface(cm.o());
            textView.setText(e25Var.getTitle());
            b6Var.addView(textView, zdf.d(-1, -1.0f, v18.D1, 0.0f, 0.0f, z ? 32.0f : 0.0f, 0.0f));
            e25Var.o0 = b6Var;
            a25Var = b6Var;
        } else {
            a25Var = new a25(e25Var.getContext(), e25Var.b, e25Var.S, e25Var.Q);
        }
        return new lm9(a25Var);
    }

    @Override // gn9
    public final void y(co9 co9Var) {
        e25 e25Var = this.c;
        ArrayList arrayList = e25Var.n0;
        if (co9Var.f == 2) {
            a25 a25Var = (a25) co9Var.a;
            Object obj = a25Var.W;
            if (!(obj instanceof p07)) {
                a25Var.f(-1, false, false);
            } else {
                a25Var.f(arrayList.indexOf((p07) obj), !arrayList.isEmpty() || e25Var.U, false);
            }
        }
    }
}
