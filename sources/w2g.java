// default package

import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final /* synthetic */ class w2g implements tjf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ e3g b;
    public final /* synthetic */ c c;
    public final /* synthetic */ long d;

    public /* synthetic */ w2g(e3g e3gVar, c cVar, long j, byte b) {
        this.a = b;
        this.b = e3gVar;
        this.c = cVar;
        this.d = j;
    }

    @Override // tjf
    public final void a(Object obj, Object obj2, Object obj3) {
        byte b = this.a;
        final e3g e3gVar = this.b;
        switch (b) {
            case 0:
                final yjf yjfVar = (yjf) obj3;
                final byte b2 = 0;
                this.c.u0(e3gVar.f, e3gVar.h, this.d, (String) obj, ((Boolean) obj2).booleanValue() ? e3gVar.u0() : null, null, e3gVar.n, new yjf() { // from class: y2g
                    @Override // yjf
                    public final void a(Object obj4) {
                        byte b3 = b2;
                        byte b4 = 4;
                        yjf yjfVar2 = yjfVar;
                        e3g e3gVar2 = e3gVar;
                        String str = (String) obj4;
                        e3gVar2.getClass();
                        switch (b3) {
                            case 0:
                                yjfVar2.a(str);
                                if (!c.P(str) && str == null) {
                                    e3gVar2.fragmentView.postDelayed(new s2g(e3gVar2, b4), 220L);
                                    break;
                                }
                                break;
                            default:
                                yjfVar2.a(str);
                                if (!c.P(str) && str == null) {
                                    e3gVar2.fragmentView.postDelayed(new s2g(e3gVar2, b4), 220L);
                                    break;
                                }
                                break;
                        }
                    }
                }, new v2g(e3gVar, (byte) 2));
                break;
            default:
                String str = (String) obj;
                final yjf yjfVar2 = (yjf) obj3;
                final byte b3 = 1;
                this.c.u0(e3gVar.f, e3gVar.h, this.d, str, ((Boolean) obj2).booleanValue() ? e3gVar.u0() : null, null, e3gVar.n, new yjf() { // from class: y2g
                    @Override // yjf
                    public final void a(Object obj4) {
                        byte b32 = b3;
                        byte b4 = 4;
                        yjf yjfVar22 = yjfVar2;
                        e3g e3gVar2 = e3gVar;
                        String str2 = (String) obj4;
                        e3gVar2.getClass();
                        switch (b32) {
                            case 0:
                                yjfVar22.a(str2);
                                if (!c.P(str2) && str2 == null) {
                                    e3gVar2.fragmentView.postDelayed(new s2g(e3gVar2, b4), 220L);
                                    break;
                                }
                                break;
                            default:
                                yjfVar22.a(str2);
                                if (!c.P(str2) && str2 == null) {
                                    e3gVar2.fragmentView.postDelayed(new s2g(e3gVar2, b4), 220L);
                                    break;
                                }
                                break;
                        }
                    }
                }, new v2g(e3gVar, (byte) 3));
                break;
        }
    }
}
