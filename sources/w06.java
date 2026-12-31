// default package

import android.os.Bundle;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class w06 extends k71 {
    public final /* synthetic */ jl3 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w06(Bundle bundle, jl3 jl3Var) {
        super(bundle);
        this.f = jl3Var;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        super.onTransitionAnimationEnd(z, z2);
        if (!z || z2) {
            return;
        }
        this.f.removeSelfFromStack();
    }
}
