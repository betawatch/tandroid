// default package

import j$.time.YearMonth;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wd implements Runnable {
    public final /* synthetic */ cs7 a;
    public final /* synthetic */ int b;
    public final /* synthetic */ cs7 c;
    public final /* synthetic */ cs7 d;
    public final /* synthetic */ int e;
    public final /* synthetic */ int f;
    public final /* synthetic */ int h;

    public /* synthetic */ wd(cs7 cs7Var, int i, cs7 cs7Var2, cs7 cs7Var3, int i2, int i3, int i4) {
        this.a = cs7Var;
        this.b = i;
        this.c = cs7Var2;
        this.d = cs7Var3;
        this.e = i2;
        this.f = i3;
        this.h = i4;
    }

    @Override // java.lang.Runnable
    public final void run() {
        cs7 cs7Var = this.a;
        int value = cs7Var.getValue();
        int i = this.b;
        cs7 cs7Var2 = this.c;
        cs7 cs7Var3 = this.d;
        if (value == i) {
            cs7Var2.setMinValue(1);
            try {
                cs7Var2.setMaxValue(YearMonth.of(2024, cs7Var3.getValue() + 1).lengthOfMonth());
            } catch (Exception e) {
                yc4.g(e, true);
                cs7Var2.setMaxValue(31);
            }
            cs7Var3.setMinValue(0);
            cs7Var3.setMaxValue(11);
            return;
        }
        if (cs7Var.getValue() != this.e) {
            cs7Var2.setMinValue(1);
            try {
                cs7Var2.setMaxValue(YearMonth.of(cs7Var.getValue(), cs7Var3.getValue() + 1).lengthOfMonth());
            } catch (Exception e2) {
                yc4.g(e2, true);
                cs7Var2.setMaxValue(31);
            }
            cs7Var3.setMinValue(0);
            cs7Var3.setMaxValue(11);
            return;
        }
        cs7Var3.setMinValue(0);
        int i2 = this.f;
        cs7Var3.setMaxValue(i2);
        if (cs7Var3.getValue() == i2) {
            cs7Var2.setMinValue(1);
            cs7Var2.setMaxValue(this.h);
            return;
        }
        cs7Var2.setMinValue(1);
        try {
            cs7Var2.setMaxValue(YearMonth.of(cs7Var.getValue(), cs7Var3.getValue() + 1).lengthOfMonth());
        } catch (Exception e3) {
            yc4.g(e3, true);
            cs7Var2.setMaxValue(31);
        }
    }
}
