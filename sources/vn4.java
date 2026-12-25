// default package

import android.content.Context;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class vn4 extends tr5 {
    public final nk r;

    public vn4(Context context, z6c z6cVar) {
        super(context);
        nk nkVar = new nk(context, true, true, true, (byte) 1);
        this.r = nkVar;
        nkVar.setGravity(uo6.a0 ? 3 : 5);
        f8c.U(nkVar, d7c.F6, z6cVar);
        nkVar.setTextSize(cn.O(15.0f));
        addView(nkVar, eff.d(-1, 18.0f, (uo6.a0 ? 3 : 5) | 48, 22.0f, 17.0f, 22.0f, 0.0f));
        slf.b(nkVar, 0.04f, 1.2f);
    }
}
