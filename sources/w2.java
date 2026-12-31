// default package

import java.util.Iterator;
import java.util.NoSuchElementException;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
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
                if (this.b < ((z2) obj).c()) {
                    break;
                }
                break;
            case 1:
                if (this.b < ((Object[]) obj).length) {
                    break;
                }
                break;
            default:
                if (this.b < ((b00) obj).a) {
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
                    c85.o();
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
                b00 b00Var = (b00) obj;
                String[] strArr = b00Var.c;
                int i3 = this.b;
                String str = strArr[i3];
                String str2 = b00Var.b[i3];
                if (str == null) {
                    str = "";
                }
                a00 a00Var = new a00();
                if (str2 == null) {
                    qf6.j("Object must not be null");
                    return null;
                }
                a00Var.a = str2.trim();
                if (str2.length() == 0) {
                    qf6.j("String must not be empty");
                    return null;
                }
                a00Var.b = str;
                a00Var.c = b00Var;
                this.b++;
                return a00Var;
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
                b00 b00Var = (b00) this.c;
                int i = this.b;
                int i2 = i - 1;
                this.b = i2;
                int i3 = b00Var.a;
                if (i2 >= i3) {
                    qf6.j("Must be false");
                    return;
                }
                int i4 = (i3 - i2) - 1;
                if (i4 > 0) {
                    String[] strArr = b00Var.b;
                    System.arraycopy(strArr, i, strArr, i2, i4);
                    String[] strArr2 = b00Var.c;
                    System.arraycopy(strArr2, i, strArr2, i2, i4);
                }
                int i5 = b00Var.a - 1;
                b00Var.a = i5;
                b00Var.b[i5] = null;
                b00Var.c[i5] = null;
                return;
        }
    }

    public w2(z2 z2Var) {
        this.a = (byte) 0;
        this.c = z2Var;
    }

    public w2(b00 b00Var) {
        this.a = (byte) 2;
        this.c = b00Var;
        this.b = 0;
    }
}
