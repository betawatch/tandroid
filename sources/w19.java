// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class w19 extends j19 {
    public static w19 M2;
    public final p8 K2;
    public final String L2;

    public w19(e eVar, int i, TLRPC.User user, o75 o75Var, String str, boolean z, bqd bqdVar) {
        super(eVar, i, user, o75Var, null, bqdVar);
        this.L2 = str;
        p51.a((FrameLayout) this.b, new d10((byte) 11));
        if (!z) {
            pn9 pn9Var = this.m1;
            int i2 = this.v0;
            pn9Var.setPadding(i2, 0, i2, an.M(68.0f));
            p8 p8Var = new p8(getContext(), this.K0);
            this.K2 = p8Var;
            p8Var.setOnClickListener(new py8(this, (byte) 3));
            p8 p8Var2 = this.K2;
            p8Var2.e = true;
            y71 y71Var = p8Var2.a;
            y71Var.setEnabled(true);
            y71Var.i(oo6.M0(2131749364, null), false, true);
            hrd.h(fqd.b5, p8Var2.c, p8Var2.b);
            this.b.addView(this.K2, hyg.d(-1, 68.0f, 80, 0.0f, 0.0f, 0.0f, 0.0f));
        }
        D();
    }

    @Override // d01
    public final void C() {
        super.C();
        M2 = null;
    }

    @Override // j19
    public final int W0() {
        return 6;
    }

    @Override // j19
    public final void X0(View view) {
        ((ji6) view).setSlug(this.L2);
    }

    @Override // j19
    public final View Y0(Context context, int i) {
        if (i != 6) {
            return null;
        }
        ji6 ji6Var = new ji6(context, this.K0);
        ji6Var.setPadding(0, 0, 0, an.M(8.0f));
        return ji6Var;
    }

    @Override // j19
    public final void a1(boolean z) {
        super.a1(z);
        this.J2.setLineSpacing(an.M(2.0f), 1.0f);
        ((ViewGroup.MarginLayoutParams) this.J2.getLayoutParams()).bottomMargin = an.M(14.0f);
        ((ViewGroup.MarginLayoutParams) this.J2.getLayoutParams()).topMargin = an.M(12.0f);
        this.J2.setText(an.L2(an.S2(oo6.M0(2131749368, "GiftPremiumAboutThisLink"), fqd.Rc, 0, new u19(this, (byte) 0), null), an.X2(oo6.M0(2131749367, "GiftPremiumAboutThisLinkEnd")), "%1$s"));
    }

    @Override // j19
    public final void b1() {
        int i = this.Z1;
        this.a2 = i;
        this.b2 = i + 1;
        int i2 = i + 2;
        this.Z1 = i2;
        this.c2 = i2;
        this.d2 = i2;
        int size = this.R1.size() + i2;
        this.e2 = size;
        this.Z1 = size + 1;
        this.f2 = size;
    }
}
