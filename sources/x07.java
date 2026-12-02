// default package

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class x07 implements uu4 {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ a07 b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ b17 d;

    public x07(b17 b17Var, a07 a07Var, boolean z) {
        this.d = b17Var;
        this.b = a07Var;
        this.c = z;
    }

    @Override // uu4
    public final void j(Throwable th) {
        switch (this.a) {
            case 0:
                bld.d("MediaSessionImpl", "Failed calling onPlayRequested", th);
                break;
            default:
                if (th instanceof UnsupportedOperationException) {
                    bld.g("MediaSessionImpl", "UnsupportedOperationException: Make sure to implement MediaSession.Callback.onPlaybackResumption() if you add a media button receiver to your manifest or if you implement the recent media item contract with your MediaLibraryService.", th);
                } else {
                    bld.d("MediaSessionImpl", "Failure calling MediaSession.Callback.onPlaybackResumption(): " + th.getMessage(), th);
                }
                b17 b17Var = this.d;
                mhc.L(b17Var.t);
                if (this.c) {
                    b17Var.n(this.b);
                    break;
                }
                break;
        }
    }

    @Override // uu4
    public final void onSuccess(Object obj) {
        byte b = this.a;
        b17 b17Var = this.d;
        boolean z = this.c;
        a07 a07Var = this.b;
        switch (b) {
            case 0:
                if (((Boolean) obj).booleanValue()) {
                    boolean z2 = b17Var.t.m0(16) && b17Var.t.u() != null;
                    boolean z3 = b17Var.t.m0(31) || b17Var.t.m0(20);
                    a07 q = b17Var.q(a07Var);
                    ok8 ok8Var = new ok8();
                    ok8Var.a.b(1);
                    pk8 b2 = ok8Var.b();
                    if (!z2) {
                        if (z3) {
                            b17Var.e.getClass();
                            br5 b3 = fte.b(new UnsupportedOperationException());
                            b3.b(new vu4(b3, new x07(b17Var, q, z, b2), (byte) 0), new sf2(b17Var, (byte) 3));
                            break;
                        } else {
                            bld.f("MediaSessionImpl", "Play requested without current MediaItem, but playback resumption prevented by missing available commands");
                        }
                    }
                    mhc.L(b17Var.t);
                    if (z) {
                        b17Var.n(q);
                        break;
                    }
                }
                break;
            default:
                mze.b(b17Var.t, (b07) obj);
                mhc.L(b17Var.t);
                if (z) {
                    b17Var.n(a07Var);
                    break;
                }
                break;
        }
    }

    public x07(b17 b17Var, a07 a07Var, boolean z, pk8 pk8Var) {
        this.d = b17Var;
        this.b = a07Var;
        this.c = z;
    }
}
