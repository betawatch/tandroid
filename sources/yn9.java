// default package

import android.graphics.Rect;
import android.text.Layout;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes3.dex */
public final class yn9 implements iwb {
    public final /* synthetic */ Layout a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ ao9 d;

    public yn9(ao9 ao9Var, Layout layout, int i, int i2) {
        this.d = ao9Var;
        this.a = layout;
        this.b = i;
        this.c = i2;
    }

    @Override // iwb
    public final Layout a() {
        return this.a;
    }

    @Override // iwb
    public final Rect c() {
        return null;
    }

    @Override // iwb
    public final CharSequence getPrefix() {
        return null;
    }

    @Override // iwb
    public final int getRow() {
        return 0;
    }

    @Override // iwb
    public final CharSequence getText() {
        TL_iv.PageBlock pageBlock;
        TL_iv.PageCaption pageCaption;
        TL_iv.RichText richText;
        wl0 V0 = this.d.c.V0();
        return (V0 == null || (pageBlock = V0.b) == null || (pageCaption = pageBlock.caption) == null || (richText = pageCaption.text) == null) ? "" : ev9.r(richText, null, true);
    }

    @Override // iwb
    public final int getX() {
        return this.b;
    }

    @Override // iwb
    public final int getY() {
        return this.c;
    }
}
