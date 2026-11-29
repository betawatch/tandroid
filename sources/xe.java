// default package

import j$.time.YearMonth;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xe implements Runnable {
    public final /* synthetic */ ns7 a;
    public final /* synthetic */ int b;
    public final /* synthetic */ ns7 c;
    public final /* synthetic */ ns7 d;
    public final /* synthetic */ int e;
    public final /* synthetic */ int f;
    public final /* synthetic */ int h;

    public /* synthetic */ xe(ns7 ns7Var, int i, ns7 ns7Var2, ns7 ns7Var3, int i2, int i3, int i4) {
        this.a = ns7Var;
        this.b = i;
        this.c = ns7Var2;
        this.d = ns7Var3;
        this.e = i2;
        this.f = i3;
        this.h = i4;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ns7 ns7Var = this.a;
        int value = ns7Var.getValue();
        int i = this.b;
        ns7 ns7Var2 = this.c;
        ns7 ns7Var3 = this.d;
        if (value == i) {
            ns7Var2.setMinValue(1);
            try {
                ns7Var2.setMaxValue(YearMonth.of(2024, ns7Var3.getValue() + 1).lengthOfMonth());
            } catch (Exception e) {
                fd4.g(e, true);
                ns7Var2.setMaxValue(31);
            }
            ns7Var3.setMinValue(0);
            ns7Var3.setMaxValue(11);
            return;
        }
        if (ns7Var.getValue() != this.e) {
            ns7Var2.setMinValue(1);
            try {
                ns7Var2.setMaxValue(YearMonth.of(ns7Var.getValue(), ns7Var3.getValue() + 1).lengthOfMonth());
            } catch (Exception e2) {
                fd4.g(e2, true);
                ns7Var2.setMaxValue(31);
            }
            ns7Var3.setMinValue(0);
            ns7Var3.setMaxValue(11);
            return;
        }
        ns7Var3.setMinValue(0);
        int i2 = this.f;
        ns7Var3.setMaxValue(i2);
        if (ns7Var3.getValue() == i2) {
            ns7Var2.setMinValue(1);
            ns7Var2.setMaxValue(this.h);
            return;
        }
        ns7Var2.setMinValue(1);
        try {
            ns7Var2.setMaxValue(YearMonth.of(ns7Var.getValue(), ns7Var3.getValue() + 1).lengthOfMonth());
        } catch (Exception e3) {
            fd4.g(e3, true);
            ns7Var2.setMaxValue(31);
        }
    }
}
