// default package

import android.content.Context;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final class vb8 {
    public final Paint a;
    public final Paint b;
    public final Paint c;
    public final Drawable d;
    public final Drawable e;
    public final ColorDrawable f;
    public final sq g = new sq((byte) 1);
    public final RectF h = new RectF();
    public final RectF i = new RectF();
    public final RectF j = new RectF();
    public final RectF k = new RectF();
    public final Paint l = new Paint();
    public final Drawable m;
    public final Drawable n;
    public final Drawable o;
    public final Drawable p;
    public final Drawable q;
    public final Drawable r;
    public final Drawable s;
    public final a79 t;
    public final a79 u;

    public vb8(Context context) {
        this.m = context.getDrawable(R.drawable.media_share);
        this.o = context.getDrawable(R.drawable.media_like);
        this.n = context.getDrawable(R.drawable.media_repost);
        Drawable drawable = context.getDrawable(R.drawable.media_like_active);
        this.p = drawable;
        drawable.setColorFilter(new PorterDuffColorFilter(-53704, PorterDuff.Mode.MULTIPLY));
        this.q = context.getDrawable(R.drawable.media_more);
        this.r = context.getDrawable(R.drawable.menu_stream_pip);
        this.s = context.getDrawable(R.drawable.msg_delete);
        this.u = new a79(R.raw.media_mute_unmute, pm.M(28.0f), pm.M(28.0f), true, null);
        a79 a79Var = new a79(R.raw.media_mute_unmute, pm.M(28.0f), pm.M(28.0f), true, null);
        this.t = a79Var;
        a79Var.J(20, false, true);
        a79Var.stop();
        Paint paint = new Paint(1);
        this.a = paint;
        paint.setColor(1442840575);
        Paint paint2 = new Paint(1);
        this.b = paint2;
        paint2.setColor(-1);
        int p = en2.p(-16777216, ws7.m1);
        this.d = context.getDrawable(R.drawable.shadow_story_top);
        this.e = context.getDrawable(R.drawable.shadow_story_bottom);
        Paint paint3 = new Paint();
        this.c = paint3;
        paint3.setColor(p);
        this.f = new ColorDrawable(en2.f(0.1f, -16777216, -1));
    }

    public final void a(boolean z, boolean z2) {
        a79 a79Var = this.u;
        if (!z2) {
            a79Var.J(z ? 20 : 0, false, false);
            a79Var.L(z ? 20 : 0);
            return;
        }
        if (z) {
            if (a79Var.e0 > 20) {
                a79Var.J(0, false, false);
            }
            a79Var.L(20);
            a79Var.start();
            return;
        }
        int i = a79Var.e0;
        if (i == 0 || i >= 43) {
            return;
        }
        a79Var.L(43);
        a79Var.start();
    }
}
