// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class vcd extends hed {
    public final /* synthetic */ byte h;
    public final /* synthetic */ Object n;

    public /* synthetic */ vcd(Object obj, byte b) {
        this.h = b;
        this.n = obj;
    }

    @Override // hed
    public final void b() {
        switch (this.h) {
            case 0:
                wcd wcdVar = (wcd) ((lga) this.n).b;
                wcdVar.b.b("unlinkToDeath", new Object[0]);
                wcdVar.n.asBinder().unlinkToDeath(wcdVar.k, 0);
                wcdVar.n = null;
                wcdVar.g = false;
                return;
            default:
                synchronized (((wcd) this.n).f) {
                    if (((wcd) this.n).l.get() > 0 && ((wcd) this.n).l.decrementAndGet() > 0) {
                        ((wcd) this.n).b.b("Leaving the connection open for other ongoing calls.", new Object[0]);
                        return;
                    }
                    wcd wcdVar2 = (wcd) this.n;
                    if (wcdVar2.n != null) {
                        wcdVar2.b.b("Unbind from service.", new Object[0]);
                        wcd wcdVar3 = (wcd) this.n;
                        wcdVar3.a.unbindService(wcdVar3.m);
                        wcdVar2 = (wcd) this.n;
                        wcdVar2.g = false;
                        wcdVar2.n = null;
                        wcdVar2.m = null;
                    }
                    wcdVar2.e();
                    return;
                }
        }
    }
}
