// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.net.Uri;
import android.os.SystemClock;
import android.util.LongSparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class y02 extends View implements ViewTreeObserver.OnPreDrawListener, ViewTreeObserver.OnScrollChangedListener, ViewTreeObserver.OnGlobalLayoutListener {
    public ViewGroup E;
    public cs1 F;
    public jd4 G;
    public boolean H;
    public boolean I;
    public ViewTreeObserver J;
    public final boolean a;
    public final RectF b;
    public final RectF c;
    public final RectF d;
    public final LongSparseArray e;
    public final hp1 f;
    public td4 h;
    public final sd4 n;
    public gw1 r;
    public k97 s;
    public long w;
    public boolean x;
    public String y;

    public y02(Context context) {
        super(context);
        this.b = new RectF();
        this.c = new RectF();
        this.d = new RectF();
        this.e = new LongSparseArray();
        this.f = new hp1(this, (byte) 20);
        this.n = new sd4();
        this.a = fma.b1;
    }

    public final void a(k97 k97Var, String str, String str2, String str3, boolean z) {
        k97 k97Var2 = k97Var;
        long[] g = (k97Var2 == null || k97.B0(k97Var2.k) != this.w) ? null : g(k97Var);
        if (g == null) {
            return;
        }
        long j = k97Var2.k.grouped_id;
        boolean z2 = true;
        int i = (int) g[1];
        qm6 qm6Var = this.r.P6;
        int i2 = i;
        for (int i3 = 0; j != 0 && i3 < qm6Var.m(); i3++) {
            f97 f97Var = (f97) qm6Var.n(i3);
            if (!f97Var.d.isEmpty() && ((k97) f97Var.d.get(0)).k.grouped_id == j) {
                i2 = Math.min(i2, d(f97Var));
            }
        }
        TLRPC.Chat M0 = qh7.s1(this.r.getCurrentAccount()).M0(Long.valueOf(-g[0]));
        long j2 = 0;
        long j3 = g[0];
        if (M0 != null && !M0.min) {
            j2 = M0.access_hash;
        }
        String str4 = this.y;
        xz0 xz0Var = this.r.Hb;
        nd4 nd4Var = new nd4(j3, j2, i2, str, str2, str4, xz0Var != null ? xz0Var.a(i2, j) : null, kd4.g(this.r.getCurrentAccount()), Utilities.b.nextLong());
        if (!this.x) {
            nd4Var.k = this.w;
            nd4Var.l = k97Var2.f1();
        }
        if (!z) {
            k97Var2 = null;
        }
        this.s = k97Var2;
        td4 td4Var = this.h;
        boolean equals = str.equals("open_media");
        if (!z && (!PhotoViewer.C0() || !PhotoViewer.r0().V0())) {
            z2 = false;
        }
        td4Var.a(nd4Var, equals, z2);
        kd4.c(this.r.getCurrentAccount(), nd4Var, str3);
        h(100L);
    }

    public final void b(final k97 k97Var, String str) {
        final byte b = 0;
        final byte b2 = 1;
        final String b3 = ste.b(str, str != null && q11.h(str));
        if (b3 != null) {
            long uptimeMillis = SystemClock.uptimeMillis();
            sd4 sd4Var = this.n;
            if (str == null || !str.equals(sd4Var.a) || uptimeMillis - sd4Var.b >= 1000) {
                sd4Var.a = str;
                sd4Var.b = uptimeMillis;
                if ("iv".equals(b3)) {
                    final String uri = q11.C(Uri.parse(str)).toString();
                    fj2 fj2Var = kd4.g;
                    Runnable runnable = new Runnable(this) { // from class: w02
                        public final /* synthetic */ y02 b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            switch (b) {
                                case 0:
                                    this.b.a(k97Var, "open_iv", null, uri, false);
                                    break;
                                default:
                                    this.b.a(k97Var, "open_link", uri, null, false);
                                    break;
                            }
                        }
                    };
                    fj2Var.b = str;
                    fj2Var.c = runnable;
                    return;
                }
                if (!"external".equals(b3)) {
                    a(k97Var, "open_link", b3, null, false);
                    return;
                }
                fj2 fj2Var2 = kd4.g;
                Runnable runnable2 = new Runnable(this) { // from class: w02
                    public final /* synthetic */ y02 b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        switch (b2) {
                            case 0:
                                this.b.a(k97Var, "open_iv", null, b3, false);
                                break;
                            default:
                                this.b.a(k97Var, "open_link", b3, null, false);
                                break;
                        }
                    }
                };
                fj2Var2.b = str;
                fj2Var2.c = runnable2;
            }
        }
    }

    public final void c(gw1 gw1Var, long j, ViewGroup viewGroup, cs1 cs1Var) {
        this.r = gw1Var;
        this.w = j;
        this.E = viewGroup;
        this.F = cs1Var;
        this.h = new td4(new du3((byte) 23), new ed4(kd4.i(gw1Var.getCurrentAccount()), (byte) 0));
        boolean V = se2.V(gw1Var.e);
        this.x = V;
        String str = j == uic.h(gw1Var.getCurrentAccount()).e() ? "saved" : j > 0 ? ijc.v(gw1Var.i()) ? "bot" : "chat" : V ? "channel" : gw1Var.v4 ? "discussion" : "group";
        this.y = str;
        if (str.equals("saved")) {
            return;
        }
        this.G = new jd4(gw1Var.getCurrentAccount(), this.y);
    }

    public final int d(f97 f97Var) {
        ArrayList arrayList = f97Var.d;
        int size = arrayList.size();
        int i = ConnectionsManager.DEFAULT_DATACENTER_ID;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            long[] g = g((k97) obj);
            if (g != null) {
                i = (int) Math.min(i, g[1]);
            }
        }
        return i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v28 */
    /* JADX WARN: Type inference failed for: r9v4 */
    /* JADX WARN: Type inference failed for: r9v5, types: [qd2] */
    public final void e() {
        LongSparseArray longSparseArray;
        int i;
        int i2;
        float f;
        View view;
        byte b;
        long f1;
        f97 f97Var;
        qd2 qd2Var;
        f97 f97Var2;
        int i3;
        f97 f97Var3;
        int i4;
        float[] fArr;
        float f2;
        int i5;
        int i6;
        int i7;
        qd2 qd2Var2;
        if (this.E == null || this.F == null || this.G == null) {
            return;
        }
        gw1 gw1Var = this.r;
        long[] jArr = null;
        if (gw1Var.Hb != null) {
            int currentAccount = gw1Var.getCurrentAccount();
            gw1 gw1Var2 = this.r;
            xz0 xz0Var = gw1Var2.Hb;
            if (kd4.a.a.get(Integer.valueOf(currentAccount)) != gw1Var2 || kd4.c > xz0Var.b) {
                this.r.Hb = null;
            }
        }
        LongSparseArray longSparseArray2 = this.e;
        longSparseArray2.clear();
        int childCount = this.F.getChildCount();
        char c = 0;
        int i8 = 0;
        while (i8 < childCount) {
            View childAt = this.F.getChildAt(i8);
            ?? r9 = childAt instanceof qd2 ? (qd2) childAt : jArr;
            k97 messageObject = r9 != 0 ? r9.getMessageObject() : jArr;
            long[] g = (messageObject == null || k97.B0(messageObject.k) != this.w) ? jArr : g(messageObject);
            if (g != null) {
                ViewGroup viewGroup = this.E;
                RectF rectF = this.d;
                if (wqc.c(childAt, viewGroup, rectF)) {
                    long j = messageObject.k.grouped_id;
                    if (j != 0) {
                        view = childAt;
                        f1 = j;
                        f = 0.0f;
                        b = 1;
                    } else {
                        f = 0.0f;
                        view = childAt;
                        b = 1;
                        f1 = messageObject.f1();
                    }
                    x02 x02Var = (x02) longSparseArray2.get(f1);
                    if (x02Var == null) {
                        long f12 = j != 0 ? j : messageObject.f1();
                        x02 x02Var2 = new x02();
                        longSparseArray2.put(f12, x02Var2);
                        x02Var2.a.set(rectF);
                        x02Var2.c = j;
                        x02Var2.d = g[c];
                        x02Var2.e = messageObject.f1();
                        x02Var = x02Var2;
                    }
                    HashMap hashMap = x02Var.j;
                    x02Var.a.union(rectF);
                    x02Var.f = (int) Math.min(x02Var.f, g[b]);
                    f97 currentMessagesGroup = r9.getCurrentMessagesGroup();
                    c97 currentPosition = r9.getCurrentPosition();
                    if (j != 0) {
                        if (x02Var.i == null) {
                            ArrayList arrayList = new ArrayList();
                            qm6 qm6Var = this.r.P6;
                            int i9 = 0;
                            qd2 qd2Var3 = r9;
                            while (i9 < qm6Var.m()) {
                                f97 f97Var4 = (f97) qm6Var.n(i9);
                                if (arrayList.contains(f97Var4) || f97Var4.d.isEmpty()) {
                                    i7 = childCount;
                                    qd2Var2 = qd2Var3;
                                } else {
                                    i7 = childCount;
                                    qd2Var2 = qd2Var3;
                                    if (((k97) f97Var4.d.get(0)).k.grouped_id == x02Var.c) {
                                        arrayList.add(f97Var4);
                                    }
                                }
                                i9++;
                                childCount = i7;
                                qd2Var3 = qd2Var2;
                            }
                            i = childCount;
                            qd2Var = qd2Var3;
                            if (currentMessagesGroup != null && !currentMessagesGroup.d.isEmpty() && !arrayList.contains(currentMessagesGroup)) {
                                arrayList.add(currentMessagesGroup);
                            }
                            x02Var.i = new float[0];
                            if (!arrayList.isEmpty()) {
                                Collections.sort(arrayList, new n01(this, b));
                                x02Var.f = Math.min(x02Var.f, d((f97) arrayList.get(0)));
                                int size = arrayList.size();
                                int i10 = 0;
                                float f3 = 1.0f;
                                while (i10 < size) {
                                    Object obj = arrayList.get(i10);
                                    i10++;
                                    ArrayList arrayList2 = ((f97) obj).e;
                                    int size2 = arrayList2.size();
                                    int i11 = 0;
                                    while (i11 < size2) {
                                        Object obj2 = arrayList2.get(i11);
                                        i11++;
                                        int i12 = size;
                                        float f4 = ((c97) obj2).s;
                                        if (f4 > f) {
                                            f3 = f4;
                                        }
                                        size = i12;
                                    }
                                }
                                int size3 = arrayList.size();
                                int i13 = 0;
                                while (i13 < size3) {
                                    Object obj3 = arrayList.get(i13);
                                    i13++;
                                    f97 f97Var5 = (f97) obj3;
                                    int length = x02Var.i.length;
                                    hashMap.put(f97Var5, Integer.valueOf(length));
                                    ArrayList arrayList3 = f97Var5.e;
                                    if (arrayList3.isEmpty()) {
                                        i3 = size3;
                                        f97Var3 = currentMessagesGroup;
                                        float[] copyOf = Arrays.copyOf(x02Var.i, length + 1);
                                        x02Var.i = copyOf;
                                        k97 k97Var = (k97) f97Var5.d.get(0);
                                        if (k97Var.V2() || k97Var.J3()) {
                                            fArr = copyOf;
                                            i4 = i8;
                                            f2 = 100.0f;
                                        } else {
                                            fArr = copyOf;
                                            i4 = i8;
                                            TLRPC.PhotoSize x = df4.x(k97Var.p0, ul.Z0(false), false, null, false);
                                            f2 = ((x == null || (i5 = x.w) <= 0 || (i6 = x.h) <= 0) ? 1.0f : Math.min(1.0f, (i6 * 0.98280096f) / i5)) * f3;
                                        }
                                        fArr[length] = f2;
                                    } else {
                                        i3 = size3;
                                        f97Var3 = currentMessagesGroup;
                                        i4 = i8;
                                    }
                                    int size4 = arrayList3.size();
                                    int i14 = 0;
                                    while (i14 < size4) {
                                        Object obj4 = arrayList3.get(i14);
                                        i14++;
                                        int i15 = ((c97) obj4).d + length;
                                        float[] fArr2 = x02Var.i;
                                        int i16 = size4;
                                        if (i15 >= fArr2.length) {
                                            x02Var.i = Arrays.copyOf(fArr2, i15 + 1);
                                        }
                                        size4 = i16;
                                    }
                                    int size5 = arrayList3.size();
                                    int i17 = 0;
                                    while (i17 < size5) {
                                        Object obj5 = arrayList3.get(i17);
                                        i17++;
                                        c97 c97Var = (c97) obj5;
                                        int i18 = c97Var.c;
                                        int i19 = size5;
                                        while (true) {
                                            if (i18 <= c97Var.d) {
                                                float[] fArr3 = x02Var.i;
                                                int i20 = length + i18;
                                                float f5 = fArr3[i20];
                                                int i21 = i17;
                                                float f6 = c97Var.f;
                                                float f7 = c97Var.s;
                                                if (f7 <= f) {
                                                    f7 = 1.0f;
                                                }
                                                fArr3[i20] = Math.max(f5, (f7 * f6) / ((r2 - c97Var.c) + 1));
                                                i18++;
                                                i17 = i21;
                                            }
                                        }
                                        size5 = i19;
                                    }
                                    size3 = i3;
                                    currentMessagesGroup = f97Var3;
                                    i8 = i4;
                                }
                            }
                            f97Var = currentMessagesGroup;
                            i2 = i8;
                        } else {
                            i = childCount;
                            f97Var = currentMessagesGroup;
                            i2 = i8;
                            qd2Var = r9;
                        }
                        if (f97Var == null) {
                            int f13 = messageObject.f1();
                            Iterator it = hashMap.keySet().iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    f97Var2 = null;
                                    break;
                                }
                                f97 f97Var6 = (f97) it.next();
                                ArrayList arrayList4 = f97Var6.d;
                                int size6 = arrayList4.size();
                                int i22 = 0;
                                while (i22 < size6) {
                                    Object obj6 = arrayList4.get(i22);
                                    i22++;
                                    if (((k97) obj6).f1() == f13) {
                                        f97Var2 = f97Var6;
                                        break;
                                    }
                                }
                            }
                        } else {
                            f97Var2 = f97Var;
                        }
                        Integer num = f97Var2 != null ? (Integer) hashMap.get(f97Var2) : null;
                        if (num != null && (currentPosition != null || f97Var2.e.isEmpty())) {
                            ImageReceiver photoImage = qd2Var.getPhotoImage();
                            boolean z = !f97Var2.i && !messageObject.V2() && !messageObject.J3() && photoImage.O0 > f && photoImage.M0 >= f && photoImage.x() <= ((float) view.getHeight());
                            float f8 = rectF.top;
                            if (z) {
                                f8 += photoImage.M0;
                            }
                            x02Var.b.union(rectF.left, f8, rectF.right, z ? photoImage.O0 + f8 : rectF.bottom);
                            x02Var.g = Math.min(x02Var.g, num.intValue() + (currentPosition != null ? currentPosition.c : (byte) 0));
                            x02Var.h = Math.max(x02Var.h, num.intValue() + (currentPosition != null ? currentPosition.d : (byte) 0));
                        }
                        i8 = i2 + 1;
                        childCount = i;
                        jArr = null;
                        c = 0;
                    }
                }
            }
            i = childCount;
            i2 = i8;
            i8 = i2 + 1;
            childCount = i;
            jArr = null;
            c = 0;
        }
        ArrayList arrayList5 = new ArrayList();
        int i23 = 0;
        while (i23 < longSparseArray2.size()) {
            x02 x02Var3 = (x02) longSparseArray2.valueAt(i23);
            int i24 = x02Var3.h;
            RectF rectF2 = x02Var3.a;
            if (i24 >= 0) {
                float f9 = rectF2.top;
                float f10 = rectF2.bottom;
                RectF rectF3 = x02Var3.b;
                float f11 = rectF3.top;
                float f14 = rectF3.bottom;
                float[] fArr4 = x02Var3.i;
                int i25 = x02Var3.g;
                longSparseArray = longSparseArray2;
                float f15 = 0.0f;
                float f16 = 0.0f;
                float f17 = 0.0f;
                for (int i26 = 0; i26 < fArr4.length; i26++) {
                    if (i26 < i25) {
                        f16 += fArr4[i26];
                    } else if (i26 > i24) {
                        f17 += fArr4[i26];
                    } else {
                        f15 += fArr4[i26];
                    }
                }
                float f18 = f15 > 0.0f ? (f14 - f11) / f15 : 0.0f;
                float[] fArr5 = {Math.min(f9, f11 - (f16 * f18)), Math.max(f10, (f17 * f18) + f14)};
                rectF2.top = fArr5[0];
                rectF2.bottom = fArr5[1];
            } else {
                longSparseArray = longSparseArray2;
            }
            long j2 = x02Var3.d;
            int i27 = x02Var3.f;
            long j3 = x02Var3.c;
            float f19 = rectF2.top;
            float f20 = rectF2.bottom;
            RectF rectF4 = this.c;
            float f21 = rectF4.top;
            float f22 = rectF4.bottom;
            xz0 xz0Var2 = this.r.Hb;
            md4 a = ste.a(j2, i27, j3, f19, f20, f21, f22, xz0Var2 != null ? xz0Var2.a(i27, j3) : null);
            if (a != null) {
                if (!this.x) {
                    a.a = this.w;
                    a.b = x02Var3.e;
                }
                arrayList5.add(a);
            }
            i23++;
            longSparseArray2 = longSparseArray;
        }
        this.G.a.d(arrayList5);
        if (this.a) {
            invalidate();
        }
    }

    public final void f() {
        jd4 jd4Var = this.G;
        if (jd4Var != null) {
            jd4Var.a.e();
        }
        this.h.d(SystemClock.uptimeMillis());
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final long[] g(k97 k97Var) {
        long j;
        TLRPC.MessageFwdHeader messageFwdHeader = k97Var.k.fwd_from;
        if (messageFwdHeader != null) {
            TLRPC.Peer peer = messageFwdHeader.from_id;
            if (peer instanceof TLRPC.TL_peerChannel) {
                j = peer.channel_id;
                if (k97Var.f1() > 0) {
                    boolean z = this.x;
                    long j2 = this.w;
                    int f1 = k97Var.f1();
                    int i = messageFwdHeader != null ? messageFwdHeader.channel_post : 0;
                    if (z) {
                        return new long[]{j2, f1};
                    }
                    if (j != 0 && i != 0) {
                        return new long[]{-j, i};
                    }
                }
                return null;
            }
        }
        j = 0;
        if (k97Var.f1() > 0) {
        }
        return null;
    }

    public final void h(long j) {
        if (this.I) {
            return;
        }
        this.I = true;
        ul.f3(this.f, j);
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ViewTreeObserver viewTreeObserver = getViewTreeObserver();
        this.J = viewTreeObserver;
        viewTreeObserver.addOnPreDrawListener(this);
        this.J.addOnGlobalLayoutListener(this);
        this.J.addOnScrollChangedListener(this);
        h(100L);
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        ViewTreeObserver viewTreeObserver = this.J;
        if (viewTreeObserver != null && viewTreeObserver.isAlive()) {
            this.J.removeOnPreDrawListener(this);
            this.J.removeOnGlobalLayoutListener(this);
            this.J.removeOnScrollChangedListener(this);
        }
        this.J = null;
        ul.r(this.f);
        this.I = false;
        jd4 jd4Var = this.G;
        if (jd4Var != null) {
            jd4Var.a.b(false);
        }
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        if (!this.a) {
            return;
        }
        canvas.drawRect(this.c, svb.Gm);
        int i = 0;
        while (true) {
            LongSparseArray longSparseArray = this.e;
            if (i >= longSparseArray.size()) {
                return;
            }
            canvas.drawRect(((x02) longSparseArray.valueAt(i)).a, svb.Hm);
            i++;
        }
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        this.H = true;
    }

    @Override // android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        RectF rectF = this.b;
        this.c.set(rectF.left, rectF.top, getMeasuredWidth() - rectF.right, getMeasuredHeight() - rectF.bottom);
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        if (!this.H) {
            return true;
        }
        e();
        this.H = false;
        if (this.e.size() <= 0) {
            return true;
        }
        h(100L);
        return true;
    }

    @Override // android.view.ViewTreeObserver.OnScrollChangedListener
    public final void onScrollChanged() {
        this.H = true;
    }
}
