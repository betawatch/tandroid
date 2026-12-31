// default package

import android.content.Context;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final class veb extends m9b {
    public final /* synthetic */ efb V0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public veb(efb efbVar, int i, Context context, efb efbVar2, j63 j63Var) {
        super(i, context, efbVar2, j63Var);
        this.V0 = efbVar;
    }

    @Override // android.view.View
    public final void invalidate() {
        if (dm5.c) {
            dm5.b.add(this);
        } else {
            super.invalidate();
        }
    }

    @Override // android.view.View
    public final void invalidate(int i, int i2, int i3, int i4) {
        if (dm5.c) {
            dm5.b.add(this);
        } else {
            super.invalidate(i, i2, i3, i4);
        }
    }
}
