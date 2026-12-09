// default package

import org.telegram.tgnet.tl.TL_chatlists;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zh4 implements glc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zi4 b;

    public /* synthetic */ zh4(zi4 zi4Var, byte b) {
        this.a = b;
        this.b = zi4Var;
    }

    @Override // glc
    public final void a(Object obj) {
        byte b = this.a;
        zi4 zi4Var = this.b;
        switch (b) {
            case 0:
                zi4Var.finishFragment();
                break;
            case 1:
            case 3:
                zi4Var.s0((TL_chatlists.TL_exportedChatlistInvite) obj);
                break;
            case 2:
            default:
                zi4Var.r0((TL_chatlists.TL_exportedChatlistInvite) obj);
                break;
        }
    }
}
