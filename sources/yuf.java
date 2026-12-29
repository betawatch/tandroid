// default package

import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final /* synthetic */ class yuf implements pbf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gvf b;
    public final /* synthetic */ c c;
    public final /* synthetic */ long d;

    public /* synthetic */ yuf(gvf gvfVar, c cVar, long j, byte b) {
        this.a = b;
        this.b = gvfVar;
        this.c = cVar;
        this.d = j;
    }

    @Override // pbf
    public final void a(Object obj, Object obj2, Object obj3) {
        byte b = this.a;
        final gvf gvfVar = this.b;
        switch (b) {
            case 0:
                final ubf ubfVar = (ubf) obj3;
                final byte b2 = 0;
                this.c.u0(gvfVar.f, gvfVar.h, this.d, (String) obj, ((Boolean) obj2).booleanValue() ? gvfVar.v0() : null, null, gvfVar.n, new ubf() { // from class: avf
                    @Override // ubf
                    public final void a(Object obj4) {
                        byte b3 = b2;
                        byte b4 = 4;
                        ubf ubfVar2 = ubfVar;
                        gvf gvfVar2 = gvfVar;
                        String str = (String) obj4;
                        gvfVar2.getClass();
                        switch (b3) {
                            case 0:
                                ubfVar2.a(str);
                                if (!c.P(str) && str == null) {
                                    gvfVar2.fragmentView.postDelayed(new uuf(gvfVar2, b4), 220L);
                                    break;
                                }
                                break;
                            default:
                                ubfVar2.a(str);
                                if (!c.P(str) && str == null) {
                                    gvfVar2.fragmentView.postDelayed(new uuf(gvfVar2, b4), 220L);
                                    break;
                                }
                                break;
                        }
                    }
                }, new xuf(gvfVar, (byte) 2));
                break;
            default:
                String str = (String) obj;
                final ubf ubfVar2 = (ubf) obj3;
                final byte b3 = 1;
                this.c.u0(gvfVar.f, gvfVar.h, this.d, str, ((Boolean) obj2).booleanValue() ? gvfVar.v0() : null, null, gvfVar.n, new ubf() { // from class: avf
                    @Override // ubf
                    public final void a(Object obj4) {
                        byte b32 = b3;
                        byte b4 = 4;
                        ubf ubfVar22 = ubfVar2;
                        gvf gvfVar2 = gvfVar;
                        String str2 = (String) obj4;
                        gvfVar2.getClass();
                        switch (b32) {
                            case 0:
                                ubfVar22.a(str2);
                                if (!c.P(str2) && str2 == null) {
                                    gvfVar2.fragmentView.postDelayed(new uuf(gvfVar2, b4), 220L);
                                    break;
                                }
                                break;
                            default:
                                ubfVar22.a(str2);
                                if (!c.P(str2) && str2 == null) {
                                    gvfVar2.fragmentView.postDelayed(new uuf(gvfVar2, b4), 220L);
                                    break;
                                }
                                break;
                        }
                    }
                }, new xuf(gvfVar, (byte) 3));
                break;
        }
    }
}
