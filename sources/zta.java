// default package

import android.content.Context;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class zta extends sz0 {
    public bm3 R1;

    public zta(Context context) {
        super(context, (e) null, true, false, (wue) null);
        D();
        this.x1 = true;
        this.w1 = true;
        P0();
        rb9 rb9Var = this.m1;
        int i = this.v0;
        rb9Var.setPadding(i, 0, i, 0);
        this.m1.l(new pma(this, (byte) 2));
        this.m1.setOnItemClickListener(new t39(this, (byte) 12));
    }

    @Override // sz0
    public final qb9 B0(rb9 rb9Var) {
        bm3 bm3Var = new bm3(rb9Var, getContext(), this.a, 0, true, this.K0);
        this.R1 = bm3Var;
        bm3Var.r = false;
        return bm3Var;
    }

    @Override // sz0
    public final CharSequence E0() {
        return rf6.M0(2131745350, null);
    }
}
