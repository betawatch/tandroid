// default package

import java.util.Iterator;
import java.util.NoSuchElementException;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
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
                if (this.b < ((fy) obj).a) {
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
                    kr5.n();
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
                fy fyVar = (fy) obj;
                String[] strArr = fyVar.c;
                int i3 = this.b;
                String str = strArr[i3];
                String str2 = fyVar.b[i3];
                if (str == null) {
                    str = "";
                }
                ey eyVar = new ey();
                if (str2 == null) {
                    kr5.i("Object must not be null");
                    return null;
                }
                eyVar.a = str2.trim();
                if (str2.length() == 0) {
                    kr5.i("String must not be empty");
                    return null;
                }
                eyVar.b = str;
                eyVar.c = fyVar;
                this.b++;
                return eyVar;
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
                fy fyVar = (fy) this.c;
                int i = this.b;
                int i2 = i - 1;
                this.b = i2;
                int i3 = fyVar.a;
                if (i2 >= i3) {
                    kr5.i("Must be false");
                    return;
                }
                int i4 = (i3 - i2) - 1;
                if (i4 > 0) {
                    String[] strArr = fyVar.b;
                    System.arraycopy(strArr, i, strArr, i2, i4);
                    String[] strArr2 = fyVar.c;
                    System.arraycopy(strArr2, i, strArr2, i2, i4);
                }
                int i5 = fyVar.a - 1;
                fyVar.a = i5;
                fyVar.b[i5] = null;
                fyVar.c[i5] = null;
                return;
        }
    }

    public w2(z2 z2Var) {
        this.a = (byte) 0;
        this.c = z2Var;
    }

    public w2(fy fyVar) {
        this.a = (byte) 2;
        this.c = fyVar;
        this.b = 0;
    }
}
