// default package

import android.graphics.Rect;
import android.text.Layout;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final class yh9 implements mpb {
    public final /* synthetic */ Layout a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ ai9 d;

    public yh9(ai9 ai9Var, Layout layout, int i, int i2) {
        this.d = ai9Var;
        this.a = layout;
        this.b = i;
        this.c = i2;
    }

    @Override // mpb, xk7
    public final Layout a() {
        return this.a;
    }

    @Override // mpb
    public final Rect c() {
        return null;
    }

    @Override // mpb
    public final CharSequence getPrefix() {
        return null;
    }

    @Override // mpb
    public final int getRow() {
        return 0;
    }

    @Override // mpb
    public final CharSequence getText() {
        TL_iv.PageBlock pageBlock;
        TL_iv.PageCaption pageCaption;
        TL_iv.RichText richText;
        ml0 Y0 = this.d.c.Y0();
        return (Y0 == null || (pageBlock = Y0.b) == null || (pageCaption = pageBlock.caption) == null || (richText = pageCaption.text) == null) ? "" : ep9.r(richText, null, true);
    }

    @Override // mpb
    public final int getX() {
        return this.b;
    }

    @Override // mpb
    public final int getY() {
        return this.c;
    }
}
