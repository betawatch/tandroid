// default package

import android.content.Context;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class wu4 extends c99 {
    public final /* synthetic */ cv4 c;

    public wu4(cv4 cv4Var) {
        this.c = cv4Var;
    }

    @Override // t99
    public final boolean D(xa9 xa9Var) {
        return xa9Var.f == 2;
    }

    @Override // c99
    public final String F(int i) {
        lq6 lq6Var;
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
                return nd6.e0(((zab) arrayList.get(i2)).d / 1000, true);
            }
            i2 -= arrayList.size();
        }
        List list = cv4Var.g0;
        if (list == null || i2 < 0 || i2 >= list.size() || (lq6Var = (lq6) cv4Var.g0.get(i2)) == null) {
            return null;
        }
        long j = lq6Var.D;
        if (Build.VERSION.SDK_INT <= 28) {
            j /= 1000;
        }
        return nd6.e0(j, true);
    }

    @Override // c99
    public final void G(u99 u99Var, float f, int[] iArr) {
        int e = e();
        float width = (u99Var.getWidth() - u99Var.getPaddingLeft()) - u99Var.getPaddingRight();
        cv4 cv4Var = this.c;
        as0 as0Var = cv4Var.e;
        float f2 = as0Var.J;
        int i = (int) (((int) (width / f2)) * cv4Var.P);
        int ceil = (int) Math.ceil(e / f2);
        float U1 = (hm.U1(f, 0, Math.max(0, r1 - ((hm.q.y - u99Var.getPaddingTop()) - u99Var.getPaddingBottom()))) / (ceil * i)) * ceil;
        int round = Math.round(U1);
        iArr[0] = Math.max(0, as0Var.J * round) + 2;
        iArr[1] = u99Var.getPaddingTop() + ((int) ((U1 - round) * i));
    }

    @Override // c99
    public final float H(u99 u99Var) {
        int e = e();
        float width = (u99Var.getWidth() - u99Var.getPaddingLeft()) - u99Var.getPaddingRight();
        float f = this.c.e.J;
        return (Math.max(0, u99Var.computeVerticalScrollOffset() - r4.getPadding()) - u99Var.getPaddingTop()) / ((((int) Math.ceil(e / f)) * ((int) (((int) (width / f)) * r4.P))) - (hm.q.y - u99Var.getPaddingTop()));
    }

    @Override // aa9
    public final int b() {
        return e() + 3;
    }

    @Override // aa9
    public final int d(int i) {
        if (i == 0 || i == b() - 1) {
            return 0;
        }
        return i == 1 ? 1 : 2;
    }

    @Override // aa9
    public final int e() {
        cv4 cv4Var = this.c;
        List list = cv4Var.g0;
        int size = list == null ? 0 : list.size();
        return cv4Var.d0 ? size + 1 : cv4Var.e0 ? cv4Var.c0.size() + size : size;
    }

    @Override // aa9
    public final void t(xa9 xa9Var, int i) {
        cv4 cv4Var = this.c;
        ArrayList arrayList = cv4Var.k0;
        ArrayList arrayList2 = cv4Var.c0;
        int i2 = xa9Var.f;
        View view = xa9Var.a;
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
                    yu4Var.e(arrayList2.size(), (zab) arrayList2.get(0));
                    return;
                }
                i3 = i - 3;
            } else if (cv4Var.e0) {
                if (i3 >= 0 && i3 < arrayList2.size()) {
                    yu4Var.f(-1, false, false);
                    yu4Var.e(0, (zab) arrayList2.get(i3));
                    return;
                }
                i3 -= arrayList2.size();
            }
            List list = cv4Var.g0;
            if (list == null || i3 < 0 || i3 >= list.size()) {
                return;
            }
            lq6 lq6Var = (lq6) cv4Var.g0.get(i3);
            yu4Var.f(arrayList.indexOf(lq6Var), !arrayList.isEmpty() || cv4Var.R, yu4Var.T == lq6Var);
            yu4Var.T = lq6Var;
            yu4Var.g((lq6Var == null || !lq6Var.b || lq6Var.d()) ? null : hm.g0(lq6Var.E, false, false));
            yu4Var.G = null;
            if (lq6Var == null) {
                yu4Var.P = null;
            } else if (lq6Var.b) {
                yu4Var.P = nd6.M0(2131753894, null) + ", " + nd6.z(lq6Var.E);
            } else {
                yu4Var.P = nd6.M0(2131753909, null);
            }
            yu4Var.b(lq6Var);
            yu4Var.invalidate();
            if (cv4Var.N) {
                yu4Var.J.setOnClickListener(new c0(this, lq6Var, yu4Var, (byte) 29));
            }
        }
    }

    @Override // aa9
    public final xa9 x(ViewGroup viewGroup, int i) {
        View yu4Var;
        cv4 cv4Var = this.c;
        if (i == 0) {
            yu4Var = new zu4(cv4Var, cv4Var.getContext());
        } else if (i == 1) {
            Context context = cv4Var.getContext();
            boolean z = cv4Var.M;
            b6 b6Var = new b6(context, (byte) 15);
            b6Var.setPadding(hm.L(z ? 14.0f : 16.0f), hm.L(16.0f), hm.L(8.0f), hm.L(10.0f));
            TextView textView = new TextView(context);
            textView.setTextSize(1, 16.0f);
            textView.setTextColor(-1);
            textView.setTypeface(hm.o());
            textView.setText(cv4Var.getTitle());
            b6Var.addView(textView, dve.d(-1, -1.0f, op7.D1, 0.0f, 0.0f, z ? 32.0f : 0.0f, 0.0f));
            cv4Var.l0 = b6Var;
            yu4Var = b6Var;
        } else {
            yu4Var = new yu4(cv4Var.getContext(), cv4Var.b, cv4Var.P, cv4Var.N);
        }
        return new e99(yu4Var);
    }

    @Override // aa9
    public final void y(xa9 xa9Var) {
        cv4 cv4Var = this.c;
        ArrayList arrayList = cv4Var.k0;
        if (xa9Var.f == 2) {
            yu4 yu4Var = (yu4) xa9Var.a;
            Object obj = yu4Var.T;
            if (!(obj instanceof lq6)) {
                yu4Var.f(-1, false, false);
            } else {
                yu4Var.f(arrayList.indexOf((lq6) obj), !arrayList.isEmpty() || cv4Var.R, false);
            }
        }
    }
}
