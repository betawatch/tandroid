// default package

import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final /* synthetic */ class zo0 implements qic {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ip0 b;

    public /* synthetic */ zo0(ip0 ip0Var, byte b) {
        this.a = b;
        this.b = ip0Var;
    }

    @Override // qic
    public final void a(Object obj) {
        byte b = this.a;
        ip0 ip0Var = this.b;
        switch (b) {
            case 0:
                ip0Var.V = (xh1) obj;
                break;
            default:
                ol.d3(new w30(ip0Var, (TL_stories.TL_premium_boostsStatus) obj, (byte) 14));
                break;
        }
    }
}
