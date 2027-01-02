// default package

import j$.time.YearMonth;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class yf implements Runnable {
    public final /* synthetic */ gt7 a;
    public final /* synthetic */ int b;
    public final /* synthetic */ gt7 c;
    public final /* synthetic */ gt7 d;
    public final /* synthetic */ int e;
    public final /* synthetic */ int f;
    public final /* synthetic */ int h;

    public /* synthetic */ yf(gt7 gt7Var, int i, gt7 gt7Var2, gt7 gt7Var3, int i2, int i3, int i4) {
        this.a = gt7Var;
        this.b = i;
        this.c = gt7Var2;
        this.d = gt7Var3;
        this.e = i2;
        this.f = i3;
        this.h = i4;
    }

    @Override // java.lang.Runnable
    public final void run() {
        gt7 gt7Var = this.a;
        int value = gt7Var.getValue();
        int i = this.b;
        gt7 gt7Var2 = this.c;
        gt7 gt7Var3 = this.d;
        if (value == i) {
            gt7Var2.setMinValue(1);
            try {
                gt7Var2.setMaxValue(YearMonth.of(2024, gt7Var3.getValue() + 1).lengthOfMonth());
            } catch (Exception e) {
                xc4.g(e, true);
                gt7Var2.setMaxValue(31);
            }
            gt7Var3.setMinValue(0);
            gt7Var3.setMaxValue(11);
            return;
        }
        if (gt7Var.getValue() != this.e) {
            gt7Var2.setMinValue(1);
            try {
                gt7Var2.setMaxValue(YearMonth.of(gt7Var.getValue(), gt7Var3.getValue() + 1).lengthOfMonth());
            } catch (Exception e2) {
                xc4.g(e2, true);
                gt7Var2.setMaxValue(31);
            }
            gt7Var3.setMinValue(0);
            gt7Var3.setMaxValue(11);
            return;
        }
        gt7Var3.setMinValue(0);
        int i2 = this.f;
        gt7Var3.setMaxValue(i2);
        if (gt7Var3.getValue() == i2) {
            gt7Var2.setMinValue(1);
            gt7Var2.setMaxValue(this.h);
            return;
        }
        gt7Var2.setMinValue(1);
        try {
            gt7Var2.setMaxValue(YearMonth.of(gt7Var.getValue(), gt7Var3.getValue() + 1).lengthOfMonth());
        } catch (Exception e3) {
            xc4.g(e3, true);
            gt7Var2.setMaxValue(31);
        }
    }
}
