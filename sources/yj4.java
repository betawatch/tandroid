// default package

import android.content.Context;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class yj4 extends zl5 {
    public final ck r;

    public yj4(Context context, wie wieVar) {
        super(context);
        ck ckVar = new ck(context, true, true, true, (byte) 1);
        this.r = ckVar;
        ckVar.setGravity(ki6.a0 ? 3 : 5);
        cke.U(ckVar, aje.F6, wieVar);
        ckVar.setTextSize(nm.O(15.0f));
        addView(ckVar, nqh.d(-1, 18.0f, (ki6.a0 ? 3 : 5) | 48, 22.0f, 17.0f, 22.0f, 0.0f));
        cxh.b(ckVar, 0.04f, 1.2f);
    }
}
