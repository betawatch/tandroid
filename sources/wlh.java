// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class wlh extends g4h {
    private static final wlh zzb;

    static {
        wlh wlhVar = new wlh();
        zzb = wlhVar;
        g4h.k(wlh.class, wlhVar);
    }

    public static wlh n() {
        return zzb;
    }

    @Override // g4h
    public final Object d(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new wch(zzb, "\u0004\u0000", null);
        }
        if (i2 == 3) {
            return new wlh();
        }
        if (i2 == 4) {
            return new hrg(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }
}
