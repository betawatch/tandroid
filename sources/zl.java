// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class zl implements gm {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jm b;

    public /* synthetic */ zl(jm jmVar, byte b) {
        this.a = b;
        this.b = jmVar;
    }

    @Override // gm
    public final void a(TLRPC.Document document) {
        byte b = this.a;
        jm jmVar = this.b;
        switch (b) {
            case 0:
                jmVar.e = document;
                jmVar.i(false);
                break;
            default:
                jmVar.e = document;
                jmVar.i(false);
                break;
        }
    }
}
