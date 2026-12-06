// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final /* synthetic */ class xe4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ df4 b;
    public final /* synthetic */ TLRPC.Document c;
    public final /* synthetic */ boolean d;

    public /* synthetic */ xe4(df4 df4Var, TLRPC.Document document, boolean z, byte b) {
        this.a = b;
        this.b = df4Var;
        this.c = document;
        this.d = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        boolean z = this.d;
        TLRPC.Document document = this.c;
        df4 df4Var = this.b;
        switch (b) {
            case 0:
                df4Var.f0(document, z);
                break;
            default:
                df4Var.c0(document, z);
                break;
        }
    }
}
