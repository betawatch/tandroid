// default package

import java.util.Iterator;
import java.util.NoSuchElementException;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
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
                if (this.b < ((a00) obj).a) {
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
                    g65.o();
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
                a00 a00Var = (a00) obj;
                String[] strArr = a00Var.c;
                int i3 = this.b;
                String str = strArr[i3];
                String str2 = a00Var.b[i3];
                if (str == null) {
                    str = "";
                }
                zz zzVar = new zz();
                if (str2 == null) {
                    ld6.l("Object must not be null");
                    return null;
                }
                zzVar.a = str2.trim();
                if (str2.length() == 0) {
                    ld6.l("String must not be empty");
                    return null;
                }
                zzVar.b = str;
                zzVar.c = a00Var;
                this.b++;
                return zzVar;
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
                a00 a00Var = (a00) this.c;
                int i = this.b;
                int i2 = i - 1;
                this.b = i2;
                int i3 = a00Var.a;
                if (i2 >= i3) {
                    ld6.l("Must be false");
                    return;
                }
                int i4 = (i3 - i2) - 1;
                if (i4 > 0) {
                    String[] strArr = a00Var.b;
                    System.arraycopy(strArr, i, strArr, i2, i4);
                    String[] strArr2 = a00Var.c;
                    System.arraycopy(strArr2, i, strArr2, i2, i4);
                }
                int i5 = a00Var.a - 1;
                a00Var.a = i5;
                a00Var.b[i5] = null;
                a00Var.c[i5] = null;
                return;
        }
    }

    public w2(z2 z2Var) {
        this.a = (byte) 0;
        this.c = z2Var;
    }

    public w2(a00 a00Var) {
        this.a = (byte) 2;
        this.c = a00Var;
        this.b = 0;
    }
}
