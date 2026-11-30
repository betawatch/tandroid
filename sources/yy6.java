// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class yy6 implements tt4 {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ by6 b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ cz6 d;

    public yy6(cz6 cz6Var, by6 by6Var, boolean z) {
        this.d = cz6Var;
        this.b = by6Var;
        this.c = z;
    }

    @Override // tt4
    public final void k(Throwable th) {
        switch (this.a) {
            case 0:
                bid.d("MediaSessionImpl", "Failed calling onPlayRequested", th);
                break;
            default:
                if (th instanceof UnsupportedOperationException) {
                    bid.g("MediaSessionImpl", "UnsupportedOperationException: Make sure to implement MediaSession.Callback.onPlaybackResumption() if you add a media button receiver to your manifest or if you implement the recent media item contract with your MediaLibraryService.", th);
                } else {
                    bid.d("MediaSessionImpl", "Failure calling MediaSession.Callback.onPlaybackResumption(): " + th.getMessage(), th);
                }
                cz6 cz6Var = this.d;
                xec.L(cz6Var.t);
                if (this.c) {
                    cz6Var.n(this.b);
                    break;
                }
                break;
        }
    }

    @Override // tt4
    public final void onSuccess(Object obj) {
        byte b = this.a;
        cz6 cz6Var = this.d;
        boolean z = this.c;
        by6 by6Var = this.b;
        switch (b) {
            case 0:
                if (((Boolean) obj).booleanValue()) {
                    boolean z2 = cz6Var.t.m0(16) && cz6Var.t.u() != null;
                    boolean z3 = cz6Var.t.m0(31) || cz6Var.t.m0(20);
                    by6 q = cz6Var.q(by6Var);
                    ai8 ai8Var = new ai8();
                    ai8Var.a.b(1);
                    bi8 b2 = ai8Var.b();
                    if (!z2) {
                        if (z3) {
                            cz6Var.e.getClass();
                            bp5 b3 = cqe.b(new UnsupportedOperationException());
                            b3.b(new ut4(b3, new yy6(cz6Var, q, z, b2), (byte) 0), new ye2(cz6Var, (byte) 3));
                            break;
                        } else {
                            bid.f("MediaSessionImpl", "Play requested without current MediaItem, but playback resumption prevented by missing available commands");
                        }
                    }
                    xec.L(cz6Var.t);
                    if (z) {
                        cz6Var.n(q);
                        break;
                    }
                }
                break;
            default:
                lwe.b(cz6Var.t, (cy6) obj);
                xec.L(cz6Var.t);
                if (z) {
                    cz6Var.n(by6Var);
                    break;
                }
                break;
        }
    }

    public yy6(cz6 cz6Var, by6 by6Var, boolean z, bi8 bi8Var) {
        this.d = cz6Var;
        this.b = by6Var;
        this.c = z;
    }
}
