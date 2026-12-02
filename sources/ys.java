// default package

import java.util.Iterator;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class ys implements Iterator {
    public int a;
    public int b;
    public boolean c;
    public final /* synthetic */ byte d;
    public final /* synthetic */ Object e;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ys(bt btVar, byte b) {
        this(btVar.c);
        this.d = b;
        switch (b) {
            case 1:
                this.e = btVar;
                this(btVar.c);
                break;
            default:
                this.e = btVar;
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
            v95.m();
            return null;
        }
        int i = this.b;
        byte b = this.d;
        Object obj = this.e;
        switch (b) {
            case 0:
                f = ((bt) obj).f(i);
                break;
            case 1:
                f = ((bt) obj).i(i);
                break;
            default:
                f = ((dt) obj).b[i];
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
                ((bt) obj).g(i);
                break;
            case 1:
                ((bt) obj).g(i);
                break;
            default:
                ((dt) obj).h(i);
                break;
        }
        this.a--;
        this.c = false;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ys(dt dtVar) {
        this(dtVar.c);
        this.d = (byte) 2;
        this.e = dtVar;
    }

    public ys(int i) {
        this.a = i;
    }
}
