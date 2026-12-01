// default package

import android.content.Context;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class wjb extends mi5 {
    public final hn r;

    public wjb(Context context, ysb ysbVar) {
        super(context, ysbVar);
        hn hnVar = new hn(context, true, true, true);
        this.r = hnVar;
        hnVar.b(0.45f, 240L, q53.h);
        hnVar.setGravity(ve6.a0 ? 3 : 5);
        hnVar.setTextSize(gl.M(15.0f));
        hnVar.setTypeface(gl.o());
        aub.U(hnVar, ctb.L6, ysbVar);
        addView(hnVar, uxe.d(-2, 24.0f, (ve6.a0 ? 3 : 5) | 80, 24.0f, 0.0f, 24.0f, 0.0f));
        aub.h(ctb.h5, ysbVar, this);
    }
}
