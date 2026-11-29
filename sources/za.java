// default package

import android.content.Context;
import android.view.ViewGroup;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class za extends vh2 {
    public final /* synthetic */ byte d;
    public final /* synthetic */ ViewGroup e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public za(yu4 yu4Var, Context context, f73 f73Var) {
        super(24, f73Var, context);
        this.d = (byte) 2;
        this.e = yu4Var;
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
                ((xg3) viewGroup).invalidate();
                break;
            default:
                super.invalidate();
                ((yu4) viewGroup).invalidate();
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ za(ViewGroup viewGroup, Context context, wqb wqbVar, byte b) {
        super(21, wqbVar, context);
        this.d = b;
        this.e = viewGroup;
    }
}
