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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class z02 extends View implements ViewTreeObserver.OnPreDrawListener, ViewTreeObserver.OnScrollChangedListener, ViewTreeObserver.OnGlobalLayoutListener {
    public ViewGroup E;
    public es1 F;
    public de4 G;
    public boolean H;
    public boolean I;
    public ViewTreeObserver J;
    public final boolean a;
    public final RectF b;
    public final RectF c;
    public final RectF d;
    public final LongSparseArray e;
    public final hp1 f;
    public ne4 h;
    public final me4 n;
    public gw1 r;
    public db7 s;
    public long w;
    public boolean x;
    public String y;

    public z02(Context context) {
        super(context);
        this.b = new RectF();
        this.c = new RectF();
        this.d = new RectF();
        this.e = new LongSparseArray();
        this.f = new hp1(this, (byte) 20);
        this.n = new me4();
        this.a = joa.c1;
    }

    public final void a(db7 db7Var, String str, String str2, String str3, boolean z) {
        db7 db7Var2 = db7Var;
        long[] g = (db7Var2 == null || db7.B0(db7Var2.k) != this.w) ? null : g(db7Var);
        if (g == null) {
            return;
        }
        long j = db7Var2.k.grouped_id;
        boolean z2 = true;
        int i = (int) g[1];
        wo6 wo6Var = this.r.P6;
        int i2 = i;
        for (int i3 = 0; j != 0 && i3 < wo6Var.m(); i3++) {
            ya7 ya7Var = (ya7) wo6Var.n(i3);
            if (!ya7Var.d.isEmpty() && ((db7) ya7Var.d.get(0)).k.grouped_id == j) {
                i2 = Math.min(i2, d(ya7Var));
            }
        }
        TLRPC.Chat M0 = oj7.s1(this.r.getCurrentAccount()).M0(Long.valueOf(-g[0]));
        long j2 = 0;
        long j3 = g[0];
        if (M0 != null && !M0.min) {
            j2 = M0.access_hash;
        }
        String str4 = this.y;
        c01 c01Var = this.r.Kb;
        he4 he4Var = new he4(j3, j2, i2, str, str2, str4, c01Var != null ? c01Var.a(i2, j) : null, ee4.g(this.r.getCurrentAccount()), Utilities.b.nextLong());
        if (!this.x) {
            he4Var.k = this.w;
            he4Var.l = db7Var2.f1();
        }
        if (!z) {
            db7Var2 = null;
        }
        this.s = db7Var2;
        ne4 ne4Var = this.h;
        boolean equals = str.equals("open_media");
        if (!z && (!PhotoViewer.C0() || !PhotoViewer.r0().V0())) {
            z2 = false;
        }
        ne4Var.a(he4Var, equals, z2);
        ee4.c(this.r.getCurrentAccount(), he4Var, str3);
        h(100L);
    }

    public final void b(final db7 db7Var, String str) {
        final byte b = 0;
        final byte b2 = 1;
        final String b3 = owe.b(str, str != null && v11.h(str));
        if (b3 != null) {
            long uptimeMillis = SystemClock.uptimeMillis();
            me4 me4Var = this.n;
            if (str == null || !str.equals(me4Var.a) || uptimeMillis - me4Var.b >= 1000) {
                me4Var.a = str;
                me4Var.b = uptimeMillis;
                if ("iv".equals(b3)) {
                    final String uri = v11.C(Uri.parse(str)).toString();
                    vj2 vj2Var = ee4.g;
                    Runnable runnable = new Runnable(this) { // from class: x02
                        public final /* synthetic */ z02 b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            switch (b) {
                                case 0:
                                    this.b.a(db7Var, "open_iv", null, uri, false);
                                    break;
                                default:
                                    this.b.a(db7Var, "open_link", uri, null, false);
                                    break;
                            }
                        }
                    };
                    vj2Var.b = str;
                    vj2Var.c = runnable;
                    return;
                }
                if (!"external".equals(b3)) {
                    a(db7Var, "open_link", b3, null, false);
                    return;
                }
                vj2 vj2Var2 = ee4.g;
                Runnable runnable2 = new Runnable(this) { // from class: x02
                    public final /* synthetic */ z02 b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        switch (b2) {
                            case 0:
                                this.b.a(db7Var, "open_iv", null, b3, false);
                                break;
                            default:
                                this.b.a(db7Var, "open_link", b3, null, false);
                                break;
                        }
                    }
                };
                vj2Var2.b = str;
                vj2Var2.c = runnable2;
            }
        }
    }

    public final void c(gw1 gw1Var, long j, ViewGroup viewGroup, es1 es1Var) {
        this.r = gw1Var;
        this.w = j;
        this.E = viewGroup;
        this.F = es1Var;
        this.h = new ne4(new wu3((byte) 23), new yd4(ee4.i(gw1Var.getCurrentAccount()), (byte) 0));
        boolean V = bf2.V(gw1Var.e);
        this.x = V;
        String str = j == ilc.h(gw1Var.getCurrentAccount()).e() ? "saved" : j > 0 ? wlc.v(gw1Var.h()) ? "bot" : "chat" : V ? "channel" : gw1Var.v4 ? "discussion" : "group";
        this.y = str;
        if (str.equals("saved")) {
            return;
        }
        this.G = new de4(gw1Var.getCurrentAccount(), this.y);
    }

    public final int d(ya7 ya7Var) {
        ArrayList arrayList = ya7Var.d;
        int size = arrayList.size();
        int i = ConnectionsManager.DEFAULT_DATACENTER_ID;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            long[] g = g((db7) obj);
            if (g != null) {
                i = (int) Math.min(i, g[1]);
            }
        }
        return i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v28 */
    /* JADX WARN: Type inference failed for: r9v4 */
    /* JADX WARN: Type inference failed for: r9v5, types: [yd2] */
    public final void e() {
        LongSparseArray longSparseArray;
        int i;
        int i2;
        float f;
        View view;
        byte b;
        long f1;
        ya7 ya7Var;
        yd2 yd2Var;
        ya7 ya7Var2;
        int i3;
        ya7 ya7Var3;
        int i4;
        float[] fArr;
        float f2;
        int i5;
        int i6;
        int i7;
        yd2 yd2Var2;
        if (this.E == null || this.F == null || this.G == null) {
            return;
        }
        gw1 gw1Var = this.r;
        long[] jArr = null;
        if (gw1Var.Kb != null) {
            int currentAccount = gw1Var.getCurrentAccount();
            gw1 gw1Var2 = this.r;
            c01 c01Var = gw1Var2.Kb;
            if (((HashMap) ee4.a.b).get(Integer.valueOf(currentAccount)) != gw1Var2 || ee4.c > c01Var.b) {
                this.r.Kb = null;
            }
        }
        LongSparseArray longSparseArray2 = this.e;
        longSparseArray2.clear();
        int childCount = this.F.getChildCount();
        char c = 0;
        int i8 = 0;
        while (i8 < childCount) {
            View childAt = this.F.getChildAt(i8);
            ?? r9 = childAt instanceof yd2 ? (yd2) childAt : jArr;
            db7 messageObject = r9 != 0 ? r9.getMessageObject() : jArr;
            long[] g = (messageObject == null || db7.B0(messageObject.k) != this.w) ? jArr : g(messageObject);
            if (g != null) {
                ViewGroup viewGroup = this.E;
                RectF rectF = this.d;
                if (ktc.c(childAt, viewGroup, rectF)) {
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
                    y02 y02Var = (y02) longSparseArray2.get(f1);
                    if (y02Var == null) {
                        long f12 = j != 0 ? j : messageObject.f1();
                        y02 y02Var2 = new y02();
                        longSparseArray2.put(f12, y02Var2);
                        y02Var2.a.set(rectF);
                        y02Var2.c = j;
                        y02Var2.d = g[c];
                        y02Var2.e = messageObject.f1();
                        y02Var = y02Var2;
                    }
                    HashMap hashMap = y02Var.j;
                    y02Var.a.union(rectF);
                    y02Var.f = (int) Math.min(y02Var.f, g[b]);
                    ya7 currentMessagesGroup = r9.getCurrentMessagesGroup();
                    va7 currentPosition = r9.getCurrentPosition();
                    if (j != 0) {
                        if (y02Var.i == null) {
                            ArrayList arrayList = new ArrayList();
                            wo6 wo6Var = this.r.P6;
                            int i9 = 0;
                            yd2 yd2Var3 = r9;
                            while (i9 < wo6Var.m()) {
                                ya7 ya7Var4 = (ya7) wo6Var.n(i9);
                                if (arrayList.contains(ya7Var4) || ya7Var4.d.isEmpty()) {
                                    i7 = childCount;
                                    yd2Var2 = yd2Var3;
                                } else {
                                    i7 = childCount;
                                    yd2Var2 = yd2Var3;
                                    if (((db7) ya7Var4.d.get(0)).k.grouped_id == y02Var.c) {
                                        arrayList.add(ya7Var4);
                                    }
                                }
                                i9++;
                                childCount = i7;
                                yd2Var3 = yd2Var2;
                            }
                            i = childCount;
                            yd2Var = yd2Var3;
                            if (currentMessagesGroup != null && !currentMessagesGroup.d.isEmpty() && !arrayList.contains(currentMessagesGroup)) {
                                arrayList.add(currentMessagesGroup);
                            }
                            y02Var.i = new float[0];
                            if (!arrayList.isEmpty()) {
                                Collections.sort(arrayList, new s01(this, b));
                                y02Var.f = Math.min(y02Var.f, d((ya7) arrayList.get(0)));
                                int size = arrayList.size();
                                int i10 = 0;
                                float f3 = 1.0f;
                                while (i10 < size) {
                                    Object obj = arrayList.get(i10);
                                    i10++;
                                    ArrayList arrayList2 = ((ya7) obj).e;
                                    int size2 = arrayList2.size();
                                    int i11 = 0;
                                    while (i11 < size2) {
                                        Object obj2 = arrayList2.get(i11);
                                        i11++;
                                        int i12 = size;
                                        float f4 = ((va7) obj2).s;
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
                                    ya7 ya7Var5 = (ya7) obj3;
                                    int length = y02Var.i.length;
                                    hashMap.put(ya7Var5, Integer.valueOf(length));
                                    ArrayList arrayList3 = ya7Var5.e;
                                    if (arrayList3.isEmpty()) {
                                        i3 = size3;
                                        ya7Var3 = currentMessagesGroup;
                                        float[] copyOf = Arrays.copyOf(y02Var.i, length + 1);
                                        y02Var.i = copyOf;
                                        db7 db7Var = (db7) ya7Var5.d.get(0);
                                        if (db7Var.W2() || db7Var.K3()) {
                                            fArr = copyOf;
                                            i4 = i8;
                                            f2 = 100.0f;
                                        } else {
                                            fArr = copyOf;
                                            i4 = i8;
                                            TLRPC.PhotoSize x = xf4.x(db7Var.p0, bm.a1(false), false, null, false);
                                            f2 = ((x == null || (i5 = x.w) <= 0 || (i6 = x.h) <= 0) ? 1.0f : Math.min(1.0f, (i6 * 0.98280096f) / i5)) * f3;
                                        }
                                        fArr[length] = f2;
                                    } else {
                                        i3 = size3;
                                        ya7Var3 = currentMessagesGroup;
                                        i4 = i8;
                                    }
                                    int size4 = arrayList3.size();
                                    int i14 = 0;
                                    while (i14 < size4) {
                                        Object obj4 = arrayList3.get(i14);
                                        i14++;
                                        int i15 = ((va7) obj4).d + length;
                                        float[] fArr2 = y02Var.i;
                                        int i16 = size4;
                                        if (i15 >= fArr2.length) {
                                            y02Var.i = Arrays.copyOf(fArr2, i15 + 1);
                                        }
                                        size4 = i16;
                                    }
                                    int size5 = arrayList3.size();
                                    int i17 = 0;
                                    while (i17 < size5) {
                                        Object obj5 = arrayList3.get(i17);
                                        i17++;
                                        va7 va7Var = (va7) obj5;
                                        int i18 = va7Var.c;
                                        int i19 = size5;
                                        while (true) {
                                            if (i18 <= va7Var.d) {
                                                float[] fArr3 = y02Var.i;
                                                int i20 = length + i18;
                                                float f5 = fArr3[i20];
                                                int i21 = i17;
                                                float f6 = va7Var.f;
                                                float f7 = va7Var.s;
                                                if (f7 <= f) {
                                                    f7 = 1.0f;
                                                }
                                                fArr3[i20] = Math.max(f5, (f7 * f6) / ((r2 - va7Var.c) + 1));
                                                i18++;
                                                i17 = i21;
                                            }
                                        }
                                        size5 = i19;
                                    }
                                    size3 = i3;
                                    currentMessagesGroup = ya7Var3;
                                    i8 = i4;
                                }
                            }
                            ya7Var = currentMessagesGroup;
                            i2 = i8;
                        } else {
                            i = childCount;
                            ya7Var = currentMessagesGroup;
                            i2 = i8;
                            yd2Var = r9;
                        }
                        if (ya7Var == null) {
                            int f13 = messageObject.f1();
                            Iterator it = hashMap.keySet().iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    ya7Var2 = null;
                                    break;
                                }
                                ya7 ya7Var6 = (ya7) it.next();
                                ArrayList arrayList4 = ya7Var6.d;
                                int size6 = arrayList4.size();
                                int i22 = 0;
                                while (i22 < size6) {
                                    Object obj6 = arrayList4.get(i22);
                                    i22++;
                                    if (((db7) obj6).f1() == f13) {
                                        ya7Var2 = ya7Var6;
                                        break;
                                    }
                                }
                            }
                        } else {
                            ya7Var2 = ya7Var;
                        }
                        Integer num = ya7Var2 != null ? (Integer) hashMap.get(ya7Var2) : null;
                        if (num != null && (currentPosition != null || ya7Var2.e.isEmpty())) {
                            ImageReceiver photoImage = yd2Var.getPhotoImage();
                            boolean z = !ya7Var2.i && !messageObject.W2() && !messageObject.K3() && photoImage.O0 > f && photoImage.M0 >= f && photoImage.x() <= ((float) view.getHeight());
                            float f8 = rectF.top;
                            if (z) {
                                f8 += photoImage.M0;
                            }
                            y02Var.b.union(rectF.left, f8, rectF.right, z ? photoImage.O0 + f8 : rectF.bottom);
                            y02Var.g = Math.min(y02Var.g, num.intValue() + (currentPosition != null ? currentPosition.c : (byte) 0));
                            y02Var.h = Math.max(y02Var.h, num.intValue() + (currentPosition != null ? currentPosition.d : (byte) 0));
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
            y02 y02Var3 = (y02) longSparseArray2.valueAt(i23);
            int i24 = y02Var3.h;
            RectF rectF2 = y02Var3.a;
            if (i24 >= 0) {
                float f9 = rectF2.top;
                float f10 = rectF2.bottom;
                RectF rectF3 = y02Var3.b;
                float f11 = rectF3.top;
                float f14 = rectF3.bottom;
                float[] fArr4 = y02Var3.i;
                int i25 = y02Var3.g;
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
            long j2 = y02Var3.d;
            int i27 = y02Var3.f;
            long j3 = y02Var3.c;
            float f19 = rectF2.top;
            float f20 = rectF2.bottom;
            RectF rectF4 = this.c;
            float f21 = rectF4.top;
            float f22 = rectF4.bottom;
            c01 c01Var2 = this.r.Kb;
            ge4 a = owe.a(j2, i27, j3, f19, f20, f21, f22, c01Var2 != null ? c01Var2.a(i27, j3) : null);
            if (a != null) {
                if (!this.x) {
                    a.a = this.w;
                    a.b = y02Var3.e;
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
        de4 de4Var = this.G;
        if (de4Var != null) {
            de4Var.a.e();
        }
        this.h.d(SystemClock.uptimeMillis());
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final long[] g(db7 db7Var) {
        long j;
        TLRPC.MessageFwdHeader messageFwdHeader = db7Var.k.fwd_from;
        if (messageFwdHeader != null) {
            TLRPC.Peer peer = messageFwdHeader.from_id;
            if (peer instanceof TLRPC.TL_peerChannel) {
                j = peer.channel_id;
                if (db7Var.f1() > 0) {
                    boolean z = this.x;
                    long j2 = this.w;
                    int f1 = db7Var.f1();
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
        if (db7Var.f1() > 0) {
        }
        return null;
    }

    public final void h(long j) {
        if (this.I) {
            return;
        }
        this.I = true;
        bm.g3(this.f, j);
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
        bm.r(this.f);
        this.I = false;
        de4 de4Var = this.G;
        if (de4Var != null) {
            de4Var.a.b(false);
        }
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        if (!this.a) {
            return;
        }
        canvas.drawRect(this.c, gyb.Am);
        int i = 0;
        while (true) {
            LongSparseArray longSparseArray = this.e;
            if (i >= longSparseArray.size()) {
                return;
            }
            canvas.drawRect(((y02) longSparseArray.valueAt(i)).a, gyb.Bm);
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
