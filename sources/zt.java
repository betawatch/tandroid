// default package

import java.util.Iterator;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class zt implements Iterator {
    public int a;
    public int b;
    public boolean c;
    public final /* synthetic */ byte d;
    public final /* synthetic */ Object e;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public zt(cu cuVar, byte b) {
        this(cuVar.c);
        this.d = b;
        switch (b) {
            case 1:
                this.e = cuVar;
                this(cuVar.c);
                break;
            default:
                this.e = cuVar;
                break;
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.b < this.a;
    }

    @Override // java.util.Iterator
    public final Object next() {
        Object f;
        if (!hasNext()) {
            c85.o();
            return null;
        }
        int i = this.b;
        byte b = this.d;
        Object obj = this.e;
        switch (b) {
            case 0:
                f = ((cu) obj).f(i);
                break;
            case 1:
                f = ((cu) obj).i(i);
                break;
            default:
                f = ((eu) obj).b[i];
                break;
        }
        this.b++;
        this.c = true;
        return f;
    }

    @Override // java.util.Iterator
    public final void remove() {
        if (!this.c) {
            une.b("Call next() before removing an element.");
            return;
        }
        int i = this.b - 1;
        this.b = i;
        byte b = this.d;
        Object obj = this.e;
        switch (b) {
            case 0:
                ((cu) obj).g(i);
                break;
            case 1:
                ((cu) obj).g(i);
                break;
            default:
                ((eu) obj).c(i);
                break;
        }
        this.a--;
        this.c = false;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public zt(eu euVar) {
        this(euVar.c);
        this.d = (byte) 2;
        this.e = euVar;
    }

    public zt(int i) {
        this.a = i;
    }
}
