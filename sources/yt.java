// default package

import java.util.Iterator;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class yt implements Iterator {
    public int a;
    public int b;
    public boolean c;
    public final /* synthetic */ byte d;
    public final /* synthetic */ Object e;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public yt(bu buVar, byte b) {
        this(buVar.c);
        this.d = b;
        switch (b) {
            case 1:
                this.e = buVar;
                this(buVar.c);
                break;
            default:
                this.e = buVar;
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
            ua5.n();
            return null;
        }
        int i = this.b;
        byte b = this.d;
        Object obj = this.e;
        switch (b) {
            case 0:
                f = ((bu) obj).f(i);
                break;
            case 1:
                f = ((bu) obj).i(i);
                break;
            default:
                f = ((du) obj).b[i];
                break;
        }
        this.b++;
        this.c = true;
        return f;
    }

    @Override // java.util.Iterator
    public final void remove() {
        if (!this.c) {
            vce.b("Call next() before removing an element.");
            return;
        }
        int i = this.b - 1;
        this.b = i;
        byte b = this.d;
        Object obj = this.e;
        switch (b) {
            case 0:
                ((bu) obj).g(i);
                break;
            case 1:
                ((bu) obj).g(i);
                break;
            default:
                ((du) obj).c(i);
                break;
        }
        this.a--;
        this.c = false;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public yt(du duVar) {
        this(duVar.c);
        this.d = (byte) 2;
        this.e = duVar;
    }

    public yt(int i) {
        this.a = i;
    }
}
