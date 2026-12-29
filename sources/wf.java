// default package

import j$.time.YearMonth;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class wf implements Runnable {
    public final /* synthetic */ c08 a;
    public final /* synthetic */ int b;
    public final /* synthetic */ c08 c;
    public final /* synthetic */ c08 d;
    public final /* synthetic */ int e;
    public final /* synthetic */ int f;
    public final /* synthetic */ int h;

    public /* synthetic */ wf(c08 c08Var, int i, c08 c08Var2, c08 c08Var3, int i2, int i3, int i4) {
        this.a = c08Var;
        this.b = i;
        this.c = c08Var2;
        this.d = c08Var3;
        this.e = i2;
        this.f = i3;
        this.h = i4;
    }

    @Override // java.lang.Runnable
    public final void run() {
        c08 c08Var = this.a;
        int value = c08Var.getValue();
        int i = this.b;
        c08 c08Var2 = this.c;
        c08 c08Var3 = this.d;
        if (value == i) {
            c08Var2.setMinValue(1);
            try {
                c08Var2.setMaxValue(YearMonth.of(2024, c08Var3.getValue() + 1).lengthOfMonth());
            } catch (Exception e) {
                ug4.g(e, true);
                c08Var2.setMaxValue(31);
            }
            c08Var3.setMinValue(0);
            c08Var3.setMaxValue(11);
            return;
        }
        if (c08Var.getValue() != this.e) {
            c08Var2.setMinValue(1);
            try {
                c08Var2.setMaxValue(YearMonth.of(c08Var.getValue(), c08Var3.getValue() + 1).lengthOfMonth());
            } catch (Exception e2) {
                ug4.g(e2, true);
                c08Var2.setMaxValue(31);
            }
            c08Var3.setMinValue(0);
            c08Var3.setMaxValue(11);
            return;
        }
        c08Var3.setMinValue(0);
        int i2 = this.f;
        c08Var3.setMaxValue(i2);
        if (c08Var3.getValue() == i2) {
            c08Var2.setMinValue(1);
            c08Var2.setMaxValue(this.h);
            return;
        }
        c08Var2.setMinValue(1);
        try {
            c08Var2.setMaxValue(YearMonth.of(c08Var.getValue(), c08Var3.getValue() + 1).lengthOfMonth());
        } catch (Exception e3) {
            ug4.g(e3, true);
            c08Var2.setMaxValue(31);
        }
    }
}
