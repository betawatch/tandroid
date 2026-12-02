// default package

import android.text.TextPaint;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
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
