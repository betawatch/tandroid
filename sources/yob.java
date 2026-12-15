// default package

import android.content.Context;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class yob extends wl5 {
    public final jo r;

    public yob(Context context, ayb aybVar) {
        super(context, aybVar);
        jo joVar = new jo(context, true, true, true);
        this.r = joVar;
        joVar.b(0.45f, 240L, f73.h);
        joVar.setGravity(ii6.a0 ? 3 : 5);
        joVar.setTextSize(bm.M(15.0f));
        joVar.setTypeface(bm.o());
        gzb.U(joVar, eyb.F6, aybVar);
        addView(joVar, j3f.d(-2, 24.0f, (ii6.a0 ? 3 : 5) | 80, 24.0f, 0.0f, 24.0f, 0.0f));
        gzb.h(eyb.b5, aybVar, this);
    }
}
