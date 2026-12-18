// default package

import android.content.Context;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final class vl8 {
    public final Paint a;
    public final Paint b;
    public final Paint c;
    public final Drawable d;
    public final Drawable e;
    public final ColorDrawable f;
    public final fq g = new fq((byte) 1);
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
    public final bi9 t;
    public final bi9 u;

    public vl8(Context context) {
        this.m = context.getDrawable(R.drawable.media_share);
        this.o = context.getDrawable(R.drawable.media_like);
        this.n = context.getDrawable(R.drawable.media_repost);
        Drawable drawable = context.getDrawable(R.drawable.media_like_active);
        this.p = drawable;
        drawable.setColorFilter(new PorterDuffColorFilter(-53704, PorterDuff.Mode.MULTIPLY));
        this.q = context.getDrawable(R.drawable.media_more);
        this.r = context.getDrawable(R.drawable.menu_stream_pip);
        this.s = context.getDrawable(R.drawable.msg_delete);
        this.u = new bi9(R.raw.media_mute_unmute, cm.M(28.0f), cm.M(28.0f), true, null);
        bi9 bi9Var = new bi9(R.raw.media_mute_unmute, cm.M(28.0f), cm.M(28.0f), true, null);
        this.t = bi9Var;
        bi9Var.J(20, false, true);
        bi9Var.stop();
        Paint paint = new Paint(1);
        this.a = paint;
        paint.setColor(1442840575);
        Paint paint2 = new Paint(1);
        this.b = paint2;
        paint2.setColor(-1);
        int o = lq2.o(-16777216, v18.m1);
        this.d = context.getDrawable(R.drawable.shadow_story_top);
        this.e = context.getDrawable(R.drawable.shadow_story_bottom);
        Paint paint3 = new Paint();
        this.c = paint3;
        paint3.setColor(o);
        this.f = new ColorDrawable(lq2.f(0.1f, -16777216, -1));
    }

    public final void a(boolean z, boolean z2) {
        bi9 bi9Var = this.u;
        if (!z2) {
            bi9Var.J(z ? 20 : 0, false, false);
            bi9Var.L(z ? 20 : 0);
            return;
        }
        if (z) {
            if (bi9Var.e0 > 20) {
                bi9Var.J(0, false, false);
            }
            bi9Var.L(20);
            bi9Var.start();
            return;
        }
        int i = bi9Var.e0;
        if (i == 0 || i >= 43) {
            return;
        }
        bi9Var.L(43);
        bi9Var.start();
    }
}
