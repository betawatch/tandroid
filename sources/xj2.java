// default package

import android.content.Context;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public abstract class xj2 extends goc {
    public wj2 x0;

    public xj2(Context context) {
        super(context);
        b(new vj2((py8) this, (byte) 0));
    }

    public void setAdapter(wj2 wj2Var) {
        this.x0 = wj2Var;
        super.setAdapter((tz7) wj2Var);
        if (wj2Var != null) {
            x(wj2Var.j(), false);
        }
    }

    @Override // goc
    @Deprecated
    public void setAdapter(tz7 tz7Var) {
        if (tz7Var instanceof wj2) {
            setAdapter((wj2) tz7Var);
        } else {
            zf8.d();
        }
    }
}
