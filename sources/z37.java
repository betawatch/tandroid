// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class z37 implements uw4 {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ a37 b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ d47 d;

    public z37(d47 d47Var, a37 a37Var, boolean z) {
        this.d = d47Var;
        this.b = a37Var;
        this.c = z;
    }

    @Override // uw4
    public final void l(Throwable th) {
        switch (this.a) {
            case 0:
                jqd.d("MediaSessionImpl", "Failed calling onPlayRequested", th);
                break;
            default:
                if (th instanceof UnsupportedOperationException) {
                    jqd.g("MediaSessionImpl", "UnsupportedOperationException: Make sure to implement MediaSession.Callback.onPlaybackResumption() if you add a media button receiver to your manifest or if you implement the recent media item contract with your MediaLibraryService.", th);
                } else {
                    jqd.d("MediaSessionImpl", "Failure calling MediaSession.Callback.onPlaybackResumption(): " + th.getMessage(), th);
                }
                d47 d47Var = this.d;
                nmc.L(d47Var.t);
                if (this.c) {
                    d47Var.n(this.b);
                    break;
                }
                break;
        }
    }

    @Override // uw4
    public final void onSuccess(Object obj) {
        byte b = this.a;
        d47 d47Var = this.d;
        boolean z = this.c;
        a37 a37Var = this.b;
        switch (b) {
            case 0:
                if (((Boolean) obj).booleanValue()) {
                    boolean z2 = d47Var.t.m0(16) && d47Var.t.u() != null;
                    boolean z3 = d47Var.t.m0(31) || d47Var.t.m0(20);
                    a37 q = d47Var.q(a37Var);
                    so8 so8Var = new so8();
                    so8Var.a.b(1);
                    to8 b2 = so8Var.b();
                    if (!z2) {
                        if (z3) {
                            d47Var.e.getClass();
                            lu5 b3 = nye.b(new UnsupportedOperationException());
                            b3.b(new vw4(b3, new z37(d47Var, q, z, b2), (byte) 0), new wg2(d47Var, (byte) 3));
                            break;
                        } else {
                            jqd.f("MediaSessionImpl", "Play requested without current MediaItem, but playback resumption prevented by missing available commands");
                        }
                    }
                    nmc.L(d47Var.t);
                    if (z) {
                        d47Var.n(q);
                        break;
                    }
                }
                break;
            default:
                w4f.b(d47Var.t, (b37) obj);
                nmc.L(d47Var.t);
                if (z) {
                    d47Var.n(a37Var);
                    break;
                }
                break;
        }
    }

    public z37(d47 d47Var, a37 a37Var, boolean z, to8 to8Var) {
        this.d = d47Var;
        this.b = a37Var;
        this.c = z;
    }
}
