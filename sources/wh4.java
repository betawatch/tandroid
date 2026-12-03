// default package

import android.content.Context;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class wh4 extends hj5 {
    public final aj r;

    public wh4(Context context, stb stbVar) {
        super(context);
        aj ajVar = new aj(context, true, true, true, (byte) 1);
        this.r = ajVar;
        ajVar.setGravity(qf6.a0 ? 3 : 5);
        uub.U(ajVar, wtb.L6, stbVar);
        ajVar.setTextSize(pl.O(15.0f));
        addView(ajVar, sye.d(-1, 18.0f, (qf6.a0 ? 3 : 5) | 48, 22.0f, 17.0f, 22.0f, 0.0f));
        d5f.b(ajVar, 0.04f, 1.2f);
    }
}
