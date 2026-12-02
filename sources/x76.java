// default package

import android.content.Context;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
