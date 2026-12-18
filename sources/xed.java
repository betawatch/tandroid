// default package

import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class xed implements tvc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ffd b;
    public final /* synthetic */ c c;
    public final /* synthetic */ long d;

    public /* synthetic */ xed(ffd ffdVar, c cVar, long j, byte b) {
        this.a = b;
        this.b = ffdVar;
        this.c = cVar;
        this.d = j;
    }

    @Override // tvc
    public final void a(Object obj, Object obj2, Object obj3) {
        byte b = this.a;
        final ffd ffdVar = this.b;
        switch (b) {
            case 0:
                final yvc yvcVar = (yvc) obj3;
                final byte b2 = 0;
                this.c.r0(ffdVar.f, ffdVar.h, this.d, (String) obj, ((Boolean) obj2).booleanValue() ? ffdVar.u0() : null, null, ffdVar.n, new yvc() { // from class: zed
                    @Override // yvc
                    public final void a(Object obj4) {
                        byte b3 = b2;
                        byte b4 = 4;
                        yvc yvcVar2 = yvcVar;
                        ffd ffdVar2 = ffdVar;
                        String str = (String) obj4;
                        ffdVar2.getClass();
                        switch (b3) {
                            case 0:
                                yvcVar2.a(str);
                                if (!c.N(str) && str == null) {
                                    ffdVar2.fragmentView.postDelayed(new ted(ffdVar2, b4), 220L);
                                    break;
                                }
                                break;
                            default:
                                yvcVar2.a(str);
                                if (!c.N(str) && str == null) {
                                    ffdVar2.fragmentView.postDelayed(new ted(ffdVar2, b4), 220L);
                                    break;
                                }
                                break;
                        }
                    }
                }, new wed(ffdVar, (byte) 2));
                break;
            default:
                String str = (String) obj;
                final yvc yvcVar2 = (yvc) obj3;
                final byte b3 = 1;
                this.c.r0(ffdVar.f, ffdVar.h, this.d, str, ((Boolean) obj2).booleanValue() ? ffdVar.u0() : null, null, ffdVar.n, new yvc() { // from class: zed
                    @Override // yvc
                    public final void a(Object obj4) {
                        byte b32 = b3;
                        byte b4 = 4;
                        yvc yvcVar22 = yvcVar2;
                        ffd ffdVar2 = ffdVar;
                        String str2 = (String) obj4;
                        ffdVar2.getClass();
                        switch (b32) {
                            case 0:
                                yvcVar22.a(str2);
                                if (!c.N(str2) && str2 == null) {
                                    ffdVar2.fragmentView.postDelayed(new ted(ffdVar2, b4), 220L);
                                    break;
                                }
                                break;
                            default:
                                yvcVar22.a(str2);
                                if (!c.N(str2) && str2 == null) {
                                    ffdVar2.fragmentView.postDelayed(new ted(ffdVar2, b4), 220L);
                                    break;
                                }
                                break;
                        }
                    }
                }, new wed(ffdVar, (byte) 3));
                break;
        }
    }
}
