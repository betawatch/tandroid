// default package

import android.content.Context;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class xp6 extends a2b {
    public final /* synthetic */ eq6 n2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xp6(eq6 eq6Var, Context context, s1b s1bVar, eq6 eq6Var2, wp6 wp6Var, h8c h8cVar) {
        super(context, 0L, s1bVar, 0, null, null, null, 8, 0, eq6Var2, wp6Var, 0, h8cVar, null);
        this.n2 = eq6Var;
    }

    @Override // a2b
    public final boolean I() {
        return true;
    }

    @Override // a2b
    public final int O0() {
        return 32;
    }

    @Override // a2b
    public final int f1() {
        return 3;
    }

    @Override // a2b
    public final TL_stories.MediaArea getStoriesArea() {
        return this.n2.W0;
    }
}
