// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class z37 implements yx4 {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ c37 b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ d47 d;

    public z37(d47 d47Var, c37 c37Var, boolean z) {
        this.d = d47Var;
        this.b = c37Var;
        this.c = z;
    }

    @Override // yx4
    public final void h(Throwable th) {
        switch (this.a) {
            case 0:
                cdg.e("MediaSessionImpl", "Failed calling onPlayRequested", th);
                break;
            default:
                if (th instanceof UnsupportedOperationException) {
                    cdg.h("MediaSessionImpl", "UnsupportedOperationException: Make sure to implement MediaSession.Callback.onPlaybackResumption() if you add a media button receiver to your manifest or if you implement the recent media item contract with your MediaLibraryService.", th);
                } else {
                    cdg.e("MediaSessionImpl", "Failure calling MediaSession.Callback.onPlaybackResumption(): " + th.getMessage(), th);
                }
                d47 d47Var = this.d;
                t7f.N(d47Var.t);
                if (this.c) {
                    d47Var.n(this.b);
                    break;
                }
                break;
        }
    }

    @Override // yx4
    public final void onSuccess(Object obj) {
        byte b = this.a;
        d47 d47Var = this.d;
        boolean z = this.c;
        c37 c37Var = this.b;
        switch (b) {
            case 0:
                if (((Boolean) obj).booleanValue()) {
                    boolean z2 = d47Var.t.m0(16) && d47Var.t.u() != null;
                    boolean z3 = d47Var.t.m0(31) || d47Var.t.m0(20);
                    c37 q = d47Var.q(c37Var);
                    ko8 ko8Var = new ko8();
                    ko8Var.a.c(1);
                    lo8 b2 = ko8Var.b();
                    if (!z2) {
                        if (z3) {
                            d47Var.e.getClass();
                            ru5 b3 = bmh.b(new UnsupportedOperationException());
                            b3.b(new zx4(b3, new z37(d47Var, q, z, b2), (byte) 0), new ig2(d47Var, (byte) 2));
                            break;
                        } else {
                            cdg.g("MediaSessionImpl", "Play requested without current MediaItem, but playback resumption prevented by missing available commands");
                        }
                    }
                    t7f.N(d47Var.t);
                    if (z) {
                        d47Var.n(q);
                        break;
                    }
                }
                break;
            default:
                dsh.b(d47Var.t, (d37) obj);
                t7f.N(d47Var.t);
                if (z) {
                    d47Var.n(c37Var);
                    break;
                }
                break;
        }
    }

    public z37(d47 d47Var, c37 c37Var, boolean z, lo8 lo8Var) {
        this.d = d47Var;
        this.b = c37Var;
        this.c = z;
    }
}
