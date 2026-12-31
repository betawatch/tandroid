// default package

import java.util.function.ToDoubleFunction;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class zu7 implements ToDoubleFunction {
    public final /* synthetic */ byte a;

    public /* synthetic */ zu7(byte b) {
        this.a = b;
    }

    @Override // java.util.function.ToDoubleFunction
    public final double applyAsDouble(Object obj) {
        switch (this.a) {
            case 0:
                return ((v1d) obj).rating;
            case 1:
                return ((v1d) obj).rating;
            case 2:
                return ((v1d) obj).rating;
            case 3:
                return iua.V0((twc) obj);
            case 4:
                return iua.V0((zwc) obj);
            case 5:
                return iua.V0((vwc) obj);
            default:
                return ((wof) obj).a;
        }
    }
}
