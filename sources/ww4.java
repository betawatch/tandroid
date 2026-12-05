// default package

import android.content.Context;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class ww4 extends bd9 {
    public final /* synthetic */ cx4 c;

    public ww4(cx4 cx4Var) {
        this.c = cx4Var;
    }

    @Override // sd9
    public final boolean D(ue9 ue9Var) {
        return ue9Var.f == 2;
    }

    @Override // bd9
    public final String F(int i) {
        ws6 ws6Var;
        int i2 = i - 2;
        cx4 cx4Var = this.c;
        ArrayList arrayList = cx4Var.c0;
        if (cx4Var.d0) {
            if (i2 == 0) {
                return null;
            }
            i2 = i - 3;
        } else if (cx4Var.e0) {
            if (i2 >= 0 && i2 < arrayList.size()) {
                return ag6.e0(((lfb) arrayList.get(i2)).d / 1000, true);
            }
            i2 -= arrayList.size();
        }
        List list = cx4Var.g0;
        if (list == null || i2 < 0 || i2 >= list.size() || (ws6Var = (ws6) cx4Var.g0.get(i2)) == null) {
            return null;
        }
        long j = ws6Var.D;
        if (Build.VERSION.SDK_INT <= 28) {
            j /= 1000;
        }
        return ag6.e0(j, true);
    }

    @Override // bd9
    public final void G(td9 td9Var, float f, int[] iArr) {
        int e = e();
        float width = (td9Var.getWidth() - td9Var.getPaddingLeft()) - td9Var.getPaddingRight();
        cx4 cx4Var = this.c;
        yr0 yr0Var = cx4Var.e;
        float f2 = yr0Var.J;
        int i = (int) (((int) (width / f2)) * cx4Var.P);
        int ceil = (int) Math.ceil(e / f2);
        float W1 = (pl.W1(f, 0, Math.max(0, r1 - ((pl.q.y - td9Var.getPaddingTop()) - td9Var.getPaddingBottom()))) / (ceil * i)) * ceil;
        int round = Math.round(W1);
        iArr[0] = Math.max(0, yr0Var.J * round) + 2;
        iArr[1] = td9Var.getPaddingTop() + ((int) ((W1 - round) * i));
    }

    @Override // bd9
    public final float H(td9 td9Var) {
        int e = e();
        float width = (td9Var.getWidth() - td9Var.getPaddingLeft()) - td9Var.getPaddingRight();
        float f = this.c.e.J;
        return (Math.max(0, td9Var.computeVerticalScrollOffset() - r4.getPadding()) - td9Var.getPaddingTop()) / ((((int) Math.ceil(e / f)) * ((int) (((int) (width / f)) * r4.P))) - (pl.q.y - td9Var.getPaddingTop()));
    }

    @Override // yd9
    public final int b() {
        return e() + 3;
    }

    @Override // yd9
    public final int d(int i) {
        if (i == 0 || i == b() - 1) {
            return 0;
        }
        return i == 1 ? 1 : 2;
    }

    @Override // yd9
    public final int e() {
        cx4 cx4Var = this.c;
        List list = cx4Var.g0;
        int size = list == null ? 0 : list.size();
        return cx4Var.d0 ? size + 1 : cx4Var.e0 ? cx4Var.c0.size() + size : size;
    }

    @Override // yd9
    public final void t(ue9 ue9Var, int i) {
        cx4 cx4Var = this.c;
        ArrayList arrayList = cx4Var.k0;
        ArrayList arrayList2 = cx4Var.c0;
        int i2 = ue9Var.f;
        View view = ue9Var.a;
        if (i2 == 0) {
            ((zw4) view).a = i == 0 ? cx4Var.getPadding() : -1;
            return;
        }
        if (i2 == 2) {
            yw4 yw4Var = (yw4) view;
            char c = 1;
            byte b = 0;
            boolean z = i == 2;
            boolean z2 = i == 4;
            yw4Var.V = z;
            yw4Var.W = z2;
            yw4Var.N = new vw4(this, yw4Var, b);
            yw4Var.O = new vw4(this, yw4Var, c == true ? 1 : 0);
            int i3 = i - 2;
            if (cx4Var.d0) {
                if (i3 == 0) {
                    yw4Var.f(-1, false, false);
                    yw4Var.e(arrayList2.size(), (lfb) arrayList2.get(0));
                    return;
                }
                i3 = i - 3;
            } else if (cx4Var.e0) {
                if (i3 >= 0 && i3 < arrayList2.size()) {
                    yw4Var.f(-1, false, false);
                    yw4Var.e(0, (lfb) arrayList2.get(i3));
                    return;
                }
                i3 -= arrayList2.size();
            }
            List list = cx4Var.g0;
            if (list == null || i3 < 0 || i3 >= list.size()) {
                return;
            }
            ws6 ws6Var = (ws6) cx4Var.g0.get(i3);
            yw4Var.f(arrayList.indexOf(ws6Var), !arrayList.isEmpty() || cx4Var.R, yw4Var.T == ws6Var);
            yw4Var.T = ws6Var;
            yw4Var.g((ws6Var == null || !ws6Var.b || ws6Var.d()) ? null : pl.h0(ws6Var.E, false, false));
            yw4Var.G = null;
            if (ws6Var == null) {
                yw4Var.P = null;
            } else if (ws6Var.b) {
                yw4Var.P = ag6.M0(2131753918, null) + ", " + ag6.z(ws6Var.E);
            } else {
                yw4Var.P = ag6.M0(2131753933, null);
            }
            yw4Var.b(ws6Var);
            yw4Var.invalidate();
            if (cx4Var.N) {
                yw4Var.J.setOnClickListener(new c0(this, ws6Var, yw4Var, (byte) 29));
            }
        }
    }

    @Override // yd9
    public final ue9 x(ViewGroup viewGroup, int i) {
        View yw4Var;
        cx4 cx4Var = this.c;
        if (i == 0) {
            yw4Var = new zw4(cx4Var, cx4Var.getContext());
        } else if (i == 1) {
            Context context = cx4Var.getContext();
            boolean z = cx4Var.M;
            b6 b6Var = new b6(context, (byte) 15);
            b6Var.setPadding(pl.M(z ? 14.0f : 16.0f), pl.M(16.0f), pl.M(8.0f), pl.M(10.0f));
            TextView textView = new TextView(context);
            textView.setTextSize(1, 16.0f);
            textView.setTextColor(-1);
            textView.setTypeface(pl.o());
            textView.setText(cx4Var.getTitle());
            b6Var.addView(textView, j0f.d(-1, -1.0f, rt7.D1, 0.0f, 0.0f, z ? 32.0f : 0.0f, 0.0f));
            cx4Var.l0 = b6Var;
            yw4Var = b6Var;
        } else {
            yw4Var = new yw4(cx4Var.getContext(), cx4Var.b, cx4Var.P, cx4Var.N);
        }
        return new dd9(yw4Var);
    }

    @Override // yd9
    public final void y(ue9 ue9Var) {
        cx4 cx4Var = this.c;
        ArrayList arrayList = cx4Var.k0;
        if (ue9Var.f == 2) {
            yw4 yw4Var = (yw4) ue9Var.a;
            Object obj = yw4Var.T;
            if (!(obj instanceof ws6)) {
                yw4Var.f(-1, false, false);
            } else {
                yw4Var.f(arrayList.indexOf((ws6) obj), !arrayList.isEmpty() || cx4Var.R, false);
            }
        }
    }
}
