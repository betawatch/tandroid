// default package

import android.content.Context;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class x76 extends up8 {
    public final /* synthetic */ j86 S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x76(j86 j86Var, Context context, stb stbVar) {
        super(stbVar, context, true);
        this.S = j86Var;
    }

    @Override // android.view.View
    public final void invalidate() {
        if (this.S.W1) {
            return;
        }
        super.invalidate();
    }
}
