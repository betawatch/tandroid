// default package

import j$.time.YearMonth;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wd implements Runnable {
    public final /* synthetic */ ou7 a;
    public final /* synthetic */ int b;
    public final /* synthetic */ ou7 c;
    public final /* synthetic */ ou7 d;
    public final /* synthetic */ int e;
    public final /* synthetic */ int f;
    public final /* synthetic */ int h;

    public /* synthetic */ wd(ou7 ou7Var, int i, ou7 ou7Var2, ou7 ou7Var3, int i2, int i3, int i4) {
        this.a = ou7Var;
        this.b = i;
        this.c = ou7Var2;
        this.d = ou7Var3;
        this.e = i2;
        this.f = i3;
        this.h = i4;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ou7 ou7Var = this.a;
        int value = ou7Var.getValue();
        int i = this.b;
        ou7 ou7Var2 = this.c;
        ou7 ou7Var3 = this.d;
        if (value == i) {
            ou7Var2.setMinValue(1);
            try {
                ou7Var2.setMaxValue(YearMonth.of(2024, ou7Var3.getValue() + 1).lengthOfMonth());
            } catch (Exception e) {
                ae4.g(e, true);
                ou7Var2.setMaxValue(31);
            }
            ou7Var3.setMinValue(0);
            ou7Var3.setMaxValue(11);
            return;
        }
        if (ou7Var.getValue() != this.e) {
            ou7Var2.setMinValue(1);
            try {
                ou7Var2.setMaxValue(YearMonth.of(ou7Var.getValue(), ou7Var3.getValue() + 1).lengthOfMonth());
            } catch (Exception e2) {
                ae4.g(e2, true);
                ou7Var2.setMaxValue(31);
            }
            ou7Var3.setMinValue(0);
            ou7Var3.setMaxValue(11);
            return;
        }
        ou7Var3.setMinValue(0);
        int i2 = this.f;
        ou7Var3.setMaxValue(i2);
        if (ou7Var3.getValue() == i2) {
            ou7Var2.setMinValue(1);
            ou7Var2.setMaxValue(this.h);
            return;
        }
        ou7Var2.setMinValue(1);
        try {
            ou7Var2.setMaxValue(YearMonth.of(ou7Var.getValue(), ou7Var3.getValue() + 1).lengthOfMonth());
        } catch (Exception e3) {
            ae4.g(e3, true);
            ou7Var2.setMaxValue(31);
        }
    }
}
