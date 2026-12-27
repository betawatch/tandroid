// default package

import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class xe1 {
    public final int a;
    public final Drawable b;
    public final o71 c;
    public final go d;
    public final go e;
    public final RectF f;
    public String g;
    public vmd h;
    public vmd i;
    public float j;
    public boolean k;
    public final /* synthetic */ ye1 l;

    public xe1(ye1 ye1Var, int i) {
        this.l = ye1Var;
        this.c = new o71(ye1Var);
        c93 c93Var = c93.h;
        this.d = new go(ye1Var, 0L, 260L, c93Var);
        this.e = new go(ye1Var, 0L, 260L, c93Var);
        this.f = new RectF();
        this.a = i;
        this.b = ye1Var.getContext().getResources().getDrawable(i < 0 ? R.drawable.caption_arrow_up : R.drawable.caption_arrow_down).mutate();
    }

    public final float a() {
        float M = an.M(30.0f);
        int i = this.a;
        ye1 ye1Var = this.l;
        if (i < 0) {
            float f = M / 2.0f;
            return Math.max(an.M(8.0f) + f, (ye1Var.h - an.M(8.0f)) - f);
        }
        return (M / 2.0f) + ye1Var.n + an.M(8.0f);
    }

    public final void b(String str) {
        vmd vmdVar;
        if (TextUtils.equals(str, this.g)) {
            return;
        }
        this.g = str;
        ye1 ye1Var = this.l;
        if (str == null) {
            vmdVar = null;
        } else {
            vmd vmdVar2 = new vmd(str, 14.0f, an.o());
            vmdVar2.p = w50.d(110.0f, ye1Var.getWidth(), an.M(40.0f));
            vmdVar = vmdVar2;
        }
        this.h = vmdVar;
        ye1Var.invalidate();
    }
}
