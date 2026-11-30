// default package

import android.content.Context;
import android.graphics.Bitmap;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final class x88 extends scb {
    public final /* synthetic */ jgb I;
    public final /* synthetic */ t98 J;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x88(t98 t98Var, Context context, z88 z88Var, j63 j63Var, jgb jgbVar) {
        super(context, z88Var, j63Var);
        this.J = t98Var;
        this.I = jgbVar;
    }

    @Override // scb
    public final void b(boolean z) {
        p98 p98Var = this.J.G1;
        if (p98Var != null) {
            jgb jgbVar = ((agb) p98Var).d;
            jgbVar.i1 = z;
            jgbVar.U();
        }
    }

    @Override // scb
    public final Bitmap getPlayingBitmap() {
        return this.J.getPlayingBitmap();
    }
}
