// default package

import android.graphics.Rect;
import android.text.Layout;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class z1a implements rod {
    public final /* synthetic */ Layout a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ int d;
    public final /* synthetic */ TL_iv.pageTableCell e;

    public z1a(Layout layout, int i, int i2, int i3, TL_iv.pageTableCell pagetablecell) {
        this.a = layout;
        this.b = i;
        this.c = i2;
        this.d = i3;
        this.e = pagetablecell;
    }

    @Override // rod
    public final Layout a() {
        return this.a;
    }

    @Override // rod
    public final Rect c() {
        return null;
    }

    @Override // rod
    public final CharSequence getPrefix() {
        return null;
    }

    @Override // rod
    public final int getRow() {
        return this.d;
    }

    @Override // rod
    public final CharSequence getText() {
        return hld.h(this.e);
    }

    @Override // rod
    public final int getX() {
        return this.b;
    }

    @Override // rod
    public final int getY() {
        return this.c;
    }
}
