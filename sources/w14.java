// default package

import android.content.Context;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class w14 extends f44 {
    public final /* synthetic */ r44 I;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w14(r44 r44Var, Context context) {
        super(r44Var, context, 2);
        this.I = r44Var;
    }

    @Override // android.view.View
    public final void setTranslationY(float f) {
        if (getTranslationY() != f) {
            super.setTranslationY(f);
            this.I.h0.invalidate();
        }
    }
}
