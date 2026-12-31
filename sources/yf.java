// default package

import j$.time.YearMonth;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class yf implements Runnable {
    public final /* synthetic */ vv7 a;
    public final /* synthetic */ int b;
    public final /* synthetic */ vv7 c;
    public final /* synthetic */ vv7 d;
    public final /* synthetic */ int e;
    public final /* synthetic */ int f;
    public final /* synthetic */ int h;

    public /* synthetic */ yf(vv7 vv7Var, int i, vv7 vv7Var2, vv7 vv7Var3, int i2, int i3, int i4) {
        this.a = vv7Var;
        this.b = i;
        this.c = vv7Var2;
        this.d = vv7Var3;
        this.e = i2;
        this.f = i3;
        this.h = i4;
    }

    @Override // java.lang.Runnable
    public final void run() {
        vv7 vv7Var = this.a;
        int value = vv7Var.getValue();
        int i = this.b;
        vv7 vv7Var2 = this.c;
        vv7 vv7Var3 = this.d;
        if (value == i) {
            vv7Var2.setMinValue(1);
            try {
                vv7Var2.setMaxValue(YearMonth.of(2024, vv7Var3.getValue() + 1).lengthOfMonth());
            } catch (Exception e) {
                qe4.g(e, true);
                vv7Var2.setMaxValue(31);
            }
            vv7Var3.setMinValue(0);
            vv7Var3.setMaxValue(11);
            return;
        }
        if (vv7Var.getValue() != this.e) {
            vv7Var2.setMinValue(1);
            try {
                vv7Var2.setMaxValue(YearMonth.of(vv7Var.getValue(), vv7Var3.getValue() + 1).lengthOfMonth());
            } catch (Exception e2) {
                qe4.g(e2, true);
                vv7Var2.setMaxValue(31);
            }
            vv7Var3.setMinValue(0);
            vv7Var3.setMaxValue(11);
            return;
        }
        vv7Var3.setMinValue(0);
        int i2 = this.f;
        vv7Var3.setMaxValue(i2);
        if (vv7Var3.getValue() == i2) {
            vv7Var2.setMinValue(1);
            vv7Var2.setMaxValue(this.h);
            return;
        }
        vv7Var2.setMinValue(1);
        try {
            vv7Var2.setMaxValue(YearMonth.of(vv7Var.getValue(), vv7Var3.getValue() + 1).lengthOfMonth());
        } catch (Exception e3) {
            qe4.g(e3, true);
            vv7Var2.setMaxValue(31);
        }
    }
}
