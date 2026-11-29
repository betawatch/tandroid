// default package

import android.content.Context;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final class v88 {
    public final Paint a;
    public final Paint b;
    public final Paint c;
    public final Drawable d;
    public final Drawable e;
    public final ColorDrawable f;
    public final eq g = new eq((byte) 1);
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
    public final q49 t;
    public final q49 u;

    public v88(Context context) {
        this.m = context.getDrawable(R.drawable.media_share);
        this.o = context.getDrawable(R.drawable.media_like);
        this.n = context.getDrawable(R.drawable.media_repost);
        Drawable drawable = context.getDrawable(R.drawable.media_like_active);
        this.p = drawable;
        drawable.setColorFilter(new PorterDuffColorFilter(-53704, PorterDuff.Mode.MULTIPLY));
        this.q = context.getDrawable(R.drawable.media_more);
        this.r = context.getDrawable(R.drawable.menu_stream_pip);
        this.s = context.getDrawable(R.drawable.msg_delete);
        this.u = new q49(R.raw.media_mute_unmute, hm.L(28.0f), hm.L(28.0f), true, null);
        q49 q49Var = new q49(R.raw.media_mute_unmute, hm.L(28.0f), hm.L(28.0f), true, null);
        this.t = q49Var;
        q49Var.I(20, false, true);
        q49Var.stop();
        Paint paint = new Paint(1);
        this.a = paint;
        paint.setColor(1442840575);
        Paint paint2 = new Paint(1);
        this.b = paint2;
        paint2.setColor(-1);
        int p = co2.p(-16777216, op7.m1);
        this.d = context.getDrawable(R.drawable.shadow_story_top);
        this.e = context.getDrawable(R.drawable.shadow_story_bottom);
        Paint paint3 = new Paint();
        this.c = paint3;
        paint3.setColor(p);
        this.f = new ColorDrawable(co2.f(0.1f, -16777216, -1));
    }

    public final void a(boolean z, boolean z2) {
        q49 q49Var = this.u;
        if (!z2) {
            q49Var.I(z ? 20 : 0, false, false);
            q49Var.K(z ? 20 : 0);
            return;
        }
        if (z) {
            if (q49Var.b0 > 20) {
                q49Var.I(0, false, false);
            }
            q49Var.K(20);
            q49Var.start();
            return;
        }
        int i = q49Var.b0;
        if (i == 0 || i >= 43) {
            return;
        }
        q49Var.K(43);
        q49Var.start();
    }
}
