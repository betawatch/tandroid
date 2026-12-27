// default package

import java.util.Iterator;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class z2a implements Iterator {
    public byte a;
    public Object b;
    public int c;
    public int d;
    public final /* synthetic */ a3a e;

    public z2a(a3a a3aVar) {
        this.e = a3aVar;
        this.c = a3aVar.d;
        this.d = a3aVar.c;
    }

    public final boolean a() {
        this.a = (byte) 3;
        int i = this.c;
        if (i == 0) {
            this.a = (byte) 2;
            return false;
        }
        a3a a3aVar = this.e;
        Object[] objArr = a3aVar.a;
        int i2 = this.d;
        this.b = objArr[i2];
        this.a = (byte) 1;
        this.d = (i2 + 1) % a3aVar.b;
        this.c = i - 1;
        return true;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        byte b = this.a;
        if (b == 0) {
            return a();
        }
        if (b == 1) {
            return true;
        }
        if (b == 2) {
            return false;
        }
        no6.j("hasNext called when the iterator is in the FAILED state.");
        return false;
    }

    @Override // java.util.Iterator
    public final Object next() {
        byte b = this.a;
        if (b == 1) {
            this.a = (byte) 0;
            return this.b;
        }
        if (b == 2 || !a()) {
            we5.n();
            return null;
        }
        this.a = (byte) 0;
        return this.b;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
