// default package

import org.telegram.tgnet.tl.TL_chatlists;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zm4 implements ege {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yn4 b;

    public /* synthetic */ zm4(yn4 yn4Var, byte b) {
        this.a = b;
        this.b = yn4Var;
    }

    @Override // ege
    public final void a(Object obj) {
        byte b = this.a;
        yn4 yn4Var = this.b;
        switch (b) {
            case 0:
                yn4Var.finishFragment();
                break;
            case 1:
            case 3:
                yn4Var.A0((TL_chatlists.TL_exportedChatlistInvite) obj);
                break;
            case 2:
            default:
                yn4Var.z0((TL_chatlists.TL_exportedChatlistInvite) obj);
                break;
        }
    }
}
