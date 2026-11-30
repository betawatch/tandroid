// default package

import android.content.Context;
import android.view.ViewGroup;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class za extends yg2 {
    public final /* synthetic */ byte d;
    public final /* synthetic */ ViewGroup e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public za(yu4 yu4Var, Context context, j63 j63Var) {
        super(24, j63Var, context);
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
                ((ag3) viewGroup).invalidate();
                break;
            default:
                super.invalidate();
                ((yu4) viewGroup).invalidate();
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ za(ViewGroup viewGroup, Context context, trb trbVar, byte b) {
        super(21, trbVar, context);
        this.d = b;
        this.e = viewGroup;
    }
}
