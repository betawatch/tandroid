// default package

import android.text.TextPaint;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class xnc {
    public int a;
    public CharSequence b;
    public int c;

    public final int a(TextPaint textPaint) {
        int ceil = (int) Math.ceil(kj5.h(this.b, textPaint));
        this.c = ceil;
        return Math.max(0, ceil);
    }
}
