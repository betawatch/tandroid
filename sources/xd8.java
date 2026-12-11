// default package

import android.content.Context;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final class xd8 {
    public final Paint a;
    public final Paint b;
    public final Paint c;
    public final Drawable d;
    public final Drawable e;
    public final ColorDrawable f;
    public final dq g = new dq((byte) 1);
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
    public final z99 t;
    public final z99 u;

    public xd8(Context context) {
        this.m = context.getDrawable(R.drawable.media_share);
        this.o = context.getDrawable(R.drawable.media_like);
        this.n = context.getDrawable(R.drawable.media_repost);
        Drawable drawable = context.getDrawable(R.drawable.media_like_active);
        this.p = drawable;
        drawable.setColorFilter(new PorterDuffColorFilter(-53704, PorterDuff.Mode.MULTIPLY));
        this.q = context.getDrawable(R.drawable.media_more);
        this.r = context.getDrawable(R.drawable.menu_stream_pip);
        this.s = context.getDrawable(R.drawable.msg_delete);
        this.u = new z99(R.raw.media_mute_unmute, am.M(28.0f), am.M(28.0f), true, null);
        z99 z99Var = new z99(R.raw.media_mute_unmute, am.M(28.0f), am.M(28.0f), true, null);
        this.t = z99Var;
        z99Var.J(20, false, true);
        z99Var.stop();
        Paint paint = new Paint(1);
        this.a = paint;
        paint.setColor(1442840575);
        Paint paint2 = new Paint(1);
        this.b = paint2;
        paint2.setColor(-1);
        int o = vo2.o(-16777216, ru7.m1);
        this.d = context.getDrawable(R.drawable.shadow_story_top);
        this.e = context.getDrawable(R.drawable.shadow_story_bottom);
        Paint paint3 = new Paint();
        this.c = paint3;
        paint3.setColor(o);
        this.f = new ColorDrawable(vo2.f(0.1f, -16777216, -1));
    }

    public final void a(boolean z, boolean z2) {
        z99 z99Var = this.u;
        if (!z2) {
            z99Var.J(z ? 20 : 0, false, false);
            z99Var.L(z ? 20 : 0);
            return;
        }
        if (z) {
            if (z99Var.b0 > 20) {
                z99Var.J(0, false, false);
            }
            z99Var.L(20);
            z99Var.start();
            return;
        }
        int i = z99Var.b0;
        if (i == 0 || i >= 43) {
            return;
        }
        z99Var.L(43);
        z99Var.start();
    }
}
