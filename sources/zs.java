// default package

import java.util.Iterator;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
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
            ea5.o();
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
            xob.c("Call next() before removing an element.");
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
