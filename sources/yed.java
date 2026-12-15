// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class yed extends kgd {
    public final /* synthetic */ byte h;
    public final /* synthetic */ Object n;

    public /* synthetic */ yed(Object obj, byte b) {
        this.h = b;
        this.n = obj;
    }

    @Override // kgd
    public final void b() {
        switch (this.h) {
            case 0:
                zed zedVar = (zed) ((xha) this.n).b;
                zedVar.b.b("unlinkToDeath", new Object[0]);
                zedVar.n.asBinder().unlinkToDeath(zedVar.k, 0);
                zedVar.n = null;
                zedVar.g = false;
                return;
            default:
                synchronized (((zed) this.n).f) {
                    if (((zed) this.n).l.get() > 0 && ((zed) this.n).l.decrementAndGet() > 0) {
                        ((zed) this.n).b.b("Leaving the connection open for other ongoing calls.", new Object[0]);
                        return;
                    }
                    zed zedVar2 = (zed) this.n;
                    if (zedVar2.n != null) {
                        zedVar2.b.b("Unbind from service.", new Object[0]);
                        zed zedVar3 = (zed) this.n;
                        zedVar3.a.unbindService(zedVar3.m);
                        zedVar2 = (zed) this.n;
                        zedVar2.g = false;
                        zedVar2.n = null;
                        zedVar2.m = null;
                    }
                    zedVar2.e();
                    return;
                }
        }
    }
}
