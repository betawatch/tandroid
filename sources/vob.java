// default package

import android.content.Context;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class vob extends vl5 {
    public final jo r;

    public vob(Context context, yxb yxbVar) {
        super(context, yxbVar);
        jo joVar = new jo(context, true, true, true);
        this.r = joVar;
        joVar.b(0.45f, 240L, f73.h);
        joVar.setGravity(hi6.a0 ? 3 : 5);
        joVar.setTextSize(bm.M(15.0f));
        joVar.setTypeface(bm.o());
        ezb.U(joVar, cyb.F6, yxbVar);
        addView(joVar, h3f.d(-2, 24.0f, (hi6.a0 ? 3 : 5) | 80, 24.0f, 0.0f, 24.0f, 0.0f));
        ezb.h(cyb.b5, yxbVar, this);
    }
}
