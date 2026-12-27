// default package

import android.view.View;
import android.widget.TextView;
import java.util.HashMap;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class y88 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ b98 b;

    public /* synthetic */ y88(b98 b98Var, byte b) {
        this.a = b;
        this.b = b98Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        b98 b98Var = this.b;
        switch (b) {
            case 0:
                TextView textView = b98Var.t1;
                w66 I = w66.I(b98Var.c, b98Var.K0, textView);
                int[] iArr = b98.y1;
                for (int i = 0; i < 6; i++) {
                    int i2 = iArr[i];
                    I.h(new jr7((Object) b98Var, i2, (byte) 7), oo6.G(i2 / 3600, "GiftOfferHours", new Object[0]), i2 == b98Var.w1);
                }
                I.Y(5);
                b98Var.x0(textView, I, true);
                break;
            case 1:
                b98 b98Var2 = this.b;
                y71 y71Var = b98Var2.u1;
                if (y71Var.h0 && !y71Var.U) {
                    if (wp7.w1(b98Var2.a).B2()) {
                        i5.b(b98Var2.a);
                        break;
                    } else {
                        an.x1(b98Var2.q1);
                        long j = b98Var2.v1;
                        int i3 = b98Var2.w1;
                        y71Var.setLoading(true);
                        int i4 = b98Var2.a;
                        String str = b98Var2.k1.slug;
                        o08 o08Var = new o08(b98Var2, j, i3, (byte) 1);
                        HashMap hashMap = e88.a;
                        xoa.B(i4);
                        long D = xoa.D();
                        ms7 b0 = ms7.b0(i4);
                        b0.a.b(new ig2(b0, D, str, j, i3, o08Var));
                        break;
                    }
                }
                break;
            default:
                bwe.Y0(b98Var.a, b98Var.K0, b98Var.getContext());
                break;
        }
    }
}
