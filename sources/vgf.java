// default package

import j$.util.Objects;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class vgf implements wgf, qs2, tki {
    public final /* synthetic */ byte a;

    public /* synthetic */ vgf(byte b) {
        this.a = b;
    }

    public static final CharSequence a(Object obj) {
        Objects.requireNonNull(obj);
        return obj instanceof CharSequence ? (CharSequence) obj : obj.toString();
    }

    @Override // qs2
    public final Object q0(vn2 vn2Var) {
        switch (this.a) {
            case 1:
                return new aag();
            default:
                return new ll2((byte) 0);
        }
    }

    @Override // wgf
    public final void E0() {
    }

    @Override // wgf
    public final void onFirstFrameRendered() {
    }

    @Override // wgf
    public final void p0() {
    }

    @Override // wgf
    public final void A0(ygf ygfVar) {
    }

    @Override // wgf
    public final void e(ahf ahfVar) {
    }
}
