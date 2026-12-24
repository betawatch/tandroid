// default package

import android.text.TextPaint;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class v5d {
    public int a;
    public CharSequence b;
    public int c;

    public final int a(TextPaint textPaint) {
        int ceil = (int) Math.ceil(ws5.h(this.b, textPaint));
        this.c = ceil;
        return Math.max(0, ceil);
    }
}
