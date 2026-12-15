// default package

import android.view.View;
import android.widget.TextView;
import java.util.HashMap;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class x18 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ a28 b;

    public /* synthetic */ x18(a28 a28Var, byte b) {
        this.a = b;
        this.b = a28Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        a28 a28Var = this.b;
        switch (b) {
            case 0:
                TextView textView = a28Var.q1;
                s06 I = s06.I(a28Var.c, a28Var.H0, textView);
                int[] iArr = a28.v1;
                for (int i = 0; i < 6; i++) {
                    int i2 = iArr[i];
                    I.h(new ji7((Object) a28Var, i2, (byte) 8), hi6.G(i2 / 3600, "GiftOfferHours", new Object[0]), i2 == a28Var.t1);
                }
                I.Y(5);
                a28Var.w0(textView, I, true);
                break;
            case 1:
                a28 a28Var2 = this.b;
                o61 o61Var = a28Var2.r1;
                if (o61Var.e0 && !o61Var.R) {
                    if (lj7.s1(a28Var2.a).x2()) {
                        i5.b(a28Var2.a);
                        break;
                    } else {
                        bm.w1(a28Var2.n1);
                        long j = a28Var2.s1;
                        int i3 = a28Var2.t1;
                        o61Var.setLoading(true);
                        int i4 = a28Var2.a;
                        String str = a28Var2.h1.slug;
                        qt7 qt7Var = new qt7(a28Var2, j, i3, (byte) 1);
                        HashMap hashMap = d18.a;
                        qga.B(i4);
                        long D = qga.D();
                        zl7 a0 = zl7.a0(i4);
                        a0.a.b(new le2(a0, D, str, j, i3, qt7Var));
                        break;
                    }
                }
                break;
            default:
                i1d.P0(a28Var.a, a28Var.H0, a28Var.getContext());
                break;
        }
    }
}
