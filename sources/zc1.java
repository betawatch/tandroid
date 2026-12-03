// default package

import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes3.dex */
public final class zc1 {
    public final int a;
    public final Drawable b;
    public final t51 c;
    public final tm d;
    public final tm e;
    public final RectF f;
    public String g;
    public nqb h;
    public nqb i;
    public float j;
    public boolean k;
    public final /* synthetic */ ad1 l;

    public zc1(ad1 ad1Var, int i) {
        this.l = ad1Var;
        this.c = new t51(ad1Var);
        j63 j63Var = j63.h;
        this.d = new tm(ad1Var, 0L, 260L, j63Var);
        this.e = new tm(ad1Var, 0L, 260L, j63Var);
        this.f = new RectF();
        this.a = i;
        this.b = ad1Var.getContext().getResources().getDrawable(i < 0 ? R.drawable.caption_arrow_up : R.drawable.caption_arrow_down).mutate();
    }

    public final float a() {
        float M = ol.M(30.0f);
        int i = this.a;
        ad1 ad1Var = this.l;
        if (i < 0) {
            float f = M / 2.0f;
            return Math.max(ol.M(8.0f) + f, (ad1Var.h - ol.M(8.0f)) - f);
        }
        return (M / 2.0f) + ad1Var.n + ol.M(8.0f);
    }

    public final void b(String str) {
        nqb nqbVar;
        if (TextUtils.equals(str, this.g)) {
            return;
        }
        this.g = str;
        ad1 ad1Var = this.l;
        if (str == null) {
            nqbVar = null;
        } else {
            nqb nqbVar2 = new nqb(str, 14.0f, ol.o());
            nqbVar2.p = z00.d(110.0f, ad1Var.getWidth(), ol.M(40.0f));
            nqbVar = nqbVar2;
        }
        this.h = nqbVar;
        ad1Var.invalidate();
    }
}
