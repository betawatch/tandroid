// default package

import java.util.Iterator;
import java.util.NoSuchElementException;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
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
                if (this.b < ((pz) obj).a) {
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
                    e95.p();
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
                pz pzVar = (pz) obj;
                String[] strArr = pzVar.c;
                int i3 = this.b;
                String str = strArr[i3];
                String str2 = pzVar.b[i3];
                if (str == null) {
                    str = "";
                }
                oz ozVar = new oz();
                if (str2 == null) {
                    ei6.j("Object must not be null");
                    return null;
                }
                ozVar.a = str2.trim();
                if (str2.length() == 0) {
                    ei6.j("String must not be empty");
                    return null;
                }
                ozVar.b = str;
                ozVar.c = pzVar;
                this.b++;
                return ozVar;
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
                pz pzVar = (pz) this.c;
                int i = this.b;
                int i2 = i - 1;
                this.b = i2;
                int i3 = pzVar.a;
                if (i2 >= i3) {
                    ei6.j("Must be false");
                    return;
                }
                int i4 = (i3 - i2) - 1;
                if (i4 > 0) {
                    String[] strArr = pzVar.b;
                    System.arraycopy(strArr, i, strArr, i2, i4);
                    String[] strArr2 = pzVar.c;
                    System.arraycopy(strArr2, i, strArr2, i2, i4);
                }
                int i5 = pzVar.a - 1;
                pzVar.a = i5;
                pzVar.b[i5] = null;
                pzVar.c[i5] = null;
                return;
        }
    }

    public w2(z2 z2Var) {
        this.a = (byte) 0;
        this.c = z2Var;
    }

    public w2(pz pzVar) {
        this.a = (byte) 2;
        this.c = pzVar;
        this.b = 0;
    }
}
