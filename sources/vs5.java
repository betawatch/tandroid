// default package

import j$.util.Objects;
import java.util.Arrays;
import java.util.Collection;
import java.util.Set;
import java.util.SortedSet;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public abstract class vs5 extends ds5 implements Set, j$.util.Set {
    public static final /* synthetic */ int c = 0;
    public transient js5 b;

    public static int o(int i) {
        int max = Math.max(i, 2);
        if (max >= 751619276) {
            w2f.e("collection too large", max < 1073741824);
            return TLObject.FLAG_30;
        }
        int highestOneBit = Integer.highestOneBit(max - 1) << 1;
        while (highestOneBit * 0.7d < max) {
            highestOneBit <<= 1;
        }
        return highestOneBit;
    }

    public static vs5 p(int i, Object... objArr) {
        if (i == 0) {
            return af9.s;
        }
        if (i == 1) {
            Object obj = objArr[0];
            Objects.requireNonNull(obj);
            return new esa(obj);
        }
        int o = o(i);
        Object[] objArr2 = new Object[o];
        int i2 = o - 1;
        int i3 = 0;
        int i4 = 0;
        for (int i5 = 0; i5 < i; i5++) {
            Object obj2 = objArr[i5];
            if (obj2 == null) {
                h7d.j(dn9.k(i5, "at index "));
                return null;
            }
            int hashCode = obj2.hashCode();
            int a = zue.a(hashCode);
            while (true) {
                int i6 = a & i2;
                Object obj3 = objArr2[i6];
                if (obj3 == null) {
                    objArr[i4] = obj2;
                    objArr2[i6] = obj2;
                    i3 += hashCode;
                    i4++;
                    break;
                }
                if (obj3.equals(obj2)) {
                    break;
                }
                a++;
            }
        }
        Arrays.fill(objArr, i4, i, (Object) null);
        if (i4 == 1) {
            Object obj4 = objArr[0];
            Objects.requireNonNull(obj4);
            return new esa(obj4);
        }
        if (o(i4) < o / 2) {
            return p(i4, objArr);
        }
        int length = objArr.length;
        if (i4 < (length >> 1) + (length >> 2)) {
            objArr = Arrays.copyOf(objArr, i4);
        }
        return new af9(i3, i2, i4, objArr, objArr2);
    }

    public static vs5 q(Collection collection) {
        if ((collection instanceof vs5) && !(collection instanceof SortedSet)) {
            vs5 vs5Var = (vs5) collection;
            if (!vs5Var.m()) {
                return vs5Var;
            }
        }
        Object[] array = collection.toArray();
        return p(array.length, array);
    }

    public static vs5 s(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object... objArr) {
        w2f.e("the total number of elements must fit in an int", objArr.length <= 2147483641);
        int length = objArr.length + 6;
        Object[] objArr2 = new Object[length];
        objArr2[0] = obj;
        objArr2[1] = obj2;
        objArr2[2] = obj3;
        objArr2[3] = obj4;
        objArr2[4] = obj5;
        objArr2[5] = obj6;
        System.arraycopy(objArr, 0, objArr2, 6, objArr.length);
        return p(length, objArr2);
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if ((obj instanceof vs5) && (this instanceof af9) && (((vs5) obj) instanceof af9) && ((af9) this).e != obj.hashCode()) {
            return false;
        }
        return m5f.a(this, obj);
    }

    @Override // ds5
    public js5 h() {
        js5 js5Var = this.b;
        if (js5Var != null) {
            return js5Var;
        }
        js5 r = r();
        this.b = r;
        return r;
    }

    @Override // java.util.Collection, java.util.Set
    public int hashCode() {
        return m5f.c(this);
    }

    public js5 r() {
        Object[] array = toArray(ds5.a);
        hs5 hs5Var = js5.b;
        return js5.o(array.length, array);
    }
}
