// default package

import j$.util.Objects;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class zcf implements adf, ps2, zgi {
    public final /* synthetic */ byte a;

    public /* synthetic */ zcf(byte b) {
        this.a = b;
    }

    public static final CharSequence a(Object obj) {
        Objects.requireNonNull(obj);
        return obj instanceof CharSequence ? (CharSequence) obj : obj.toString();
    }

    @Override // ps2
    public final Object r0(un2 un2Var) {
        switch (this.a) {
            case 1:
                return new g6g();
            default:
                return new kl2((byte) 0);
        }
    }

    @Override // adf
    public final void A0() {
    }

    @Override // adf
    public final void onFirstFrameRendered() {
    }

    @Override // adf
    public final void p0() {
    }

    @Override // adf
    public final void e(edf edfVar) {
    }

    @Override // adf
    public final void u0(cdf cdfVar) {
    }
}
