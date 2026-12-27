// default package

import android.content.Context;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class wyb extends or5 {
    public final ip r;

    public wyb(Context context, krd krdVar) {
        super(context, krdVar);
        ip ipVar = new ip(context, true, true, true);
        this.r = ipVar;
        ipVar.b(0.45f, 240L, d93.h);
        ipVar.setGravity(qo6.a0 ? 3 : 5);
        ipVar.setTextSize(an.M(15.0f));
        ipVar.setTypeface(an.o());
        qsd.U(ipVar, ord.F6, krdVar);
        addView(ipVar, tzg.d(-2, 24.0f, (qo6.a0 ? 3 : 5) | 80, 24.0f, 0.0f, 24.0f, 0.0f));
        qsd.h(ord.b5, krdVar, this);
    }
}
