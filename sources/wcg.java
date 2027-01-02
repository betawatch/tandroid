// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class wcg extends ieg {
    public final /* synthetic */ byte h;
    public final /* synthetic */ Object n;

    public /* synthetic */ wcg(Object obj, byte b) {
        this.h = b;
        this.n = obj;
    }

    @Override // ieg
    public final void b() {
        switch (this.h) {
            case 0:
                xcg xcgVar = (xcg) ((c8a) this.n).b;
                xcgVar.b.b("unlinkToDeath", new Object[0]);
                xcgVar.n.asBinder().unlinkToDeath(xcgVar.k, 0);
                xcgVar.n = null;
                xcgVar.g = false;
                return;
            default:
                synchronized (((xcg) this.n).f) {
                    if (((xcg) this.n).l.get() > 0 && ((xcg) this.n).l.decrementAndGet() > 0) {
                        ((xcg) this.n).b.b("Leaving the connection open for other ongoing calls.", new Object[0]);
                        return;
                    }
                    xcg xcgVar2 = (xcg) this.n;
                    if (xcgVar2.n != null) {
                        xcgVar2.b.b("Unbind from service.", new Object[0]);
                        xcg xcgVar3 = (xcg) this.n;
                        xcgVar3.a.unbindService(xcgVar3.m);
                        xcgVar2 = (xcg) this.n;
                        xcgVar2.g = false;
                        xcgVar2.n = null;
                        xcgVar2.m = null;
                    }
                    xcgVar2.e();
                    return;
                }
        }
    }
}
