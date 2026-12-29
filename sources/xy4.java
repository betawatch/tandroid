// default package

import android.content.Context;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final class xy4 extends kg9 {
    public final /* synthetic */ dz4 c;

    public xy4(dz4 dz4Var) {
        this.c = dz4Var;
    }

    @Override // bh9
    public final boolean D(ci9 ci9Var) {
        return ci9Var.f == 2;
    }

    @Override // kg9
    public final String F(int i) {
        bw6 bw6Var;
        int i2 = i - 2;
        dz4 dz4Var = this.c;
        ArrayList arrayList = dz4Var.f0;
        if (dz4Var.g0) {
            if (i2 == 0) {
                return null;
            }
            i2 = i - 3;
        } else if (dz4Var.h0) {
            if (i2 >= 0 && i2 < arrayList.size()) {
                return fj6.e0(((fib) arrayList.get(i2)).d / 1000, true);
            }
            i2 -= arrayList.size();
        }
        List list = dz4Var.j0;
        if (list == null || i2 < 0 || i2 >= list.size() || (bw6Var = (bw6) dz4Var.j0.get(i2)) == null) {
            return null;
        }
        long j = bw6Var.D;
        if (Build.VERSION.SDK_INT <= 28) {
            j /= 1000;
        }
        return fj6.e0(j, true);
    }

    @Override // kg9
    public final void G(ch9 ch9Var, float f, int[] iArr) {
        int e = e();
        float width = (ch9Var.getWidth() - ch9Var.getPaddingLeft()) - ch9Var.getPaddingRight();
        dz4 dz4Var = this.c;
        s32 s32Var = dz4Var.e;
        float f2 = s32Var.J;
        int i = (int) (((int) (width / f2)) * dz4Var.S);
        int ceil = (int) Math.ceil(e / f2);
        float Y1 = (nm.Y1(f, 0, Math.max(0, r1 - ((nm.q.y - ch9Var.getPaddingTop()) - ch9Var.getPaddingBottom()))) / (ceil * i)) * ceil;
        int round = Math.round(Y1);
        iArr[0] = Math.max(0, s32Var.J * round) + 2;
        iArr[1] = ch9Var.getPaddingTop() + ((int) ((Y1 - round) * i));
    }

    @Override // kg9
    public final float H(ch9 ch9Var) {
        int e = e();
        float width = (ch9Var.getWidth() - ch9Var.getPaddingLeft()) - ch9Var.getPaddingRight();
        float f = this.c.e.J;
        return (Math.max(0, ch9Var.computeVerticalScrollOffset() - r4.getPadding()) - ch9Var.getPaddingTop()) / ((((int) Math.ceil(e / f)) * ((int) (((int) (width / f)) * r4.S))) - (nm.q.y - ch9Var.getPaddingTop()));
    }

    @Override // gh9
    public final int b() {
        return e() + 3;
    }

    @Override // gh9
    public final int d(int i) {
        if (i == 0 || i == b() - 1) {
            return 0;
        }
        return i == 1 ? 1 : 2;
    }

    @Override // gh9
    public final int e() {
        dz4 dz4Var = this.c;
        List list = dz4Var.j0;
        int size = list == null ? 0 : list.size();
        return dz4Var.g0 ? size + 1 : dz4Var.h0 ? dz4Var.f0.size() + size : size;
    }

    @Override // gh9
    public final void t(ci9 ci9Var, int i) {
        dz4 dz4Var = this.c;
        ArrayList arrayList = dz4Var.n0;
        ArrayList arrayList2 = dz4Var.f0;
        int i2 = ci9Var.f;
        View view = ci9Var.a;
        if (i2 == 0) {
            ((az4) view).a = i == 0 ? dz4Var.getPadding() : -1;
            return;
        }
        if (i2 == 2) {
            zy4 zy4Var = (zy4) view;
            char c = 1;
            byte b = 0;
            boolean z = i == 2;
            boolean z2 = i == 4;
            zy4Var.b0 = z;
            zy4Var.c0 = z2;
            zy4Var.Q = new wy4(this, zy4Var, b);
            zy4Var.R = new wy4(this, zy4Var, c == true ? 1 : 0);
            int i3 = i - 2;
            if (dz4Var.g0) {
                if (i3 == 0) {
                    zy4Var.f(-1, false, false);
                    zy4Var.e(arrayList2.size(), (fib) arrayList2.get(0));
                    return;
                }
                i3 = i - 3;
            } else if (dz4Var.h0) {
                if (i3 >= 0 && i3 < arrayList2.size()) {
                    zy4Var.f(-1, false, false);
                    zy4Var.e(0, (fib) arrayList2.get(i3));
                    return;
                }
                i3 -= arrayList2.size();
            }
            List list = dz4Var.j0;
            if (list == null || i3 < 0 || i3 >= list.size()) {
                return;
            }
            bw6 bw6Var = (bw6) dz4Var.j0.get(i3);
            zy4Var.f(arrayList.indexOf(bw6Var), !arrayList.isEmpty() || dz4Var.U, zy4Var.W == bw6Var);
            zy4Var.W = bw6Var;
            zy4Var.g((bw6Var == null || !bw6Var.b || bw6Var.d()) ? null : nm.h0(bw6Var.E, false, false));
            zy4Var.J = null;
            if (bw6Var == null) {
                zy4Var.S = null;
            } else if (bw6Var.b) {
                zy4Var.S = fj6.M0(2131753886, null) + ", " + fj6.z(bw6Var.E);
            } else {
                zy4Var.S = fj6.M0(2131753901, null);
            }
            zy4Var.b(bw6Var);
            zy4Var.invalidate();
            if (dz4Var.Q) {
                zy4Var.M.setOnClickListener(new b0(this, bw6Var, zy4Var, (byte) 29));
            }
        }
    }

    @Override // gh9
    public final ci9 x(ViewGroup viewGroup, int i) {
        View zy4Var;
        dz4 dz4Var = this.c;
        if (i == 0) {
            zy4Var = new az4(dz4Var, dz4Var.getContext());
        } else if (i == 1) {
            Context context = dz4Var.getContext();
            boolean z = dz4Var.P;
            a6 a6Var = new a6(context, (byte) 17);
            a6Var.setPadding(nm.M(z ? 14.0f : 16.0f), nm.M(16.0f), nm.M(8.0f), nm.M(10.0f));
            TextView textView = new TextView(context);
            textView.setTextSize(1, 16.0f);
            textView.setTextColor(-1);
            textView.setTypeface(nm.o());
            textView.setText(dz4Var.getTitle());
            a6Var.addView(textView, euh.d(-1, -1.0f, ex7.D1, 0.0f, 0.0f, z ? 32.0f : 0.0f, 0.0f));
            dz4Var.o0 = a6Var;
            zy4Var = a6Var;
        } else {
            zy4Var = new zy4(dz4Var.getContext(), dz4Var.b, dz4Var.S, dz4Var.Q);
        }
        return new mg9(zy4Var);
    }

    @Override // gh9
    public final void y(ci9 ci9Var) {
        dz4 dz4Var = this.c;
        ArrayList arrayList = dz4Var.n0;
        if (ci9Var.f == 2) {
            zy4 zy4Var = (zy4) ci9Var.a;
            Object obj = zy4Var.W;
            if (!(obj instanceof bw6)) {
                zy4Var.f(-1, false, false);
            } else {
                zy4Var.f(arrayList.indexOf((bw6) obj), !arrayList.isEmpty() || dz4Var.U, false);
            }
        }
    }
}
