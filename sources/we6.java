// default package

import android.content.Context;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class we6 extends yma {
    public final /* synthetic */ df6 x2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public we6(df6 df6Var, Context context, qma qmaVar, df6 df6Var2, ve6 ve6Var, trb trbVar) {
        super(context, 0L, qmaVar, 0, null, null, null, 8, 0, df6Var2, ve6Var, 0, trbVar, null);
        this.x2 = df6Var;
    }

    @Override // yma
    public final boolean H() {
        return true;
    }

    @Override // yma
    public final int I0() {
        return 32;
    }

    @Override // yma
    public final int Z0() {
        return 3;
    }

    @Override // yma
    public final TL_stories.MediaArea getStoriesArea() {
        return this.x2.T0;
    }
}
