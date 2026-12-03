// default package

import android.content.Context;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public abstract class wj2 extends goc {
    public vj2 x0;

    public wj2(Context context) {
        super(context);
        b(new uj2((oy8) this, (byte) 0));
    }

    public void setAdapter(vj2 vj2Var) {
        this.x0 = vj2Var;
        super.setAdapter((tz7) vj2Var);
        if (vj2Var != null) {
            x(vj2Var.j(), false);
        }
    }

    @Override // goc
    @Deprecated
    public void setAdapter(tz7 tz7Var) {
        if (tz7Var instanceof vj2) {
            setAdapter((vj2) tz7Var);
        } else {
            zf8.d();
        }
    }
}
