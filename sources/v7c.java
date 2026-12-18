// default package

import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class v7c implements yvc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ f9c b;

    public /* synthetic */ v7c(f9c f9cVar, byte b) {
        this.a = b;
        this.b = f9cVar;
    }

    @Override // yvc
    public final void a(Object obj) {
        byte b = this.a;
        f9c f9cVar = this.b;
        switch (b) {
            case 0:
                f9cVar.s1 = ((Float) obj).floatValue();
                f9cVar.C0.invalidate();
                f9cVar.f1();
                break;
            case 1:
                f9cVar.a2 = (TL_stories.TL_premium_boostsStatus) obj;
                f9cVar.Z1 = true;
                f9cVar.u1(true);
                f9cVar.Y1 = false;
                break;
            default:
                f9cVar.g1((cj1) obj);
                break;
        }
    }
}
