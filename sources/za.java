// default package

import android.content.Context;
import android.view.ViewGroup;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class za extends di2 {
    public final /* synthetic */ byte d;
    public final /* synthetic */ ViewGroup e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public za(ow4 ow4Var, Context context, w73 w73Var) {
        super(24, w73Var, context);
        this.d = (byte) 2;
        this.e = ow4Var;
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
                ((ow4) viewGroup).invalidate();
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
