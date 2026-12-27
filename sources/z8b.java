// default package

import android.content.Context;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class z8b extends e11 {
    public qq3 R1;

    public z8b(Context context) {
        super(context, (e) null, true, false, (bqd) null);
        D();
        this.x1 = true;
        this.w1 = true;
        P0();
        pn9 pn9Var = this.m1;
        int i = this.v0;
        pn9Var.setPadding(i, 0, i, 0);
        this.m1.l(new nj7(this, (byte) 28));
        this.m1.setOnItemClickListener(new if9(this, (byte) 12));
    }

    @Override // e11
    public final on9 C0(pn9 pn9Var) {
        qq3 qq3Var = new qq3(pn9Var, getContext(), this.a, 0, true, this.K0);
        this.R1 = qq3Var;
        qq3Var.r = false;
        return qq3Var;
    }

    @Override // e11
    public final CharSequence F0() {
        return oo6.M0(2131745383, null);
    }
}
