// default package

import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class ye1 {
    public final int a;
    public final Drawable b;
    public final p71 c;
    public final go d;
    public final go e;
    public final RectF f;
    public String g;
    public eod h;
    public eod i;
    public float j;
    public boolean k;
    public final /* synthetic */ ze1 l;

    public ye1(ze1 ze1Var, int i) {
        this.l = ze1Var;
        this.c = new p71(ze1Var);
        d93 d93Var = d93.h;
        this.d = new go(ze1Var, 0L, 260L, d93Var);
        this.e = new go(ze1Var, 0L, 260L, d93Var);
        this.f = new RectF();
        this.a = i;
        this.b = ze1Var.getContext().getResources().getDrawable(i < 0 ? R.drawable.caption_arrow_up : R.drawable.caption_arrow_down).mutate();
    }

    public final float a() {
        float M = an.M(30.0f);
        int i = this.a;
        ze1 ze1Var = this.l;
        if (i < 0) {
            float f = M / 2.0f;
            return Math.max(an.M(8.0f) + f, (ze1Var.h - an.M(8.0f)) - f);
        }
        return (M / 2.0f) + ze1Var.n + an.M(8.0f);
    }

    public final void b(String str) {
        eod eodVar;
        if (TextUtils.equals(str, this.g)) {
            return;
        }
        this.g = str;
        ze1 ze1Var = this.l;
        if (str == null) {
            eodVar = null;
        } else {
            eod eodVar2 = new eod(str, 14.0f, an.o());
            eodVar2.p = w50.d(110.0f, ze1Var.getWidth(), an.M(40.0f));
            eodVar = eodVar2;
        }
        this.h = eodVar;
        ze1Var.invalidate();
    }
}
