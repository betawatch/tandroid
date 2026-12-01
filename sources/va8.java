// default package

import android.content.Context;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final class va8 {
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
    public final r69 t;
    public final r69 u;

    public va8(Context context) {
        this.m = context.getDrawable(R.drawable.media_share);
        this.o = context.getDrawable(R.drawable.media_like);
        this.n = context.getDrawable(R.drawable.media_repost);
        Drawable drawable = context.getDrawable(R.drawable.media_like_active);
        this.p = drawable;
        drawable.setColorFilter(new PorterDuffColorFilter(-53704, PorterDuff.Mode.MULTIPLY));
        this.q = context.getDrawable(R.drawable.media_more);
        this.r = context.getDrawable(R.drawable.menu_stream_pip);
        this.s = context.getDrawable(R.drawable.msg_delete);
        this.u = new r69(R.raw.media_mute_unmute, gl.M(28.0f), gl.M(28.0f), true, null);
        r69 r69Var = new r69(R.raw.media_mute_unmute, gl.M(28.0f), gl.M(28.0f), true, null);
        this.t = r69Var;
        r69Var.I(20, false, true);
        r69Var.stop();
        Paint paint = new Paint(1);
        this.a = paint;
        paint.setColor(1442840575);
        Paint paint2 = new Paint(1);
        this.b = paint2;
        paint2.setColor(-1);
        int o = yn2.o(-16777216, nr7.m1);
        this.d = context.getDrawable(R.drawable.shadow_story_top);
        this.e = context.getDrawable(R.drawable.shadow_story_bottom);
        Paint paint3 = new Paint();
        this.c = paint3;
        paint3.setColor(o);
        this.f = new ColorDrawable(yn2.f(0.1f, -16777216, -1));
    }

    public final void a(boolean z, boolean z2) {
        r69 r69Var = this.u;
        if (!z2) {
            r69Var.I(z ? 20 : 0, false, false);
            r69Var.K(z ? 20 : 0);
            return;
        }
        if (z) {
            if (r69Var.b0 > 20) {
                r69Var.I(0, false, false);
            }
            r69Var.K(20);
            r69Var.start();
            return;
        }
        int i = r69Var.b0;
        if (i == 0 || i >= 43) {
            return;
        }
        r69Var.K(43);
        r69Var.start();
    }
}
