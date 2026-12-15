// default package

import java.util.Iterator;
import java.util.NoSuchElementException;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class w61 implements Iterator {
    public final /* synthetic */ byte a = 5;
    public int b = 0;
    public final int c;
    public final /* synthetic */ Object d;

    public w61(msd msdVar) {
        this.d = msdVar;
        this.c = msdVar.size();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.a) {
            case 0:
                if (this.b < this.c) {
                }
                break;
            case 1:
                if (this.b < this.c) {
                }
                break;
            case 2:
                if (this.b < this.c) {
                }
                break;
            case 3:
                if (this.b < this.c) {
                }
                break;
            case 4:
                if (this.b < this.c) {
                }
                break;
            default:
                if (this.b < this.c) {
                }
                break;
        }
        return false;
    }

    @Override // java.util.Iterator
    public final Object next() {
        byte b = this.a;
        int i = this.c;
        Object obj = this.d;
        switch (b) {
            case 0:
                int i2 = this.b;
                if (i2 < i) {
                    this.b = i2 + 1;
                    return Byte.valueOf(((z61) obj).m(i2));
                }
                e95.p();
                return null;
            case 1:
                try {
                    int i3 = this.b;
                    this.b = i3 + 1;
                    return Byte.valueOf(((msd) obj).j(i3));
                } catch (IndexOutOfBoundsException e) {
                    throw new NoSuchElementException(e.getMessage());
                }
            case 2:
                int i4 = this.b;
                if (i4 < i) {
                    this.b = i4 + 1;
                    return Byte.valueOf(((gae) obj).i(i4));
                }
                e95.p();
                return null;
            case 3:
                int i5 = this.b;
                if (i5 < i) {
                    this.b = i5 + 1;
                    return Byte.valueOf(((wpe) obj).i(i5));
                }
                e95.p();
                return null;
            case 4:
                int i6 = this.b;
                if (i6 < i) {
                    this.b = i6 + 1;
                    return Byte.valueOf(((yxe) obj).k(i6));
                }
                e95.p();
                return null;
            default:
                int i7 = this.b;
                if (i7 < i) {
                    this.b = i7 + 1;
                    return Byte.valueOf(((dtf) obj).i(i7));
                }
                e95.p();
                return null;
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.a) {
            case 0:
                throw new UnsupportedOperationException();
            case 1:
                throw new UnsupportedOperationException();
            case 2:
                throw new UnsupportedOperationException();
            case 3:
                throw new UnsupportedOperationException();
            case 4:
                throw new UnsupportedOperationException();
            default:
                throw new UnsupportedOperationException();
        }
    }

    public w61(gae gaeVar) {
        this.d = gaeVar;
        this.c = gaeVar.j();
    }

    public w61(wpe wpeVar) {
        this.d = wpeVar;
        this.c = wpeVar.k();
    }

    public w61(dtf dtfVar) {
        this.d = dtfVar;
        this.c = dtfVar.j();
    }

    public w61(yxe yxeVar) {
        this.d = yxeVar;
        this.c = yxeVar.i();
    }

    public w61(z61 z61Var) {
        this.d = z61Var;
        this.c = z61Var.size();
    }
}
