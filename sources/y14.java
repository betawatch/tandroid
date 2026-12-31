// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class y14 implements crf {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ w34 b;

    public y14(w34 w34Var, boolean z) {
        this.b = w34Var;
        this.a = z;
    }

    @Override // crf
    public final void a(int i) {
        w34 w34Var = this.b;
        w14 w14Var = w34Var.h;
        boolean z = false;
        if (w14Var != null) {
            int currentItem = w14Var.getCurrentItem();
            int i2 = currentItem == 2 ? 1 : currentItem == 1 ? 2 : 0;
            if (w34Var.E1 != i2) {
                w34Var.E1 = i2;
                gg7.f1().edit().putInt("selected_page", i2).commit();
            }
        }
        w34Var.J(i == 0, true);
        if (i == 2 && (this.a || w34Var.z0)) {
            z = true;
        }
        w34Var.O(z, true);
        if (w34Var.x1.y()) {
            if (i == 0) {
                o14 o14Var = w34Var.c0;
                if (o14Var != null) {
                    o14Var.d.requestFocus();
                    return;
                }
                return;
            }
            if (i == 1) {
                o14 o14Var2 = w34Var.s0;
                if (o14Var2 != null) {
                    o14Var2.d.requestFocus();
                    return;
                }
                return;
            }
            o14 o14Var3 = w34Var.K0;
            if (o14Var3 != null) {
                o14Var3.d.requestFocus();
            }
        }
    }

    @Override // crf
    public final void b(float f, int i, int i2) {
        w34 w34Var = this.b;
        o14 o14Var = w34Var.K0;
        o14 o14Var2 = w34Var.s0;
        o14 o14Var3 = w34Var.c0;
        o2a o2aVar = w34Var.G0;
        q14 q14Var = w34Var.H0;
        j24 j24Var = w34Var.t0;
        q14 q14Var2 = w34Var.l0;
        n24 n24Var = w34Var.T;
        boolean z = true;
        if (w34Var.B0 != null && w34Var.k0 != null) {
            if (i == 0) {
                n24Var.setVisibility(0);
                q14Var2.setVisibility(f == 0.0f ? 8 : 0);
                j24Var.setVisibility(f == 0.0f ? 8 : 0);
                q14Var.setVisibility(8);
                if (o2aVar != null) {
                    o2aVar.setVisibility(8);
                }
            } else if (i == 1) {
                n24Var.setVisibility(8);
                q14Var2.setVisibility(0);
                j24Var.setVisibility(0);
                q14Var.setVisibility(f == 0.0f ? 8 : 0);
                if (o2aVar != null) {
                    o2aVar.setVisibility(f != 0.0f ? 0 : 8);
                }
            } else if (i == 2) {
                n24Var.setVisibility(8);
                q14Var2.setVisibility(8);
                j24Var.setVisibility(8);
                q14Var.setVisibility(0);
                if (o2aVar != null) {
                    o2aVar.setVisibility(0);
                }
            }
        }
        w34Var.getMeasuredWidth();
        w34Var.getPaddingLeft();
        w34Var.getPaddingRight();
        a34 a34Var = w34Var.x1;
        if (a34Var != null) {
            if (i == 1) {
                a34Var.p(i2 == 0 ? 0 : 2);
            } else if (i == 2) {
                a34Var.p(3);
            } else {
                a34Var.p(0);
            }
        }
        w34Var.K(true);
        int currentItem = w34Var.h.getCurrentItem();
        o14 o14Var4 = currentItem == 0 ? o14Var3 : currentItem == 1 ? o14Var2 : o14Var;
        String obj = o14Var4.d.getText().toString();
        int i3 = 0;
        while (i3 < 3) {
            o14 o14Var5 = i3 == 0 ? o14Var3 : i3 == 1 ? o14Var2 : o14Var;
            if (o14Var5 != null) {
                k34 k34Var = o14Var5.d;
                if (o14Var5 != o14Var4 && k34Var != null && !k34Var.getText().toString().equals(obj)) {
                    k34Var.setText(obj);
                    k34Var.setSelection(obj.length());
                }
            }
            i3++;
        }
        if ((i != 0 || f <= 0.0f) && i != 1) {
            z = false;
        }
        w34Var.P(z);
        w34Var.Y();
    }

    @Override // crf
    public final void c(int i) {
    }
}
