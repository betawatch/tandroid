// default package

import android.content.Context;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class xjb extends li5 {
    public final hn r;

    public xjb(Context context, atb atbVar) {
        super(context, atbVar);
        hn hnVar = new hn(context, true, true, true);
        this.r = hnVar;
        hnVar.b(0.45f, 240L, q53.h);
        hnVar.setGravity(ue6.a0 ? 3 : 5);
        hnVar.setTextSize(gl.M(15.0f));
        hnVar.setTypeface(gl.o());
        cub.U(hnVar, etb.L6, atbVar);
        addView(hnVar, vxe.d(-2, 24.0f, (ue6.a0 ? 3 : 5) | 80, 24.0f, 0.0f, 24.0f, 0.0f));
        cub.h(etb.h5, atbVar, this);
    }
}
