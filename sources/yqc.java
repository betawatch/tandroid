// default package

import android.text.TextPaint;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class yqc {
    public int a;
    public CharSequence b;
    public int c;

    public final int a(TextPaint textPaint) {
        int ceil = (int) Math.ceil(xl5.h(this.b, textPaint));
        this.c = ceil;
        return Math.max(0, ceil);
    }
}
