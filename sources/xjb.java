// default package

import android.content.Context;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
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
