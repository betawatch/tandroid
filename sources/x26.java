// default package

import java.io.Serializable;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public abstract class x26 implements kv4, Serializable {
    public final byte a;

    /* JADX WARN: Multi-variable type inference failed */
    public x26(int i) {
        this.a = i;
    }

    @Override // kv4
    public final int getArity() {
        return this.a;
    }

    public final String toString() {
        ce9.a.getClass();
        return de9.a(this);
    }
}
