// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class xa7 extends erc {
    public final /* synthetic */ Context a;
    public final /* synthetic */ rb7 b;

    public xa7(rb7 rb7Var, Context context) {
        this.b = rb7Var;
        this.a = context;
    }

    @Override // erc
    public final View d(int i) {
        return new lb7(this.b, this.a, i);
    }

    @Override // erc
    public final int e() {
        return this.b.e.a.size();
    }

    @Override // erc
    public final int h(int i) {
        return ((ob7) this.b.e.a.get(i)).a;
    }
}
