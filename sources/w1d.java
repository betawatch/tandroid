// default package

import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final /* synthetic */ class w1d implements hkc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ e2d b;
    public final /* synthetic */ c c;
    public final /* synthetic */ long d;

    public /* synthetic */ w1d(e2d e2dVar, c cVar, long j, byte b) {
        this.a = b;
        this.b = e2dVar;
        this.c = cVar;
        this.d = j;
    }

    @Override // hkc
    public final void a(Object obj, Object obj2, Object obj3) {
        byte b = this.a;
        final e2d e2dVar = this.b;
        switch (b) {
            case 0:
                final mkc mkcVar = (mkc) obj3;
                final byte b2 = 0;
                this.c.q0(e2dVar.f, e2dVar.h, this.d, (String) obj, ((Boolean) obj2).booleanValue() ? e2dVar.n0() : null, null, e2dVar.n, new mkc() { // from class: y1d
                    @Override // mkc
                    public final void a(Object obj4) {
                        byte b3 = b2;
                        byte b4 = 4;
                        mkc mkcVar2 = mkcVar;
                        e2d e2dVar2 = e2dVar;
                        String str = (String) obj4;
                        e2dVar2.getClass();
                        switch (b3) {
                            case 0:
                                mkcVar2.a(str);
                                if (!c.N(str) && str == null) {
                                    e2dVar2.fragmentView.postDelayed(new s1d(e2dVar2, b4), 220L);
                                    break;
                                }
                                break;
                            default:
                                mkcVar2.a(str);
                                if (!c.N(str) && str == null) {
                                    e2dVar2.fragmentView.postDelayed(new s1d(e2dVar2, b4), 220L);
                                    break;
                                }
                                break;
                        }
                    }
                }, new v1d(e2dVar, (byte) 2));
                break;
            default:
                String str = (String) obj;
                final mkc mkcVar2 = (mkc) obj3;
                final byte b3 = 1;
                this.c.q0(e2dVar.f, e2dVar.h, this.d, str, ((Boolean) obj2).booleanValue() ? e2dVar.n0() : null, null, e2dVar.n, new mkc() { // from class: y1d
                    @Override // mkc
                    public final void a(Object obj4) {
                        byte b32 = b3;
                        byte b4 = 4;
                        mkc mkcVar22 = mkcVar2;
                        e2d e2dVar2 = e2dVar;
                        String str2 = (String) obj4;
                        e2dVar2.getClass();
                        switch (b32) {
                            case 0:
                                mkcVar22.a(str2);
                                if (!c.N(str2) && str2 == null) {
                                    e2dVar2.fragmentView.postDelayed(new s1d(e2dVar2, b4), 220L);
                                    break;
                                }
                                break;
                            default:
                                mkcVar22.a(str2);
                                if (!c.N(str2) && str2 == null) {
                                    e2dVar2.fragmentView.postDelayed(new s1d(e2dVar2, b4), 220L);
                                    break;
                                }
                                break;
                        }
                    }
                }, new v1d(e2dVar, (byte) 3));
                break;
        }
    }
}
