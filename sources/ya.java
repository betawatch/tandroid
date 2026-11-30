// default package

import android.content.Context;
import android.view.ViewGroup;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class ya extends xg2 {
    public final /* synthetic */ byte d;
    public final /* synthetic */ ViewGroup e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ya(pu4 pu4Var, Context context, g63 g63Var) {
        super(24, g63Var, context);
        this.d = (byte) 2;
        this.e = pu4Var;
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
                ((xf3) viewGroup).invalidate();
                break;
            default:
                super.invalidate();
                ((pu4) viewGroup).invalidate();
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ya(ViewGroup viewGroup, Context context, kqb kqbVar, byte b) {
        super(21, kqbVar, context);
        this.d = b;
        this.e = viewGroup;
    }
}
