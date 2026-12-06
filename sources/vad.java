// default package

import android.view.WindowInsets;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class vad extends uad {
    public static final zad s;

    static {
        WindowInsets windowInsets;
        windowInsets = WindowInsets.CONSUMED;
        s = zad.h(null, windowInsets);
    }

    public vad(zad zadVar, WindowInsets windowInsets) {
        super(zadVar, windowInsets);
    }

    @Override // uad, qad, wad
    public uu5 f(int i) {
        return uu5.c(this.c.getInsets(yad.a(i)));
    }

    @Override // uad, qad, wad
    public uu5 g(int i) {
        return uu5.c(this.c.getInsetsIgnoringVisibility(yad.a(i)));
    }

    @Override // uad, qad, wad
    public boolean p(int i) {
        return this.c.isVisible(yad.a(i));
    }
}
