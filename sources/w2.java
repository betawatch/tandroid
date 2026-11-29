// default package

import java.util.Iterator;
import java.util.NoSuchElementException;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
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
                if (this.b < ((fz) obj).a) {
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
                    no5.n();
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
                fz fzVar = (fz) obj;
                String[] strArr = fzVar.c;
                int i3 = this.b;
                String str = strArr[i3];
                String str2 = fzVar.b[i3];
                if (str == null) {
                    str = "";
                }
                ez ezVar = new ez();
                if (str2 == null) {
                    no5.i("Object must not be null");
                    return null;
                }
                ezVar.a = str2.trim();
                if (str2.length() == 0) {
                    no5.i("String must not be empty");
                    return null;
                }
                ezVar.b = str;
                ezVar.c = fzVar;
                this.b++;
                return ezVar;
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
                fz fzVar = (fz) this.c;
                int i = this.b;
                int i2 = i - 1;
                this.b = i2;
                int i3 = fzVar.a;
                if (i2 >= i3) {
                    no5.i("Must be false");
                    return;
                }
                int i4 = (i3 - i2) - 1;
                if (i4 > 0) {
                    String[] strArr = fzVar.b;
                    System.arraycopy(strArr, i, strArr, i2, i4);
                    String[] strArr2 = fzVar.c;
                    System.arraycopy(strArr2, i, strArr2, i2, i4);
                }
                int i5 = fzVar.a - 1;
                fzVar.a = i5;
                fzVar.b[i5] = null;
                fzVar.c[i5] = null;
                return;
        }
    }

    public w2(z2 z2Var) {
        this.a = (byte) 0;
        this.c = z2Var;
    }

    public w2(fz fzVar) {
        this.a = (byte) 2;
        this.c = fzVar;
        this.b = 0;
    }
}
