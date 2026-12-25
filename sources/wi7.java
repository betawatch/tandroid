// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.text.style.ImageSpan;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class wi7 {
    public SpannableStringBuilder a;
    public int b;
    public Drawable c;
    public float d;
    public final int e;
    public final int f;
    public int g = -1;
    public int h = -1;
    public float i = 4.66f;

    public wi7(int i, int i2) {
        this.e = i;
        this.f = i2;
    }

    public final CharSequence a(Context context, z6c z6cVar) {
        SpannableStringBuilder spannableStringBuilder = this.a;
        int i = this.f;
        if (spannableStringBuilder != null && this.c != null && cn.p == this.d) {
            if (this.b != d7c.u0(i, z6cVar)) {
                Drawable drawable = this.c;
                int u0 = d7c.u0(i, z6cVar);
                this.b = u0;
                drawable.setColorFilter(new PorterDuffColorFilter(u0, PorterDuff.Mode.SRC_IN));
            }
            return this.a;
        }
        if (context == null) {
            return null;
        }
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("v ");
        this.d = cn.p;
        Drawable mutate = context.getResources().getDrawable(this.e).mutate();
        this.c = mutate;
        int u02 = d7c.u0(i, z6cVar);
        this.b = u02;
        mutate.setColorFilter(new PorterDuffColorFilter(u02, PorterDuff.Mode.SRC_IN));
        int i2 = this.g;
        int intrinsicWidth = i2 <= 0 ? this.c.getIntrinsicWidth() : cn.M(i2);
        int i3 = this.h;
        int intrinsicHeight = i3 <= 0 ? this.c.getIntrinsicHeight() : cn.M(i3);
        int M = cn.M(this.i);
        this.c.setBounds(0, M, intrinsicWidth, intrinsicHeight + M);
        spannableStringBuilder2.setSpan(new ImageSpan(this.c, 2), 0, 1, 33);
        spannableStringBuilder2.setSpan(new yl3(cn.M(2.0f)), 1, 2, 33);
        this.a = spannableStringBuilder2;
        return spannableStringBuilder2;
    }
}
