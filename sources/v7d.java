// default package

import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes3.dex */
public final /* synthetic */ class v7d implements xpc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ e8d b;
    public final /* synthetic */ c c;
    public final /* synthetic */ long d;

    public /* synthetic */ v7d(e8d e8dVar, c cVar, long j, byte b) {
        this.a = b;
        this.b = e8dVar;
        this.c = cVar;
        this.d = j;
    }

    @Override // xpc
    public final void a(Object obj, Object obj2, Object obj3) {
        byte b = this.a;
        final e8d e8dVar = this.b;
        switch (b) {
            case 0:
                final cqc cqcVar = (cqc) obj3;
                final byte b2 = 0;
                this.c.u0(e8dVar.f, e8dVar.h, this.d, (String) obj, ((Boolean) obj2).booleanValue() ? e8dVar.n0() : null, null, e8dVar.n, new cqc() { // from class: x7d
                    @Override // cqc
                    public final void a(Object obj4) {
                        byte b3 = b2;
                        byte b4 = 4;
                        cqc cqcVar2 = cqcVar;
                        e8d e8dVar2 = e8dVar;
                        String str = (String) obj4;
                        e8dVar2.getClass();
                        switch (b3) {
                            case 0:
                                cqcVar2.a(str);
                                if (!c.P(str) && str == null) {
                                    e8dVar2.fragmentView.postDelayed(new r7d(e8dVar2, b4), 220L);
                                    break;
                                }
                                break;
                            default:
                                cqcVar2.a(str);
                                if (!c.P(str) && str == null) {
                                    e8dVar2.fragmentView.postDelayed(new r7d(e8dVar2, b4), 220L);
                                    break;
                                }
                                break;
                        }
                    }
                }, new u7d(e8dVar, (byte) 2));
                break;
            default:
                String str = (String) obj;
                final cqc cqcVar2 = (cqc) obj3;
                final byte b3 = 1;
                this.c.u0(e8dVar.f, e8dVar.h, this.d, str, ((Boolean) obj2).booleanValue() ? e8dVar.n0() : null, null, e8dVar.n, new cqc() { // from class: x7d
                    @Override // cqc
                    public final void a(Object obj4) {
                        byte b32 = b3;
                        byte b4 = 4;
                        cqc cqcVar22 = cqcVar2;
                        e8d e8dVar2 = e8dVar;
                        String str2 = (String) obj4;
                        e8dVar2.getClass();
                        switch (b32) {
                            case 0:
                                cqcVar22.a(str2);
                                if (!c.P(str2) && str2 == null) {
                                    e8dVar2.fragmentView.postDelayed(new r7d(e8dVar2, b4), 220L);
                                    break;
                                }
                                break;
                            default:
                                cqcVar22.a(str2);
                                if (!c.P(str2) && str2 == null) {
                                    e8dVar2.fragmentView.postDelayed(new r7d(e8dVar2, b4), 220L);
                                    break;
                                }
                                break;
                        }
                    }
                }, new u7d(e8dVar, (byte) 3));
                break;
        }
    }
}
