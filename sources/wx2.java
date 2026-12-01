// default package

import java.util.concurrent.CopyOnWriteArraySet;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class wx2 implements aae {
    public final /* synthetic */ byte a;
    public Object b;
    public volatile Object c;

    public wx2() {
        this.a = (byte) 0;
        this.b = new CopyOnWriteArraySet();
    }

    public final String toString() {
        switch (this.a) {
            case 2:
                Object obj = (aae) this.c;
                if (obj == tk2.f) {
                    obj = sw6.o("<supplier that returned ", String.valueOf(this.b), ">");
                }
                return sw6.o("Suppliers.memoize(", String.valueOf(obj), ")");
            default:
                return super.toString();
        }
    }

    @Override // aae
    public final Object zza() {
        aae aaeVar = (aae) this.c;
        tk2 tk2Var = tk2.f;
        if (aaeVar != tk2Var) {
            synchronized (this) {
                if (((aae) this.c) != tk2Var) {
                    Object zza = ((aae) this.c).zza();
                    this.b = zza;
                    this.c = tk2Var;
                    return zza;
                }
            }
        }
        return this.b;
    }

    public /* synthetic */ wx2(byte b) {
        this.a = b;
    }
}
