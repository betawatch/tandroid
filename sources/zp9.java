// default package

import android.graphics.Rect;
import android.text.Layout;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes3.dex */
public final class zp9 implements azb {
    public final /* synthetic */ Layout a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ bq9 d;

    public zp9(bq9 bq9Var, Layout layout, int i, int i2) {
        this.d = bq9Var;
        this.a = layout;
        this.b = i;
        this.c = i2;
    }

    @Override // azb
    public final Layout a() {
        return this.a;
    }

    @Override // azb
    public final Rect c() {
        return null;
    }

    @Override // azb
    public final CharSequence getPrefix() {
        return null;
    }

    @Override // azb
    public final int getRow() {
        return 0;
    }

    @Override // azb
    public final CharSequence getText() {
        TL_iv.PageBlock pageBlock;
        TL_iv.PageCaption pageCaption;
        TL_iv.RichText richText;
        vl0 l1 = this.d.c.l1();
        return (l1 == null || (pageBlock = l1.b) == null || (pageCaption = pageBlock.caption) == null || (richText = pageCaption.text) == null) ? "" : fx9.r(richText, null, true);
    }

    @Override // azb
    public final int getX() {
        return this.b;
    }

    @Override // azb
    public final int getY() {
        return this.c;
    }
}
