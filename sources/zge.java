// default package

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class zge implements xv7 {
    public static final zge a = new zge();
    public static final ld4 b = new ld4("imageFormat", a10.n(zzb.q(tvd.class, new lud(1))));
    public static final ld4 c = new ld4("originalImageSize", a10.n(zzb.q(tvd.class, new lud(2))));
    public static final ld4 d = new ld4("compressedImageSize", a10.n(zzb.q(tvd.class, new lud(3))));
    public static final ld4 e = new ld4("isOdmlImage", a10.n(zzb.q(tvd.class, new lud(4))));

    @Override // p54
    public final void a(Object obj, Object obj2) {
        a2f a2fVar = (a2f) obj;
        yv7 yv7Var = (yv7) obj2;
        yv7Var.a(b, a2fVar.a);
        yv7Var.a(c, a2fVar.b);
        yv7Var.a(d, null);
        yv7Var.a(e, null);
    }
}
