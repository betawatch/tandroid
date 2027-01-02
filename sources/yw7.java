// default package

import android.view.View;
import android.widget.TextView;
import java.util.HashMap;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class yw7 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ax7 b;

    public /* synthetic */ yw7(ax7 ax7Var, byte b) {
        this.a = b;
        this.b = ax7Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        ax7 ax7Var = this.b;
        switch (b) {
            case 0:
                TextView textView = ax7Var.t1;
                uv5 I = uv5.I(ax7Var.c, ax7Var.K0, textView);
                int[] iArr = ax7.y1;
                for (int i = 0; i < 6; i++) {
                    int i2 = iArr[i];
                    I.h(new ff7(ax7Var, i2, (byte) 7), md6.G(i2 / 3600, "GiftOfferHours", new Object[0]), i2 == ax7Var.w1);
                }
                I.Y(5);
                ax7Var.x0(textView, I, true);
                break;
            case 1:
                ax7 ax7Var2 = this.b;
                e61 e61Var = ax7Var2.u1;
                if (e61Var.h0 && !e61Var.U) {
                    if (rd7.w1(ax7Var2.a).B2()) {
                        kzg.b(ax7Var2.a);
                        break;
                    } else {
                        pm.x1(ax7Var2.q1);
                        long j = ax7Var2.v1;
                        int i3 = ax7Var2.w1;
                        e61Var.setLoading(true);
                        int i4 = ax7Var2.a;
                        String str = ax7Var2.k1.slug;
                        ho7 ho7Var = new ho7(ax7Var2, j, i3, (byte) 1);
                        HashMap hashMap = ew7.a;
                        u6a.B(i4);
                        long D = u6a.D();
                        hg7 c0 = hg7.c0(i4);
                        c0.a.b(new yb2(c0, D, str, j, i3, ho7Var));
                        break;
                    }
                }
                break;
            default:
                szf.Y0(ax7Var.a, ax7Var.K0, ax7Var.getContext());
                break;
        }
    }
}
