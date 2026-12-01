// default package

import android.content.Context;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes3.dex */
public final class wa8 {
    public final Paint a;
    public final Paint b;
    public final Paint c;
    public final Drawable d;
    public final Drawable e;
    public final ColorDrawable f;
    public final dp g = new dp((byte) 1);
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
    public final t69 t;
    public final t69 u;

    public wa8(Context context) {
        this.m = context.getDrawable(R.drawable.media_share);
        this.o = context.getDrawable(R.drawable.media_like);
        this.n = context.getDrawable(R.drawable.media_repost);
        Drawable drawable = context.getDrawable(R.drawable.media_like_active);
        this.p = drawable;
        drawable.setColorFilter(new PorterDuffColorFilter(-53704, PorterDuff.Mode.MULTIPLY));
        this.q = context.getDrawable(R.drawable.media_more);
        this.r = context.getDrawable(R.drawable.menu_stream_pip);
        this.s = context.getDrawable(R.drawable.msg_delete);
        this.u = new t69(R.raw.media_mute_unmute, gl.M(28.0f), gl.M(28.0f), true, null);
        t69 t69Var = new t69(R.raw.media_mute_unmute, gl.M(28.0f), gl.M(28.0f), true, null);
        this.t = t69Var;
        t69Var.I(20, false, true);
        t69Var.stop();
        Paint paint = new Paint(1);
        this.a = paint;
        paint.setColor(1442840575);
        Paint paint2 = new Paint(1);
        this.b = paint2;
        paint2.setColor(-1);
        int o = yn2.o(-16777216, or7.m1);
        this.d = context.getDrawable(R.drawable.shadow_story_top);
        this.e = context.getDrawable(R.drawable.shadow_story_bottom);
        Paint paint3 = new Paint();
        this.c = paint3;
        paint3.setColor(o);
        this.f = new ColorDrawable(yn2.f(0.1f, -16777216, -1));
    }

    public final void a(boolean z, boolean z2) {
        t69 t69Var = this.u;
        if (!z2) {
            t69Var.I(z ? 20 : 0, false, false);
            t69Var.K(z ? 20 : 0);
            return;
        }
        if (z) {
            if (t69Var.b0 > 20) {
                t69Var.I(0, false, false);
            }
            t69Var.K(20);
            t69Var.start();
            return;
        }
        int i = t69Var.b0;
        if (i == 0 || i >= 43) {
            return;
        }
        t69Var.K(43);
        t69Var.start();
    }
}
