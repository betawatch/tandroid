// default package

import j$.util.Objects;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class yof implements zof, ar2, esi {
    public final /* synthetic */ byte a;

    public /* synthetic */ yof(byte b) {
        this.a = b;
    }

    public static final CharSequence a(Object obj) {
        Objects.requireNonNull(obj);
        return obj instanceof CharSequence ? (CharSequence) obj : obj.toString();
    }

    @Override // ar2
    public final Object p0(hm2 hm2Var) {
        switch (this.a) {
            case 1:
                return new phg();
            default:
                return new yj2((byte) 0);
        }
    }

    @Override // zof
    public final void O0() {
    }

    @Override // zof
    public final void k1() {
    }

    @Override // zof
    public final void onFirstFrameRendered() {
    }

    @Override // zof
    public final void b1(bpf bpfVar) {
    }

    @Override // zof
    public final void e(dpf dpfVar) {
    }
}
