// default package

import j$.util.Objects;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class wof implements xof, eq2, xri {
    public final /* synthetic */ byte a;

    public /* synthetic */ wof(byte b) {
        this.a = b;
    }

    public static final CharSequence a(Object obj) {
        Objects.requireNonNull(obj);
        return obj instanceof CharSequence ? (CharSequence) obj : obj.toString();
    }

    @Override // eq2
    public final Object G(ll2 ll2Var) {
        switch (this.a) {
            case 1:
                return new khg();
            default:
                return new cj2((byte) 0);
        }
    }

    @Override // xof
    public final void I() {
    }

    @Override // xof
    public final void U() {
    }

    @Override // xof
    public final void onFirstFrameRendered() {
    }

    @Override // xof
    public final void T(zof zofVar) {
    }

    @Override // xof
    public final void h(bpf bpfVar) {
    }
}
