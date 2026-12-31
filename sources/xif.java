// default package

import android.content.Context;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class xif extends whf {
    public final wue f0;
    public in2 g0;
    public boolean h0;

    public xif(Context context, wue wueVar) {
        super(6, 0, wueVar, context, false, false);
        this.f0 = wueVar;
        this.c.setTextSize(14);
        this.b.setTranslationY(-pm.O(0.33f));
        this.c.setTranslationY(-pm.O(0.67f));
    }

    @Override // whf
    public final void i(int i) {
        in2 in2Var;
        super.i(i);
        if (!this.h0 || (in2Var = this.g0) == null) {
            return;
        }
        this.a.setImageDrawable(in2Var);
    }
}
