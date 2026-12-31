// default package

import java.util.Map;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class x10 implements xo8 {
    public final /* synthetic */ byte a;

    public /* synthetic */ x10(byte b) {
        this.a = b;
    }

    @Override // xo8
    public final boolean apply(Object obj) {
        switch (this.a) {
            case 0:
                return !((y10) obj).a.m;
            case 1:
                return ((Map.Entry) obj).getKey() != null;
            case 2:
                return ((String) obj) != null;
            case 3:
                return ((d94) obj).b != null;
            case 4:
                return ((d94) obj).c != null;
            case 5:
                hv5 hv5Var = (hv5) obj;
                return hv5Var.b.equals("com.apple.iTunes") && hv5Var.c.equals("iTunSMPB");
            case 6:
                return m1i.a(((uw3) obj).a, new x10((byte) 9));
            case 7:
                return m1i.a(((uw3) obj).a, new x10((byte) 8));
            case 8:
                return !((tw3) obj).f.b.isEmpty();
            default:
                return !((tw3) obj).f.a.isEmpty();
        }
    }
}
