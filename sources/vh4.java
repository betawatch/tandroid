// default package

import android.content.Context;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class vh4 extends fj5 {
    public final zi r;

    public vh4(Context context, rtb rtbVar) {
        super(context);
        zi ziVar = new zi(context, true, true, true, (byte) 1);
        this.r = ziVar;
        ziVar.setGravity(of6.a0 ? 3 : 5);
        uub.U(ziVar, wtb.L6, rtbVar);
        ziVar.setTextSize(ol.O(15.0f));
        addView(ziVar, sye.d(-1, 18.0f, (of6.a0 ? 3 : 5) | 48, 22.0f, 17.0f, 22.0f, 0.0f));
        d5f.b(ziVar, 0.04f, 1.2f);
    }
}
