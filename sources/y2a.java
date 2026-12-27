// default package

import android.graphics.Rect;
import android.text.Layout;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final class y2a implements aqd {
    public final /* synthetic */ Layout a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ int d;
    public final /* synthetic */ TL_iv.pageTableCell e;

    public y2a(Layout layout, int i, int i2, int i3, TL_iv.pageTableCell pagetablecell) {
        this.a = layout;
        this.b = i;
        this.c = i2;
        this.d = i3;
        this.e = pagetablecell;
    }

    @Override // aqd
    public final Layout a() {
        return this.a;
    }

    @Override // aqd
    public final Rect c() {
        return null;
    }

    @Override // aqd
    public final CharSequence getPrefix() {
        return null;
    }

    @Override // aqd
    public final int getRow() {
        return this.d;
    }

    @Override // aqd
    public final CharSequence getText() {
        return qmd.h(this.e);
    }

    @Override // aqd
    public final int getX() {
        return this.b;
    }

    @Override // aqd
    public final int getY() {
        return this.c;
    }
}
