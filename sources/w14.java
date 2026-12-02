// default package

import android.content.Context;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
