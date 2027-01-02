// default package

import android.content.Context;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class wif extends vhf {
    public final ave f0;
    public mm2 g0;
    public boolean h0;

    public wif(Context context, ave aveVar) {
        super(6, 0, aveVar, context, false, false);
        this.f0 = aveVar;
        this.c.setTextSize(14);
        this.b.setTranslationY(-pm.O(0.33f));
        this.c.setTranslationY(-pm.O(0.67f));
    }

    @Override // vhf
    public final void i(int i) {
        mm2 mm2Var;
        super.i(i);
        if (!this.h0 || (mm2Var = this.g0) == null) {
            return;
        }
        this.a.setImageDrawable(mm2Var);
    }
}
