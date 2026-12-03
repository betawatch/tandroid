// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.text.style.ImageSpan;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class z97 {
    public SpannableStringBuilder a;
    public int b;
    public Drawable c;
    public float d;
    public final int e;
    public final int f;
    public int g = -1;
    public int h = -1;
    public float i = 4.66f;

    public z97(int i, int i2) {
        this.e = i;
        this.f = i2;
    }

    public final CharSequence a(Context context, stb stbVar) {
        SpannableStringBuilder spannableStringBuilder = this.a;
        int i = this.f;
        if (spannableStringBuilder != null && this.c != null && ol.p == this.d) {
            if (this.b != xtb.v0(i, stbVar)) {
                Drawable drawable = this.c;
                int v0 = xtb.v0(i, stbVar);
                this.b = v0;
                drawable.setColorFilter(new PorterDuffColorFilter(v0, PorterDuff.Mode.SRC_IN));
            }
            return this.a;
        }
        if (context == null) {
            return null;
        }
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("v ");
        this.d = ol.p;
        Drawable mutate = context.getResources().getDrawable(this.e).mutate();
        this.c = mutate;
        int v02 = xtb.v0(i, stbVar);
        this.b = v02;
        mutate.setColorFilter(new PorterDuffColorFilter(v02, PorterDuff.Mode.SRC_IN));
        int i2 = this.g;
        int intrinsicWidth = i2 <= 0 ? this.c.getIntrinsicWidth() : ol.M(i2);
        int i3 = this.h;
        int intrinsicHeight = i3 <= 0 ? this.c.getIntrinsicHeight() : ol.M(i3);
        int M = ol.M(this.i);
        this.c.setBounds(0, M, intrinsicWidth, intrinsicHeight + M);
        spannableStringBuilder2.setSpan(new ImageSpan(this.c, 2), 0, 1, 33);
        spannableStringBuilder2.setSpan(new kh3(ol.M(2.0f)), 1, 2, 33);
        this.a = spannableStringBuilder2;
        return spannableStringBuilder2;
    }
}
