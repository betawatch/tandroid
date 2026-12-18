// default package

import j$.util.Objects;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class xtd implements ju2, z4g {
    public final /* synthetic */ byte a;

    public static final CharSequence a(Object obj) {
        Objects.requireNonNull(obj);
        return obj instanceof CharSequence ? (CharSequence) obj : obj.toString();
    }

    @Override // ju2
    public final Object x(pp2 pp2Var) {
        switch (this.a) {
            case 0:
                return new eud();
            default:
                return new en2((byte) 0);
        }
    }
}
