// default package

import android.graphics.Rect;
import android.text.Layout;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes3.dex */
public final class zk9 implements jsb {
    public final /* synthetic */ Layout a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ bl9 d;

    public zk9(bl9 bl9Var, Layout layout, int i, int i2) {
        this.d = bl9Var;
        this.a = layout;
        this.b = i;
        this.c = i2;
    }

    @Override // jsb
    public final Layout a() {
        return this.a;
    }

    @Override // jsb
    public final Rect c() {
        return null;
    }

    @Override // jsb
    public final CharSequence getPrefix() {
        return null;
    }

    @Override // jsb
    public final int getRow() {
        return 0;
    }

    @Override // jsb
    public final CharSequence getText() {
        jl0 jl0Var = this.d.f;
        if (jl0Var == null) {
            return "";
        }
        TL_iv.PageBlock pageBlock = jl0Var.b;
        return pageBlock instanceof TL_iv.pageBlockDetails ? wr9.r(((TL_iv.pageBlockDetails) pageBlock).title, null, true) : "";
    }

    @Override // jsb
    public final int getX() {
        return this.b;
    }

    @Override // jsb
    public final int getY() {
        return this.c;
    }
}
