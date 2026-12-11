// default package

import org.telegram.tgnet.tl.TL_chatlists;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class yh4 implements xkc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yi4 b;

    public /* synthetic */ yh4(yi4 yi4Var, byte b) {
        this.a = b;
        this.b = yi4Var;
    }

    @Override // xkc
    public final void a(Object obj) {
        byte b = this.a;
        yi4 yi4Var = this.b;
        switch (b) {
            case 0:
                yi4Var.finishFragment();
                break;
            case 1:
            case 3:
                yi4Var.t0((TL_chatlists.TL_exportedChatlistInvite) obj);
                break;
            case 2:
            default:
                yi4Var.s0((TL_chatlists.TL_exportedChatlistInvite) obj);
                break;
        }
    }
}
