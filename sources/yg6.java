// default package

import android.content.Context;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class yg6 extends n19 {
    public final /* synthetic */ kh6 a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yg6(kh6 kh6Var, Context context, krd krdVar) {
        super(krdVar, context, true);
        this.a0 = kh6Var;
    }

    @Override // android.view.View
    public final void invalidate() {
        if (this.a0.Z1) {
            return;
        }
        super.invalidate();
    }
}
