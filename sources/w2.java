// default package

import java.util.Iterator;
import java.util.NoSuchElementException;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public class w2 implements Iterator {
    public final /* synthetic */ byte a;
    public int b;
    public final Object c;

    public w2(Object[] objArr) {
        this.a = (byte) 1;
        objArr.getClass();
        this.c = objArr;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 0:
                if (this.b < ((z2) obj).h()) {
                    break;
                }
                break;
            case 1:
                if (this.b < ((Object[]) obj).length) {
                    break;
                }
                break;
            default:
                if (this.b < ((ez) obj).a) {
                    break;
                }
                break;
        }
        return true;
    }

    @Override // java.util.Iterator
    public final Object next() {
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 0:
                if (!hasNext()) {
                    u95.m();
                    return null;
                }
                int i = this.b;
                this.b = i + 1;
                return ((z2) obj).get(i);
            case 1:
                try {
                    int i2 = this.b;
                    this.b = i2 + 1;
                    return ((Object[]) obj)[i2];
                } catch (ArrayIndexOutOfBoundsException e) {
                    this.b--;
                    throw new NoSuchElementException(e.getMessage());
                }
            default:
                ez ezVar = (ez) obj;
                String[] strArr = ezVar.c;
                int i3 = this.b;
                String str = strArr[i3];
                String str2 = ezVar.b[i3];
                if (str == null) {
                    str = "";
                }
                dz dzVar = new dz();
                if (str2 == null) {
                    nf6.i("Object must not be null");
                    return null;
                }
                dzVar.a = str2.trim();
                if (str2.length() == 0) {
                    nf6.i("String must not be empty");
                    return null;
                }
                dzVar.b = str;
                dzVar.c = ezVar;
                this.b++;
                return dzVar;
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.a) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            case 1:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                ez ezVar = (ez) this.c;
                int i = this.b;
                int i2 = i - 1;
                this.b = i2;
                int i3 = ezVar.a;
                if (i2 >= i3) {
                    nf6.i("Must be false");
                    return;
                }
                int i4 = (i3 - i2) - 1;
                if (i4 > 0) {
                    String[] strArr = ezVar.b;
                    System.arraycopy(strArr, i, strArr, i2, i4);
                    String[] strArr2 = ezVar.c;
                    System.arraycopy(strArr2, i, strArr2, i2, i4);
                }
                int i5 = ezVar.a - 1;
                ezVar.a = i5;
                ezVar.b[i5] = null;
                ezVar.c[i5] = null;
                return;
        }
    }

    public w2(z2 z2Var) {
        this.a = (byte) 0;
        this.c = z2Var;
    }

    public w2(ez ezVar) {
        this.a = (byte) 2;
        this.c = ezVar;
        this.b = 0;
    }
}
