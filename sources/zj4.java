// default package

import android.content.Context;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class zj4 extends bm5 {
    public final ck r;

    public zj4(Context context, ule uleVar) {
        super(context);
        ck ckVar = new ck(context, true, true, true, (byte) 1);
        this.r = ckVar;
        ckVar.setGravity(fj6.a0 ? 3 : 5);
        ane.U(ckVar, yle.F6, uleVar);
        ckVar.setTextSize(nm.O(15.0f));
        addView(ckVar, euh.d(-1, 18.0f, (fj6.a0 ? 3 : 5) | 48, 22.0f, 17.0f, 22.0f, 0.0f));
        u0i.b(ckVar, 0.04f, 1.2f);
    }
}
