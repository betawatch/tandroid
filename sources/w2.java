// default package

import java.util.Iterator;
import java.util.NoSuchElementException;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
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
                if (this.b < ((oz) obj).a) {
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
                    pb5.n();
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
                oz ozVar = (oz) obj;
                String[] strArr = ozVar.c;
                int i3 = this.b;
                String str = strArr[i3];
                String str2 = ozVar.b[i3];
                if (str == null) {
                    str = "";
                }
                nz nzVar = new nz();
                if (str2 == null) {
                    ih6.i("Object must not be null");
                    return null;
                }
                nzVar.a = str2.trim();
                if (str2.length() == 0) {
                    ih6.i("String must not be empty");
                    return null;
                }
                nzVar.b = str;
                nzVar.c = ozVar;
                this.b++;
                return nzVar;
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
                oz ozVar = (oz) this.c;
                int i = this.b;
                int i2 = i - 1;
                this.b = i2;
                int i3 = ozVar.a;
                if (i2 >= i3) {
                    ih6.i("Must be false");
                    return;
                }
                int i4 = (i3 - i2) - 1;
                if (i4 > 0) {
                    String[] strArr = ozVar.b;
                    System.arraycopy(strArr, i, strArr, i2, i4);
                    String[] strArr2 = ozVar.c;
                    System.arraycopy(strArr2, i, strArr2, i2, i4);
                }
                int i5 = ozVar.a - 1;
                ozVar.a = i5;
                ozVar.b[i5] = null;
                ozVar.c[i5] = null;
                return;
        }
    }

    public w2(z2 z2Var) {
        this.a = (byte) 0;
        this.c = z2Var;
    }

    public w2(oz ozVar) {
        this.a = (byte) 2;
        this.c = ozVar;
        this.b = 0;
    }
}
