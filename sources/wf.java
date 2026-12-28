// default package

import j$.time.YearMonth;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wf implements Runnable {
    public final /* synthetic */ wy7 a;
    public final /* synthetic */ int b;
    public final /* synthetic */ wy7 c;
    public final /* synthetic */ wy7 d;
    public final /* synthetic */ int e;
    public final /* synthetic */ int f;
    public final /* synthetic */ int h;

    public /* synthetic */ wf(wy7 wy7Var, int i, wy7 wy7Var2, wy7 wy7Var3, int i2, int i3, int i4) {
        this.a = wy7Var;
        this.b = i;
        this.c = wy7Var2;
        this.d = wy7Var3;
        this.e = i2;
        this.f = i3;
        this.h = i4;
    }

    @Override // java.lang.Runnable
    public final void run() {
        wy7 wy7Var = this.a;
        int value = wy7Var.getValue();
        int i = this.b;
        wy7 wy7Var2 = this.c;
        wy7 wy7Var3 = this.d;
        if (value == i) {
            wy7Var2.setMinValue(1);
            try {
                wy7Var2.setMaxValue(YearMonth.of(2024, wy7Var3.getValue() + 1).lengthOfMonth());
            } catch (Exception e) {
                tg4.g(e, true);
                wy7Var2.setMaxValue(31);
            }
            wy7Var3.setMinValue(0);
            wy7Var3.setMaxValue(11);
            return;
        }
        if (wy7Var.getValue() != this.e) {
            wy7Var2.setMinValue(1);
            try {
                wy7Var2.setMaxValue(YearMonth.of(wy7Var.getValue(), wy7Var3.getValue() + 1).lengthOfMonth());
            } catch (Exception e2) {
                tg4.g(e2, true);
                wy7Var2.setMaxValue(31);
            }
            wy7Var3.setMinValue(0);
            wy7Var3.setMaxValue(11);
            return;
        }
        wy7Var3.setMinValue(0);
        int i2 = this.f;
        wy7Var3.setMaxValue(i2);
        if (wy7Var3.getValue() == i2) {
            wy7Var2.setMinValue(1);
            wy7Var2.setMaxValue(this.h);
            return;
        }
        wy7Var2.setMinValue(1);
        try {
            wy7Var2.setMaxValue(YearMonth.of(wy7Var.getValue(), wy7Var3.getValue() + 1).lengthOfMonth());
        } catch (Exception e3) {
            tg4.g(e3, true);
            wy7Var2.setMaxValue(31);
        }
    }
}
