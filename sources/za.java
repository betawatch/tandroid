// default package

import android.content.Context;
import android.view.ViewGroup;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class za extends di2 {
    public final /* synthetic */ byte d;
    public final /* synthetic */ ViewGroup e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public za(nw4 nw4Var, Context context, w73 w73Var) {
        super(24, w73Var, context);
        this.d = (byte) 2;
        this.e = nw4Var;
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
                ((nw4) viewGroup).invalidate();
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ za(ViewGroup viewGroup, Context context, rtb rtbVar, byte b) {
        super(21, rtbVar, context);
        this.d = b;
        this.e = viewGroup;
    }
}
