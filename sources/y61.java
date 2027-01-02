// default package

import android.text.TextUtils;
import android.util.LongSparseArray;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.concurrent.CountDownLatch;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class y61 {
    public final int a;
    public boolean b = false;
    public final int[] c = {-1, -1, -1, -1};

    public y61(int i) {
        this.a = i;
    }

    public static long a(int i) {
        if (i == 0) {
            return 604800L;
        }
        if (i == 1) {
            return 2592000L;
        }
        if (i == 3) {
            return 86400L;
        }
        if (i == 6) {
            return 172800L;
        }
        if (i != 5) {
            return Long.MAX_VALUE;
        }
        boolean z = i21.a;
        return Long.MAX_VALUE;
    }

    public static int b(int i) {
        if (i == 0) {
            return 2;
        }
        if (i == 1) {
            return 1;
        }
        if (i == 2) {
            return 0;
        }
        if (i == 3) {
            return 6;
        }
        return yda.E;
    }

    public static String f(int i) {
        return i == 5 ? md6.G(1, "Minutes", new Object[0]) : i == 3 ? md6.G(1, "Days", new Object[0]) : i == 6 ? md6.G(2, "Days", new Object[0]) : i == 0 ? md6.G(1, "Weeks", new Object[0]) : i == 1 ? md6.G(1, "Months", new Object[0]) : md6.M0(2131753805, null);
    }

    public final int c(int i) {
        boolean z = this.b;
        int[] iArr = this.c;
        if (!z) {
            this.b = true;
            for (int i2 = 0; i2 < 4; i2++) {
                iArr[i2] = yda.q().getInt(dja.j(i2, "keep_media_type_"), b(i2));
            }
        }
        int i3 = iArr[i];
        return i3 == -1 ? yda.E : i3;
    }

    public final ArrayList d(int i) {
        ArrayList arrayList = new ArrayList();
        HashSet hashSet = new HashSet();
        String string = yhf.h(this.a).j().getString("keep_media_exceptions_" + i, "");
        if (TextUtils.isEmpty(string)) {
            return arrayList;
        }
        ByteBuffer wrap = ByteBuffer.wrap(Utilities.w(string));
        int i2 = wrap.getInt();
        for (int i3 = 0; i3 < i2; i3++) {
            long j = wrap.getLong();
            w61 w61Var = new w61(j, wrap.getInt());
            if (!hashSet.contains(Long.valueOf(j))) {
                hashSet.add(Long.valueOf(j));
                arrayList.add(w61Var);
            }
        }
        wrap.clear();
        return arrayList;
    }

    public final LongSparseArray e() {
        LongSparseArray longSparseArray = new LongSparseArray();
        for (int i = 0; i < 3; i++) {
            ArrayList d = d(i);
            for (int i2 = 0; i2 < d.size(); i2++) {
                longSparseArray.put(((w61) d.get(i2)).a, (w61) d.get(i2));
            }
        }
        return longSparseArray;
    }

    public final void g(ArrayList arrayList) {
        int i;
        int i2 = this.a;
        fd4 fd4Var = sc4.I(i2).d;
        fd4Var.getClass();
        CountDownLatch countDownLatch = new CountDownLatch(1);
        LongSparseArray longSparseArray = new LongSparseArray();
        fd4Var.i(new po1(fd4Var, arrayList, longSparseArray, countDownLatch, (byte) 16));
        try {
            countDownLatch.await();
        } catch (InterruptedException e) {
            xc4.g(e, true);
        }
        LongSparseArray e2 = e();
        for (int i3 = 0; i3 < longSparseArray.size(); i3++) {
            long keyAt = longSparseArray.keyAt(i3);
            ArrayList arrayList2 = (ArrayList) longSparseArray.valueAt(i3);
            if (keyAt >= 0) {
                i = 0;
            } else {
                long j = -keyAt;
                jlb O0 = rd7.w1(i2).O0(Long.valueOf(j));
                if (O0 == null) {
                    O0 = hg7.c0(i2).S(j);
                }
                i = O0 == null ? -1 : lc2.T(O0) ? 2 : 1;
            }
            w61 w61Var = (w61) e2.get(keyAt);
            for (int i4 = 0; i4 < arrayList2.size(); i4++) {
                x61 x61Var = (x61) arrayList2.get(i4);
                if (i >= 0) {
                    x61Var.c = i;
                }
                if (w61Var != null) {
                    x61Var.b = w61Var.b;
                }
            }
        }
    }

    public final void h(int i, ArrayList arrayList) {
        String j = dja.j(i, "keep_media_exceptions_");
        boolean isEmpty = arrayList.isEmpty();
        int i2 = this.a;
        if (isEmpty) {
            yhf.h(i2).j().edit().remove(j).apply();
            return;
        }
        int size = arrayList.size();
        ByteBuffer allocate = ByteBuffer.allocate((size * 12) + 4);
        allocate.putInt(size);
        for (int i3 = 0; i3 < size; i3++) {
            allocate.putLong(((w61) arrayList.get(i3)).a);
            allocate.putInt(((w61) arrayList.get(i3)).b);
        }
        yhf.h(i2).j().edit().putString(j, Utilities.f(allocate.array())).apply();
        allocate.clear();
    }
}
