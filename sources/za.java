// default package

import android.content.Context;
import android.view.ViewGroup;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class za extends ei2 {
    public final /* synthetic */ byte d;
    public final /* synthetic */ ViewGroup e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public za(pw4 pw4Var, Context context, x73 x73Var) {
        super(24, x73Var, context);
        this.d = (byte) 2;
        this.e = pw4Var;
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
                ((nh3) viewGroup).invalidate();
                break;
            default:
                super.invalidate();
                ((pw4) viewGroup).invalidate();
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ za(ViewGroup viewGroup, Context context, stb stbVar, byte b) {
        super(21, stbVar, context);
        this.d = b;
        this.e = viewGroup;
    }
}
