// default package

import android.content.Context;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class whb extends xi5 {
    public final xo r;

    public whb(Context context, wue wueVar) {
        super(context, wueVar);
        xo xoVar = new xo(context, true, true, true);
        this.r = xoVar;
        xoVar.b(0.45f, 240L, t43.h);
        xoVar.setGravity(rf6.a0 ? 3 : 5);
        xoVar.setTextSize(pm.M(15.0f));
        xoVar.setTypeface(pm.o());
        bwe.U(xoVar, ave.F6, wueVar);
        addView(xoVar, g2i.d(-2, 24.0f, (rf6.a0 ? 3 : 5) | 80, 24.0f, 0.0f, 24.0f, 0.0f));
        bwe.h(ave.b5, wueVar, this);
    }
}
