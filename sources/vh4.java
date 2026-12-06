// default package

import org.telegram.tgnet.tl.TL_chatlists;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class vh4 implements mkc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vi4 b;

    public /* synthetic */ vh4(vi4 vi4Var, byte b) {
        this.a = b;
        this.b = vi4Var;
    }

    @Override // mkc
    public final void a(Object obj) {
        byte b = this.a;
        vi4 vi4Var = this.b;
        switch (b) {
            case 0:
                vi4Var.finishFragment();
                break;
            case 1:
            case 3:
                vi4Var.s0((TL_chatlists.TL_exportedChatlistInvite) obj);
                break;
            case 2:
            default:
                vi4Var.r0((TL_chatlists.TL_exportedChatlistInvite) obj);
                break;
        }
    }
}
