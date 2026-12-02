// default package

import java.util.concurrent.CopyOnWriteArraySet;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class wx2 implements bae {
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
                Object obj = (bae) this.c;
                if (obj == tk2.f) {
                    obj = rw6.o("<supplier that returned ", String.valueOf(this.b), ">");
                }
                return rw6.o("Suppliers.memoize(", String.valueOf(obj), ")");
            default:
                return super.toString();
        }
    }

    @Override // bae
    public final Object zza() {
        bae baeVar = (bae) this.c;
        tk2 tk2Var = tk2.f;
        if (baeVar != tk2Var) {
            synchronized (this) {
                if (((bae) this.c) != tk2Var) {
                    Object zza = ((bae) this.c).zza();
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
