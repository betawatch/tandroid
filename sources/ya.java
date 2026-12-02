// default package

import android.content.Context;
import android.view.ViewGroup;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class ya extends qh2 {
    public final /* synthetic */ byte d;
    public final /* synthetic */ ViewGroup e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ya(uv4 uv4Var, Context context, d73 d73Var) {
        super(24, d73Var, context);
        this.d = (byte) 2;
        this.e = uv4Var;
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
                ((uv4) viewGroup).invalidate();
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ya(ViewGroup viewGroup, Context context, atb atbVar, byte b) {
        super(21, atbVar, context);
        this.d = b;
        this.e = viewGroup;
    }
}
