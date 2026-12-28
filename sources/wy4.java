// default package

import android.content.Context;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final class wy4 extends se9 {
    public final /* synthetic */ cz4 c;

    public wy4(cz4 cz4Var) {
        this.c = cz4Var;
    }

    @Override // jf9
    public final boolean D(kg9 kg9Var) {
        return kg9Var.f == 2;
    }

    @Override // se9
    public final String F(int i) {
        uu6 uu6Var;
        int i2 = i - 2;
        cz4 cz4Var = this.c;
        ArrayList arrayList = cz4Var.f0;
        if (cz4Var.g0) {
            if (i2 == 0) {
                return null;
            }
            i2 = i - 3;
        } else if (cz4Var.h0) {
            if (i2 >= 0 && i2 < arrayList.size()) {
                return ki6.e0(((kgb) arrayList.get(i2)).d / 1000, true);
            }
            i2 -= arrayList.size();
        }
        List list = cz4Var.j0;
        if (list == null || i2 < 0 || i2 >= list.size() || (uu6Var = (uu6) cz4Var.j0.get(i2)) == null) {
            return null;
        }
        long j = uu6Var.D;
        if (Build.VERSION.SDK_INT <= 28) {
            j /= 1000;
        }
        return ki6.e0(j, true);
    }

    @Override // se9
    public final void G(kf9 kf9Var, float f, int[] iArr) {
        int e = e();
        float width = (kf9Var.getWidth() - kf9Var.getPaddingLeft()) - kf9Var.getPaddingRight();
        cz4 cz4Var = this.c;
        r32 r32Var = cz4Var.e;
        float f2 = r32Var.J;
        int i = (int) (((int) (width / f2)) * cz4Var.S);
        int ceil = (int) Math.ceil(e / f2);
        float Y1 = (nm.Y1(f, 0, Math.max(0, r1 - ((nm.q.y - kf9Var.getPaddingTop()) - kf9Var.getPaddingBottom()))) / (ceil * i)) * ceil;
        int round = Math.round(Y1);
        iArr[0] = Math.max(0, r32Var.J * round) + 2;
        iArr[1] = kf9Var.getPaddingTop() + ((int) ((Y1 - round) * i));
    }

    @Override // se9
    public final float H(kf9 kf9Var) {
        int e = e();
        float width = (kf9Var.getWidth() - kf9Var.getPaddingLeft()) - kf9Var.getPaddingRight();
        float f = this.c.e.J;
        return (Math.max(0, kf9Var.computeVerticalScrollOffset() - r4.getPadding()) - kf9Var.getPaddingTop()) / ((((int) Math.ceil(e / f)) * ((int) (((int) (width / f)) * r4.S))) - (nm.q.y - kf9Var.getPaddingTop()));
    }

    @Override // of9
    public final int b() {
        return e() + 3;
    }

    @Override // of9
    public final int d(int i) {
        if (i == 0 || i == b() - 1) {
            return 0;
        }
        return i == 1 ? 1 : 2;
    }

    @Override // of9
    public final int e() {
        cz4 cz4Var = this.c;
        List list = cz4Var.j0;
        int size = list == null ? 0 : list.size();
        return cz4Var.g0 ? size + 1 : cz4Var.h0 ? cz4Var.f0.size() + size : size;
    }

    @Override // of9
    public final void t(kg9 kg9Var, int i) {
        cz4 cz4Var = this.c;
        ArrayList arrayList = cz4Var.n0;
        ArrayList arrayList2 = cz4Var.f0;
        int i2 = kg9Var.f;
        View view = kg9Var.a;
        if (i2 == 0) {
            ((zy4) view).a = i == 0 ? cz4Var.getPadding() : -1;
            return;
        }
        if (i2 == 2) {
            yy4 yy4Var = (yy4) view;
            char c = 1;
            byte b = 0;
            boolean z = i == 2;
            boolean z2 = i == 4;
            yy4Var.b0 = z;
            yy4Var.c0 = z2;
            yy4Var.Q = new vy4(this, yy4Var, b);
            yy4Var.R = new vy4(this, yy4Var, c == true ? 1 : 0);
            int i3 = i - 2;
            if (cz4Var.g0) {
                if (i3 == 0) {
                    yy4Var.f(-1, false, false);
                    yy4Var.e(arrayList2.size(), (kgb) arrayList2.get(0));
                    return;
                }
                i3 = i - 3;
            } else if (cz4Var.h0) {
                if (i3 >= 0 && i3 < arrayList2.size()) {
                    yy4Var.f(-1, false, false);
                    yy4Var.e(0, (kgb) arrayList2.get(i3));
                    return;
                }
                i3 -= arrayList2.size();
            }
            List list = cz4Var.j0;
            if (list == null || i3 < 0 || i3 >= list.size()) {
                return;
            }
            uu6 uu6Var = (uu6) cz4Var.j0.get(i3);
            yy4Var.f(arrayList.indexOf(uu6Var), !arrayList.isEmpty() || cz4Var.U, yy4Var.W == uu6Var);
            yy4Var.W = uu6Var;
            yy4Var.g((uu6Var == null || !uu6Var.b || uu6Var.d()) ? null : nm.h0(uu6Var.E, false, false));
            yy4Var.J = null;
            if (uu6Var == null) {
                yy4Var.S = null;
            } else if (uu6Var.b) {
                yy4Var.S = ki6.M0(2131753886, null) + ", " + ki6.z(uu6Var.E);
            } else {
                yy4Var.S = ki6.M0(2131753901, null);
            }
            yy4Var.b(uu6Var);
            yy4Var.invalidate();
            if (cz4Var.Q) {
                yy4Var.M.setOnClickListener(new b0(this, uu6Var, yy4Var, (byte) 29));
            }
        }
    }

    @Override // of9
    public final kg9 x(ViewGroup viewGroup, int i) {
        View yy4Var;
        cz4 cz4Var = this.c;
        if (i == 0) {
            yy4Var = new zy4(cz4Var, cz4Var.getContext());
        } else if (i == 1) {
            Context context = cz4Var.getContext();
            boolean z = cz4Var.P;
            a6 a6Var = new a6(context, (byte) 17);
            a6Var.setPadding(nm.M(z ? 14.0f : 16.0f), nm.M(16.0f), nm.M(8.0f), nm.M(10.0f));
            TextView textView = new TextView(context);
            textView.setTextSize(1, 16.0f);
            textView.setTextColor(-1);
            textView.setTypeface(nm.o());
            textView.setText(cz4Var.getTitle());
            a6Var.addView(textView, nqh.d(-1, -1.0f, yv7.D1, 0.0f, 0.0f, z ? 32.0f : 0.0f, 0.0f));
            cz4Var.o0 = a6Var;
            yy4Var = a6Var;
        } else {
            yy4Var = new yy4(cz4Var.getContext(), cz4Var.b, cz4Var.S, cz4Var.Q);
        }
        return new ue9(yy4Var);
    }

    @Override // of9
    public final void y(kg9 kg9Var) {
        cz4 cz4Var = this.c;
        ArrayList arrayList = cz4Var.n0;
        if (kg9Var.f == 2) {
            yy4 yy4Var = (yy4) kg9Var.a;
            Object obj = yy4Var.W;
            if (!(obj instanceof uu6)) {
                yy4Var.f(-1, false, false);
            } else {
                yy4Var.f(arrayList.indexOf((uu6) obj), !arrayList.isEmpty() || cz4Var.U, false);
            }
        }
    }
}
