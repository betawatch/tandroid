// default package

import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class vc1 {
    public final int a;
    public final Drawable b;
    public final u51 c;
    public final un d;
    public final un e;
    public final RectF f;
    public String g;
    public tre h;
    public tre i;
    public float j;
    public boolean k;
    public final /* synthetic */ wc1 l;

    public vc1(wc1 wc1Var, int i) {
        this.l = wc1Var;
        this.c = new u51(wc1Var);
        q33 q33Var = q33.h;
        this.d = new un(wc1Var, 0L, 260L, q33Var);
        this.e = new un(wc1Var, 0L, 260L, q33Var);
        this.f = new RectF();
        this.a = i;
        this.b = wc1Var.getContext().getResources().getDrawable(i < 0 ? R.drawable.caption_arrow_up : R.drawable.caption_arrow_down).mutate();
    }

    public final float a() {
        float M = pm.M(30.0f);
        int i = this.a;
        wc1 wc1Var = this.l;
        if (i < 0) {
            float f = M / 2.0f;
            return Math.max(pm.M(8.0f) + f, (wc1Var.h - pm.M(8.0f)) - f);
        }
        return (M / 2.0f) + wc1Var.n + pm.M(8.0f);
    }

    public final void b(String str) {
        tre treVar;
        if (TextUtils.equals(str, this.g)) {
            return;
        }
        this.g = str;
        wc1 wc1Var = this.l;
        if (str == null) {
            treVar = null;
        } else {
            tre treVar2 = new tre(str, 14.0f, pm.o());
            treVar2.p = b50.d(110.0f, wc1Var.getWidth(), pm.M(40.0f));
            treVar = treVar2;
        }
        this.h = treVar;
        wc1Var.invalidate();
    }
}
