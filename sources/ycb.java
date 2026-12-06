// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final /* synthetic */ class ycb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vdb b;

    public /* synthetic */ ycb(vdb vdbVar, byte b) {
        this.a = b;
        this.b = vdbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        vdb vdbVar = this.b;
        switch (b) {
            case 0:
                vdbVar.s = true;
                vdbVar.l.edit().putBoolean("read_loaded", true).apply();
                break;
            case 1:
            default:
                vdbVar.R = false;
                vdbVar.S = null;
                break;
        }
    }
}
