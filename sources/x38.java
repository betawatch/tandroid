// default package

import android.view.View;
import android.widget.TextView;
import java.util.HashMap;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class x38 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ a48 b;

    public /* synthetic */ x38(a48 a48Var, byte b) {
        this.a = b;
        this.b = a48Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        a48 a48Var = this.b;
        switch (b) {
            case 0:
                TextView textView = a48Var.t1;
                h16 I = h16.I(a48Var.c, a48Var.K0, textView);
                int[] iArr = a48.y1;
                for (int i = 0; i < 6; i++) {
                    int i2 = iArr[i];
                    I.h(new yl7((Object) a48Var, i2, (byte) 7), fj6.G(i2 / 3600, "GiftOfferHours", new Object[0]), i2 == a48Var.w1);
                }
                I.Y(5);
                a48Var.x0(textView, I, true);
                break;
            case 1:
                a48 a48Var2 = this.b;
                w61 w61Var = a48Var2.u1;
                if (w61Var.h0 && !w61Var.U) {
                    if (mk7.w1(a48Var2.a).B2()) {
                        csg.b(a48Var2.a);
                        break;
                    } else {
                        nm.x1(a48Var2.q1);
                        long j = a48Var2.v1;
                        int i3 = a48Var2.w1;
                        w61Var.setLoading(true);
                        int i4 = a48Var2.a;
                        String str = a48Var2.k1.slug;
                        bv7 bv7Var = new bv7(a48Var2, j, i3, (byte) 1);
                        HashMap hashMap = d38.a;
                        oha.B(i4);
                        long D = oha.D();
                        cn7 c0 = cn7.c0(i4);
                        c0.a.b(new ce2(c0, D, str, j, i3, bv7Var));
                        break;
                    }
                }
                break;
            default:
                wrf.Y0(a48Var.a, a48Var.K0, a48Var.getContext());
                break;
        }
    }
}
