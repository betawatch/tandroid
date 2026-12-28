// default package

import android.content.Context;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class zmb extends zl5 {
    public final vo r;

    public zmb(Context context, wie wieVar) {
        super(context, wieVar);
        vo voVar = new vo(context, true, true, true);
        this.r = voVar;
        voVar.b(0.45f, 240L, h63.h);
        voVar.setGravity(ki6.a0 ? 3 : 5);
        voVar.setTextSize(nm.M(15.0f));
        voVar.setTypeface(nm.o());
        cke.U(voVar, aje.F6, wieVar);
        addView(voVar, nqh.d(-2, 24.0f, (ki6.a0 ? 3 : 5) | 80, 24.0f, 0.0f, 24.0f, 0.0f));
        cke.h(aje.b5, wieVar, this);
    }
}
