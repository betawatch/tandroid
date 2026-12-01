// default package

import android.content.Context;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class vva extends zy0 {
    public ql3 O1;

    public vva(Context context) {
        super(context, null, true, false, null);
        G();
        this.u1 = true;
        this.t1 = true;
        O0();
        ub9 ub9Var = this.j1;
        int i = this.s0;
        ub9Var.setPadding(i, 0, i, 0);
        this.j1.j(new wt7(this, (byte) 25));
        this.j1.setOnItemClickListener(new l89(this, (byte) 10));
    }

    @Override // zy0
    public final tb9 B0(ub9 ub9Var) {
        ql3 ql3Var = new ql3(ub9Var, getContext(), this.a, 0, true, this.H0);
        this.O1 = ql3Var;
        ql3Var.r = false;
        return ql3Var;
    }

    @Override // zy0
    public final CharSequence E0() {
        return ue6.M0(2131745539, null);
    }
}
