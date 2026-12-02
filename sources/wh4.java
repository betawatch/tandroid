// default package

import android.content.Context;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class wh4 extends gj5 {
    public final zi r;

    public wh4(Context context, stb stbVar) {
        super(context);
        zi ziVar = new zi(context, true, true, true, (byte) 1);
        this.r = ziVar;
        ziVar.setGravity(pf6.a0 ? 3 : 5);
        vub.U(ziVar, xtb.L6, stbVar);
        ziVar.setTextSize(ol.O(15.0f));
        addView(ziVar, tye.d(-1, 18.0f, (pf6.a0 ? 3 : 5) | 48, 22.0f, 17.0f, 22.0f, 0.0f));
        e5f.b(ziVar, 0.04f, 1.2f);
    }
}
