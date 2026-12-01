// default package

import android.content.Context;
import android.view.ViewGroup;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class ya extends qh2 {
    public final /* synthetic */ byte d;
    public final /* synthetic */ ViewGroup e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ya(vv4 vv4Var, Context context, d73 d73Var) {
        super(24, d73Var, context);
        this.d = (byte) 2;
        this.e = vv4Var;
    }

    @Override // android.view.View
    public final void invalidate() {
        byte b = this.d;
        ViewGroup viewGroup = this.e;
        switch (b) {
            case 0:
                super.invalidate();
                ((bb) viewGroup).invalidate();
                break;
            case 1:
                super.invalidate();
                ((tg3) viewGroup).invalidate();
                break;
            default:
                super.invalidate();
                ((vv4) viewGroup).invalidate();
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ya(ViewGroup viewGroup, Context context, ysb ysbVar, byte b) {
        super(21, ysbVar, context);
        this.d = b;
        this.e = viewGroup;
    }
}
