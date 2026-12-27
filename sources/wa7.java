// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class wa7 implements y15 {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ z97 b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ ab7 d;

    public wa7(ab7 ab7Var, z97 z97Var, boolean z) {
        this.d = ab7Var;
        this.b = z97Var;
        this.c = z;
    }

    @Override // y15
    public final void g(Throwable th) {
        switch (this.a) {
            case 0:
                rmf.e("MediaSessionImpl", "Failed calling onPlayRequested", th);
                break;
            default:
                if (th instanceof UnsupportedOperationException) {
                    rmf.h("MediaSessionImpl", "UnsupportedOperationException: Make sure to implement MediaSession.Callback.onPlaybackResumption() if you add a media button receiver to your manifest or if you implement the recent media item contract with your MediaLibraryService.", th);
                } else {
                    rmf.e("MediaSessionImpl", "Failure calling MediaSession.Callback.onPlaybackResumption(): " + th.getMessage(), th);
                }
                ab7 ab7Var = this.d;
                ghe.N(ab7Var.t);
                if (this.c) {
                    ab7Var.n(this.b);
                    break;
                }
                break;
        }
    }

    @Override // y15
    public final void onSuccess(Object obj) {
        byte b = this.a;
        ab7 ab7Var = this.d;
        boolean z = this.c;
        z97 z97Var = this.b;
        switch (b) {
            case 0:
                if (((Boolean) obj).booleanValue()) {
                    boolean z2 = ab7Var.t.m0(16) && ab7Var.t.u() != null;
                    boolean z3 = ab7Var.t.m0(31) || ab7Var.t.m0(20);
                    z97 q = ab7Var.q(z97Var);
                    uw8 uw8Var = new uw8();
                    uw8Var.a.b(1);
                    vw8 b2 = uw8Var.b();
                    if (!z2) {
                        if (z3) {
                            ab7Var.e.getClass();
                            h06 b3 = kvg.b(new UnsupportedOperationException());
                            b3.b(new z15(b3, new wa7(ab7Var, q, z, b2), (byte) 0), new ui2(ab7Var, (byte) 2));
                            break;
                        } else {
                            rmf.g("MediaSessionImpl", "Play requested without current MediaItem, but playback resumption prevented by missing available commands");
                        }
                    }
                    ghe.N(ab7Var.t);
                    if (z) {
                        ab7Var.n(q);
                        break;
                    }
                }
                break;
            default:
                l1h.b(ab7Var.t, (aa7) obj);
                ghe.N(ab7Var.t);
                if (z) {
                    ab7Var.n(z97Var);
                    break;
                }
                break;
        }
    }

    public wa7(ab7 ab7Var, z97 z97Var, boolean z, vw8 vw8Var) {
        this.d = ab7Var;
        this.b = z97Var;
        this.c = z;
    }
}
