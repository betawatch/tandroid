// default package

import android.graphics.Rect;
import android.text.Layout;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class vv9 implements rod {
    public final /* synthetic */ Layout a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ xv9 d;

    public vv9(xv9 xv9Var, Layout layout, int i, int i2) {
        this.d = xv9Var;
        this.a = layout;
        this.b = i;
        this.c = i2;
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
        return 0;
    }

    @Override // rod
    public final CharSequence getText() {
        jn0 jn0Var = this.d.f;
        if (jn0Var == null) {
            return "";
        }
        TL_iv.PageBlock pageBlock = jn0Var.b;
        return pageBlock instanceof TL_iv.pageBlockDetails ? s2a.r(((TL_iv.pageBlockDetails) pageBlock).title, null, true) : "";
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
