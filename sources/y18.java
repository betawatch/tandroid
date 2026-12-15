// default package

import android.view.View;
import android.widget.TextView;
import java.util.HashMap;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class y18 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ b28 b;

    public /* synthetic */ y18(b28 b28Var, byte b) {
        this.a = b;
        this.b = b28Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        b28 b28Var = this.b;
        switch (b) {
            case 0:
                TextView textView = b28Var.q1;
                t06 I = t06.I(b28Var.c, b28Var.H0, textView);
                int[] iArr = b28.v1;
                for (int i = 0; i < 6; i++) {
                    int i2 = iArr[i];
                    I.h(new ki7((Object) b28Var, i2, (byte) 8), ii6.G(i2 / 3600, "GiftOfferHours", new Object[0]), i2 == b28Var.t1);
                }
                I.Y(5);
                b28Var.w0(textView, I, true);
                break;
            case 1:
                b28 b28Var2 = this.b;
                o61 o61Var = b28Var2.r1;
                if (o61Var.e0 && !o61Var.R) {
                    if (mj7.s1(b28Var2.a).x2()) {
                        i5.b(b28Var2.a);
                        break;
                    } else {
                        bm.w1(b28Var2.n1);
                        long j = b28Var2.s1;
                        int i3 = b28Var2.t1;
                        o61Var.setLoading(true);
                        int i4 = b28Var2.a;
                        String str = b28Var2.h1.slug;
                        rt7 rt7Var = new rt7(b28Var2, j, i3, (byte) 1);
                        HashMap hashMap = e18.a;
                        rga.B(i4);
                        long D = rga.D();
                        am7 a0 = am7.a0(i4);
                        a0.a.b(new le2(a0, D, str, j, i3, rt7Var));
                        break;
                    }
                }
                break;
            default:
                k1d.P0(b28Var.a, b28Var.H0, b28Var.getContext());
                break;
        }
    }
}
