// default package

import android.graphics.Typeface;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import java.lang.ref.WeakReference;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.WeakHashMap;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public class wr {
    public int a;
    public int b;
    public Object c;
    public Object d;

    public wr(int[] iArr) {
        SecureRandom secureRandom = gh7.a;
        int i = ConnectionsManager.DEFAULT_DATACENTER_ID;
        for (int i2 : iArr) {
            if (i2 < i) {
                i = i2;
            }
        }
        this.a = Math.max(i, 1);
        int i3 = TLObject.FLAG_31;
        for (int i4 : iArr) {
            if (i3 < i4) {
                i3 = i4;
            }
        }
        this.b = i3;
        int i5 = i3 + 1;
        int[] iArr2 = new int[i5];
        for (int i6 : iArr) {
            iArr2[i6] = iArr2[i6] + 1;
        }
        int i7 = this.b + 1;
        int[] iArr3 = new int[i7];
        for (int i8 = 0; i8 < i7; i8++) {
            iArr3[i8] = -1;
        }
        iArr2[0] = 0;
        int[] iArr4 = new int[i7];
        int i9 = 0;
        int i10 = 0;
        for (int i11 = 1; i11 < i5; i11++) {
            i10 = (i10 + iArr2[i11 - 1]) << 1;
            iArr4[i11] = i10;
            i9 = (iArr2[i11] + i10) - 1;
            iArr3[i11] = i9;
        }
        Object[] objArr = {iArr4, Integer.valueOf(i9)};
        this.c = iArr3;
        int[] iArr5 = (int[]) objArr[0];
        int[] iArr6 = new int[((Integer) objArr[1]).intValue() + 1];
        for (int i12 = 0; i12 < iArr.length; i12++) {
            int i13 = iArr[i12];
            if (i13 != 0) {
                int i14 = iArr5[i13];
                iArr5[i13] = i14 + 1;
                iArr6[i14] = i12;
            }
        }
        this.d = iArr6;
    }

    public static wr l(al9 al9Var, wr wrVar) {
        IdentityHashMap identityHashMap = new IdentityHashMap();
        uj9 uj9Var = (uj9) wrVar.c;
        SpannableStringBuilder o = al9Var.o(uj9Var.a, uj9Var.b, identityHashMap);
        Spanned spanned = (Spanned) wrVar.d;
        int spanEnd = spanned.getSpanEnd(uj9Var);
        int i = wrVar.b;
        int i2 = spanEnd - i;
        if (o.length() == i2 && TextUtils.regionMatches(o, 0, spanned, i, i2)) {
            return new wr(uj9Var.a, identityHashMap, o.length(), uj9Var.b);
        }
        xc4.d("RichQuote: laid out text doesn't match the formatted one");
        return null;
    }

    public final void a(float f) {
        int i = this.a;
        float[] fArr = (float[]) this.c;
        if (i == fArr.length) {
            fArr = Arrays.copyOf(fArr, i << 1);
            this.c = fArr;
        }
        int i2 = this.a;
        this.a = i2 + 1;
        fArr[i2] = f;
    }

    public final synchronized void b(long j, Object obj) {
        if (this.b > 0) {
            if (j <= ((long[]) this.c)[((this.a + r0) - 1) % ((Object[]) this.d).length]) {
                g();
            }
        }
        h();
        int i = this.a;
        int i2 = this.b;
        Object[] objArr = (Object[]) this.d;
        int length = (i + i2) % objArr.length;
        ((long[]) this.c)[length] = j;
        objArr[length] = obj;
        this.b = i2 + 1;
    }

    public final void c(View view) {
        if (view == null) {
            a(-1.0f);
            return;
        }
        a(view.getVisibility());
        a(view.getLeft());
        a(view.getTop());
        a(view.getRight());
        a(view.getBottom());
        a(view.getScrollX());
        a(view.getScrollY());
        a(view.getTranslationX());
        a(view.getTranslationY());
        a(view.getScaleX());
        a(view.getScaleY());
        a(view.getRotation());
        a(view.getRotationX());
        a(view.getRotationY());
        a(view.getPivotX());
        a(view.getPivotY());
        a(view.getAlpha());
    }

    public final void d(boolean z) {
        a(z ? 1.0f : 0.0f);
    }

    public final o9f e() {
        return new o9f(this.a, this.b, (String) this.c, (String) this.d);
    }

    public final void f() {
        new Handler(Looper.getMainLooper()).post(new ph6((Object) this, (byte) 22));
    }

    public final synchronized void g() {
        this.a = 0;
        this.b = 0;
        Arrays.fill((Object[]) this.d, (Object) null);
    }

    public final void h() {
        int length = ((Object[]) this.d).length;
        if (this.b < length) {
            return;
        }
        int i = length << 1;
        long[] jArr = new long[i];
        Object[] objArr = new Object[i];
        int i2 = this.a;
        int i3 = length - i2;
        System.arraycopy((long[]) this.c, i2, jArr, 0, i3);
        System.arraycopy((Object[]) this.d, this.a, objArr, 0, i3);
        int i4 = this.a;
        if (i4 > 0) {
            System.arraycopy((long[]) this.c, 0, jArr, i3, i4);
            System.arraycopy((Object[]) this.d, 0, objArr, i3, this.a);
        }
        this.c = jArr;
        this.d = objArr;
        this.a = 0;
    }

    public final Object j(String str) {
        if (str == null) {
            tag.j("key == null");
            return null;
        }
        synchronized (this) {
            Object obj = ((LinkedHashMap) this.c).get(str);
            if (obj != null) {
                return obj;
            }
            return null;
        }
    }

    public final void k(String str) {
        LinkedHashMap linkedHashMap = (LinkedHashMap) this.c;
        Object remove = linkedHashMap.remove(str);
        if (remove != null) {
            linkedHashMap.put(str, remove);
        }
    }

    public final void m(Typeface typeface) {
        int i;
        byte b = 0;
        if (Build.VERSION.SDK_INT >= 28 && (i = this.a) != -1) {
            typeface = cs.a(typeface, i, (this.b & 2) != 0);
        }
        ds dsVar = (ds) this.d;
        WeakReference weakReference = (WeakReference) this.c;
        if (dsVar.m) {
            dsVar.l = typeface;
            TextView textView = (TextView) weakReference.get();
            if (textView != null) {
                WeakHashMap weakHashMap = eqf.a;
                boolean isAttachedToWindow = textView.isAttachedToWindow();
                int i2 = dsVar.j;
                if (isAttachedToWindow) {
                    textView.post(new xr(textView, typeface, i2, b));
                } else {
                    textView.setTypeface(typeface, i2);
                }
            }
        }
    }

    public final synchronized Object n() {
        return this.b == 0 ? null : p();
    }

    public final synchronized Object o(long j) {
        Object obj;
        obj = null;
        while (this.b > 0 && j - ((long[]) this.c)[this.a] >= 0) {
            obj = p();
        }
        return obj;
    }

    public final Object p() {
        d7i.q(this.b > 0);
        Object[] objArr = (Object[]) this.d;
        int i = this.a;
        Object obj = objArr[i];
        objArr[i] = null;
        this.a = (i + 1) % objArr.length;
        this.b--;
        return obj;
    }

    public Object q(String str, Object obj) {
        Object put;
        if (str == null || obj == null) {
            tag.j("key == null || value == null");
            return null;
        }
        synchronized (this) {
            this.a += t(obj, str);
            put = ((LinkedHashMap) this.c).put(str, obj);
            if (put != null) {
                this.a -= t(put, str);
            }
        }
        String[] split = str.split("@");
        if (split.length > 1) {
            ArrayList arrayList = (ArrayList) ((LinkedHashMap) this.d).get(split[0]);
            if (arrayList == null) {
                arrayList = new ArrayList();
                ((LinkedHashMap) this.d).put(split[0], arrayList);
            }
            if (!arrayList.contains(split[1])) {
                arrayList.add(split[1]);
            }
        }
        if (put != null) {
            i(put, obj, str);
        }
        z(this.b, str);
        return put;
    }

    public final int r(pe peVar, int[] iArr) {
        int i = this.a;
        while (true) {
            int i2 = 1;
            if (i > this.b) {
                throw new s50(String.format("[%s] Bad code at the bit index '%d'.", getClass().getSimpleName(), Integer.valueOf(iArr[0])));
            }
            int i3 = ((int[]) this.c)[i];
            if (i3 >= 0) {
                int i4 = iArr[0];
                int i5 = i - 1;
                int i6 = 0;
                while (i5 >= 0) {
                    if (peVar.u0(i4 + i5)) {
                        i6 += i2;
                    }
                    i5--;
                    i2 <<= 1;
                }
                if (i3 >= i6) {
                    int i7 = ((int[]) this.d)[i6];
                    iArr[0] = iArr[0] + i;
                    return i7;
                }
            }
            i++;
        }
    }

    public final void s(String str) {
        Object remove;
        ArrayList arrayList;
        if (str == null) {
            tag.j("key == null");
            return;
        }
        synchronized (this) {
            remove = ((LinkedHashMap) this.c).remove(str);
            if (remove != null) {
                this.a -= t(remove, str);
            }
        }
        if (remove != null) {
            String[] split = str.split("@");
            if (split.length > 1 && (arrayList = (ArrayList) ((LinkedHashMap) this.d).get(split[0])) != null) {
                arrayList.remove(split[1]);
                if (arrayList.isEmpty()) {
                    ((LinkedHashMap) this.d).remove(split[0]);
                }
            }
            i(remove, null, str);
        }
    }

    public final int t(Object obj, String str) {
        int w = w(obj);
        if (w >= 0) {
            return w;
        }
        throw new IllegalStateException("Negative size: " + str + "=" + obj);
    }

    public final void u(String str) {
        String n = ch7.n(str);
        d7i.h(n == null || ch7.m(n), "Not a video MIME type: %s", n);
        this.d = n;
    }

    public final synchronized int v() {
        return this.b;
    }

    public int w(Object obj) {
        return 1;
    }

    public final qrc x(int i, int i2) {
        qrc qrcVar = (qrc) this.c;
        int max = Math.max(0, i);
        int i3 = this.a;
        int min = Math.min(i3, i2);
        if (max >= min) {
            return null;
        }
        return (max == 0 && min == i3) ? qrcVar : y(qrcVar, max, min);
    }

    public final qrc y(qrc qrcVar, int i, int i2) {
        int[] iArr;
        if (qrcVar != null && (iArr = (int[]) ((IdentityHashMap) this.d).get(qrcVar)) != null) {
            byte b = 0;
            int i3 = iArr[0];
            int i4 = iArr[1];
            if (i3 != i4 && i4 > i && i3 < i2) {
                if (i > i3 || i4 > i2) {
                    if (qrcVar instanceof psc) {
                        String str = ((psc) qrcVar).text_plain;
                        if (str != null && str.length() == i4 - i3) {
                            int max = Math.max(i, i3) - i3;
                            int min = Math.min(i2, i4) - i3;
                            if (max > 0 && max < str.length() && Character.isLowSurrogate(str.charAt(max))) {
                                max--;
                            }
                            if (min > 0 && min < str.length() && Character.isLowSurrogate(str.charAt(min))) {
                                min++;
                            }
                            psc pscVar = new psc();
                            pscVar.text_plain = str.substring(max, min);
                            return pscVar;
                        }
                    } else {
                        if (!(qrcVar instanceof asc)) {
                            if (!(qrcVar instanceof lsc) && !(qrcVar instanceof bsc) && !(qrcVar instanceof csc) && !(qrcVar instanceof dsc) && !(qrcVar instanceof yrc)) {
                                qrc qrcVar2 = qrcVar.text;
                                if (qrcVar2 != null) {
                                    qrc y = y(qrcVar2, i, i2);
                                    if (y != null) {
                                        try {
                                            qrcVar = (qrc) TLObject.deepCopy(qrcVar, new bl9(b));
                                        } catch (Exception e) {
                                            xc4.g(e, true);
                                            qrcVar = null;
                                        }
                                        if (qrcVar != null) {
                                            qrcVar.text = y;
                                        }
                                    }
                                }
                            }
                            return qrcVar;
                        }
                        ArrayList<qrc> arrayList = new ArrayList<>();
                        ArrayList<qrc> arrayList2 = qrcVar.texts;
                        int size = arrayList2.size();
                        int i5 = 0;
                        while (i5 < size) {
                            qrc qrcVar3 = arrayList2.get(i5);
                            i5++;
                            qrc y2 = y(qrcVar3, i, i2);
                            if (y2 != null) {
                                arrayList.add(y2);
                            }
                        }
                        if (!arrayList.isEmpty()) {
                            if (arrayList.size() == 1) {
                                return arrayList.get(0);
                            }
                            asc ascVar = new asc();
                            ascVar.texts = arrayList;
                            return ascVar;
                        }
                    }
                }
                return qrcVar;
            }
        }
        return null;
    }

    public final void z(int i, String str) {
        ArrayList arrayList;
        synchronized (this) {
            Iterator it = ((LinkedHashMap) this.c).entrySet().iterator();
            while (it.hasNext() && this.a > i && !((LinkedHashMap) this.c).isEmpty()) {
                Map.Entry entry = (Map.Entry) it.next();
                String str2 = (String) entry.getKey();
                if (str == null || !str.equals(str2)) {
                    Object value = entry.getValue();
                    this.a -= t(value, str2);
                    it.remove();
                    String[] split = str2.split("@");
                    if (split.length > 1 && (arrayList = (ArrayList) ((LinkedHashMap) this.d).get(split[0])) != null) {
                        arrayList.remove(split[1]);
                        if (arrayList.isEmpty()) {
                            ((LinkedHashMap) this.d).remove(split[0]);
                        }
                    }
                    i(value, null, str2);
                }
            }
        }
    }

    public void i(Object obj, Object obj2, String str) {
    }

    public wr(int i) {
        if (i > 0) {
            this.b = i;
            this.c = new LinkedHashMap(0, 0.75f, true);
            this.d = new LinkedHashMap();
            return;
        }
        ld6.l("maxSize <= 0");
        throw null;
    }

    public wr() {
        this.c = new long[10];
        this.d = new Object[10];
    }

    public wr(qrc qrcVar, IdentityHashMap identityHashMap, int i, int i2) {
        this.c = qrcVar;
        this.d = identityHashMap;
        this.a = i;
        this.b = i2;
    }
}
