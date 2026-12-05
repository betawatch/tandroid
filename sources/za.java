// default package

import android.content.Context;
import android.view.ViewGroup;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class za extends di2 {
    public final /* synthetic */ byte d;
    public final /* synthetic */ ViewGroup e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public za(yw4 yw4Var, Context context, w73 w73Var) {
        super(24, w73Var, context);
        this.d = (byte) 2;
        this.e = yw4Var;
    }

    @Override // android.view.View
    public final void invalidate() {
        byte b = this.d;
        ViewGroup viewGroup = this.e;
        switch (b) {
            case 0:
                super.invalidate();
                ((cb) viewGroup).invalidate();
                break;
            case 1:
                super.invalidate();
                ((mh3) viewGroup).invalidate();
                break;
            default:
                super.invalidate();
                ((yw4) viewGroup).invalidate();
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ za(ViewGroup viewGroup, Context context, hvb hvbVar, byte b) {
        super(21, hvbVar, context);
        this.d = b;
        this.e = viewGroup;
    }
}
