// default package

import j$.time.YearMonth;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xd implements Runnable {
    public final /* synthetic */ kt7 a;
    public final /* synthetic */ int b;
    public final /* synthetic */ kt7 c;
    public final /* synthetic */ kt7 d;
    public final /* synthetic */ int e;
    public final /* synthetic */ int f;
    public final /* synthetic */ int h;

    public /* synthetic */ xd(kt7 kt7Var, int i, kt7 kt7Var2, kt7 kt7Var3, int i2, int i3, int i4) {
        this.a = kt7Var;
        this.b = i;
        this.c = kt7Var2;
        this.d = kt7Var3;
        this.e = i2;
        this.f = i3;
        this.h = i4;
    }

    @Override // java.lang.Runnable
    public final void run() {
        kt7 kt7Var = this.a;
        int value = kt7Var.getValue();
        int i = this.b;
        kt7 kt7Var2 = this.c;
        kt7 kt7Var3 = this.d;
        if (value == i) {
            kt7Var2.setMinValue(1);
            try {
                kt7Var2.setMaxValue(YearMonth.of(2024, kt7Var3.getValue() + 1).lengthOfMonth());
            } catch (Exception e) {
                ed4.g(e, true);
                kt7Var2.setMaxValue(31);
            }
            kt7Var3.setMinValue(0);
            kt7Var3.setMaxValue(11);
            return;
        }
        if (kt7Var.getValue() != this.e) {
            kt7Var2.setMinValue(1);
            try {
                kt7Var2.setMaxValue(YearMonth.of(kt7Var.getValue(), kt7Var3.getValue() + 1).lengthOfMonth());
            } catch (Exception e2) {
                ed4.g(e2, true);
                kt7Var2.setMaxValue(31);
            }
            kt7Var3.setMinValue(0);
            kt7Var3.setMaxValue(11);
            return;
        }
        kt7Var3.setMinValue(0);
        int i2 = this.f;
        kt7Var3.setMaxValue(i2);
        if (kt7Var3.getValue() == i2) {
            kt7Var2.setMinValue(1);
            kt7Var2.setMaxValue(this.h);
            return;
        }
        kt7Var2.setMinValue(1);
        try {
            kt7Var2.setMaxValue(YearMonth.of(kt7Var.getValue(), kt7Var3.getValue() + 1).lengthOfMonth());
        } catch (Exception e3) {
            ed4.g(e3, true);
            kt7Var2.setMaxValue(31);
        }
    }
}
