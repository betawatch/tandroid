// default package

import android.content.Context;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class zg6 extends bqa {
    public final /* synthetic */ gh6 z2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zg6(gh6 gh6Var, Context context, tpa tpaVar, gh6 gh6Var2, yg6 yg6Var, hvb hvbVar) {
        super(context, 0L, tpaVar, 0, null, null, null, 8, 0, gh6Var2, yg6Var, 0, hvbVar, null);
        this.z2 = gh6Var;
    }

    @Override // bqa
    public final boolean I() {
        return true;
    }

    @Override // bqa
    public final int M0() {
        return 32;
    }

    @Override // bqa
    public final int d1() {
        return 3;
    }

    @Override // bqa
    public final TL_stories.MediaArea getStoriesArea() {
        return this.z2.T0;
    }
}
