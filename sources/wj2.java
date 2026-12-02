// default package

import android.content.Context;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
