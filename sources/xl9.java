// default package

import android.graphics.Rect;
import android.text.Layout;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final class xl9 implements wtb {
    public final /* synthetic */ Layout a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ zl9 d;

    public xl9(zl9 zl9Var, Layout layout, int i, int i2) {
        this.d = zl9Var;
        this.a = layout;
        this.b = i;
        this.c = i2;
    }

    @Override // wtb
    public final Layout a() {
        return this.a;
    }

    @Override // wtb
    public final Rect c() {
        return null;
    }

    @Override // wtb
    public final CharSequence getPrefix() {
        return null;
    }

    @Override // wtb
    public final int getRow() {
        return 0;
    }

    @Override // wtb
    public final CharSequence getText() {
        TL_iv.PageBlock pageBlock;
        TL_iv.PageCaption pageCaption;
        TL_iv.RichText richText;
        kl0 a1 = this.d.c.a1();
        return (a1 == null || (pageBlock = a1.b) == null || (pageCaption = pageBlock.caption) == null || (richText = pageCaption.text) == null) ? "" : bt9.r(richText, null, true);
    }

    @Override // wtb
    public final int getX() {
        return this.b;
    }

    @Override // wtb
    public final int getY() {
        return this.c;
    }
}
