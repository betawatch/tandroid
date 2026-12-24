// default package

import android.content.Context;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class vj6 extends kua {
    public final /* synthetic */ ck6 k2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vj6(ck6 ck6Var, Context context, cua cuaVar, ck6 ck6Var2, uj6 uj6Var, k0c k0cVar) {
        super(context, 0L, cuaVar, 0, null, null, null, 8, 0, ck6Var2, uj6Var, 0, k0cVar, null);
        this.k2 = ck6Var;
    }

    @Override // kua
    public final boolean I() {
        return true;
    }

    @Override // kua
    public final int O0() {
        return 32;
    }

    @Override // kua
    public final int f1() {
        return 3;
    }

    @Override // kua
    public final TL_stories.MediaArea getStoriesArea() {
        return this.k2.T0;
    }
}
