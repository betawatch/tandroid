// default package

import android.content.Context;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class xn4 extends xr5 {
    public final nk r;

    public xn4(Context context, h8c h8cVar) {
        super(context);
        nk nkVar = new nk(context, true, true, true, (byte) 1);
        this.r = nkVar;
        nkVar.setGravity(xo6.a0 ? 3 : 5);
        n9c.U(nkVar, l8c.F6, h8cVar);
        nkVar.setTextSize(cn.O(15.0f));
        addView(nkVar, mgf.d(-1, 18.0f, (xo6.a0 ? 3 : 5) | 48, 22.0f, 17.0f, 22.0f, 0.0f));
        anf.b(nkVar, 0.04f, 1.2f);
    }
}
