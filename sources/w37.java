// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class w37 implements sw4 {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ x27 b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ a47 d;

    public w37(a47 a47Var, x27 x27Var, boolean z) {
        this.d = a47Var;
        this.b = x27Var;
        this.c = z;
    }

    @Override // sw4
    public final void k(Throwable th) {
        switch (this.a) {
            case 0:
                zpd.d("MediaSessionImpl", "Failed calling onPlayRequested", th);
                break;
            default:
                if (th instanceof UnsupportedOperationException) {
                    zpd.g("MediaSessionImpl", "UnsupportedOperationException: Make sure to implement MediaSession.Callback.onPlaybackResumption() if you add a media button receiver to your manifest or if you implement the recent media item contract with your MediaLibraryService.", th);
                } else {
                    zpd.d("MediaSessionImpl", "Failure calling MediaSession.Callback.onPlaybackResumption(): " + th.getMessage(), th);
                }
                a47 a47Var = this.d;
                gmc.L(a47Var.t);
                if (this.c) {
                    a47Var.n(this.b);
                    break;
                }
                break;
        }
    }

    @Override // sw4
    public final void onSuccess(Object obj) {
        byte b = this.a;
        a47 a47Var = this.d;
        boolean z = this.c;
        x27 x27Var = this.b;
        switch (b) {
            case 0:
                if (((Boolean) obj).booleanValue()) {
                    boolean z2 = a47Var.t.m0(16) && a47Var.t.u() != null;
                    boolean z3 = a47Var.t.m0(31) || a47Var.t.m0(20);
                    x27 q = a47Var.q(x27Var);
                    po8 po8Var = new po8();
                    po8Var.a.b(1);
                    qo8 b2 = po8Var.b();
                    if (!z2) {
                        if (z3) {
                            a47Var.e.getClass();
                            ju5 b3 = dye.b(new UnsupportedOperationException());
                            b3.b(new tw4(b3, new w37(a47Var, q, z, b2), (byte) 0), new wg2(a47Var, (byte) 3));
                            break;
                        } else {
                            zpd.f("MediaSessionImpl", "Play requested without current MediaItem, but playback resumption prevented by missing available commands");
                        }
                    }
                    gmc.L(a47Var.t);
                    if (z) {
                        a47Var.n(q);
                        break;
                    }
                }
                break;
            default:
                m4f.b(a47Var.t, (y27) obj);
                gmc.L(a47Var.t);
                if (z) {
                    a47Var.n(x27Var);
                    break;
                }
                break;
        }
    }

    public w37(a47 a47Var, x27 x27Var, boolean z, qo8 qo8Var) {
        this.d = a47Var;
        this.b = x27Var;
        this.c = z;
    }
}
