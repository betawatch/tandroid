// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class y72 implements f62, td, ek7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mkc b;

    public /* synthetic */ y72(mkc mkcVar, byte b) {
        this.a = b;
        this.b = mkcVar;
    }

    @Override // ek7
    public final void a(String str) {
        this.b.a(str);
    }

    @Override // f62
    public final void b(TLRPC.MessageMedia messageMedia, int i, boolean z, int i2, long j) {
        this.b.a(new ao8(messageMedia));
    }

    @Override // td
    public final void r(wd wdVar, int i) {
        byte b = this.a;
        mkc mkcVar = this.b;
        switch (b) {
            case 1:
                if (mkcVar != null) {
                    mkcVar.a(Boolean.FALSE);
                    break;
                }
                break;
            default:
                mkcVar.a(wdVar.j(i, true, true));
                break;
        }
    }
}
