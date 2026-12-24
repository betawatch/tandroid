// default package

import android.content.Context;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public abstract class xm2 extends j5d {
    public wm2 A0;

    public xm2(Context context) {
        super(context);
        b(new vm2((pa9) this, (byte) 0));
    }

    public void setAdapter(wm2 wm2Var) {
        this.A0 = wm2Var;
        super.setAdapter((mb8) wm2Var);
        if (wm2Var != null) {
            x(wm2Var.j(), false);
        }
    }

    @Override // j5d
    @Deprecated
    public void setAdapter(mb8 mb8Var) {
        if (mb8Var instanceof wm2) {
            setAdapter((wm2) mb8Var);
        } else {
            qf8.d();
        }
    }
}
