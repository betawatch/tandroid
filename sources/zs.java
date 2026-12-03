// default package

import java.util.Iterator;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class zs implements Iterator {
    public int a;
    public int b;
    public boolean c;
    public final /* synthetic */ byte d;
    public final /* synthetic */ Object e;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public zs(ct ctVar, byte b) {
        this(ctVar.c);
        this.d = b;
        switch (b) {
            case 1:
                this.e = ctVar;
                this(ctVar.c);
                break;
            default:
                this.e = ctVar;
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
            w95.o();
            return null;
        }
        int i = this.b;
        byte b = this.d;
        Object obj = this.e;
        switch (b) {
            case 0:
                f = ((ct) obj).f(i);
                break;
            case 1:
                f = ((ct) obj).i(i);
                break;
            default:
                f = ((et) obj).b[i];
                break;
        }
        this.b++;
        this.c = true;
        return f;
    }

    @Override // java.util.Iterator
    public final void remove() {
        if (!this.c) {
            knb.g("Call next() before removing an element.");
            return;
        }
        int i = this.b - 1;
        this.b = i;
        byte b = this.d;
        Object obj = this.e;
        switch (b) {
            case 0:
                ((ct) obj).g(i);
                break;
            case 1:
                ((ct) obj).g(i);
                break;
            default:
                ((et) obj).h(i);
                break;
        }
        this.a--;
        this.c = false;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public zs(et etVar) {
        this(etVar.c);
        this.d = (byte) 2;
        this.e = etVar;
    }

    public zs(int i) {
        this.a = i;
    }
}
