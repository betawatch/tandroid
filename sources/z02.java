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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class z02 extends View implements ViewTreeObserver.OnPreDrawListener, ViewTreeObserver.OnScrollChangedListener, ViewTreeObserver.OnGlobalLayoutListener {
    public ViewGroup E;
    public fs1 F;
    public md4 G;
    public boolean H;
    public boolean I;
    public ViewTreeObserver J;
    public final boolean a;
    public final RectF b;
    public final RectF c;
    public final RectF d;
    public final LongSparseArray e;
    public final jp1 f;
    public wd4 h;
    public final vd4 n;
    public hw1 r;
    public ca7 s;
    public long w;
    public boolean x;
    public String y;

    public z02(Context context) {
        super(context);
        this.b = new RectF();
        this.c = new RectF();
        this.d = new RectF();
        this.e = new LongSparseArray();
        this.f = new jp1(this, (byte) 20);
        this.n = new vd4();
        this.a = uma.b1;
    }

    public final void a(ca7 ca7Var, String str, String str2, String str3, boolean z) {
        ca7 ca7Var2 = ca7Var;
        long[] g = (ca7Var2 == null || ca7.B0(ca7Var2.k) != this.w) ? null : g(ca7Var);
        if (g == null) {
            return;
        }
        long j = ca7Var2.k.grouped_id;
        boolean z2 = true;
        int i = (int) g[1];
        vn6 vn6Var = this.r.P6;
        int i2 = i;
        for (int i3 = 0; j != 0 && i3 < vn6Var.m(); i3++) {
            x97 x97Var = (x97) vn6Var.n(i3);
            if (!x97Var.d.isEmpty() && ((ca7) x97Var.d.get(0)).k.grouped_id == j) {
                i2 = Math.min(i2, d(x97Var));
            }
        }
        TLRPC.Chat M0 = li7.s1(this.r.getCurrentAccount()).M0(Long.valueOf(-g[0]));
        long j2 = 0;
        long j3 = g[0];
        if (M0 != null && !M0.min) {
            j2 = M0.access_hash;
        }
        String str4 = this.y;
        c01 c01Var = this.r.Lb;
        qd4 qd4Var = new qd4(j3, j2, i2, str, str2, str4, c01Var != null ? c01Var.a(i2, j) : null, nd4.g(this.r.getCurrentAccount()), Utilities.b.nextLong());
        if (!this.x) {
            qd4Var.k = this.w;
            qd4Var.l = ca7Var2.f1();
        }
        if (!z) {
            ca7Var2 = null;
        }
        this.s = ca7Var2;
        wd4 wd4Var = this.h;
        boolean equals = str.equals("open_media");
        if (!z && (!PhotoViewer.C0() || !PhotoViewer.r0().V0())) {
            z2 = false;
        }
        wd4Var.a(qd4Var, equals, z2);
        nd4.c(this.r.getCurrentAccount(), qd4Var, str3);
        h(100L);
    }

    public final void b(final ca7 ca7Var, String str) {
        final byte b = 0;
        final byte b2 = 1;
        final String b3 = due.b(str, str != null && v11.h(str));
        if (b3 != null) {
            long uptimeMillis = SystemClock.uptimeMillis();
            vd4 vd4Var = this.n;
            if (str == null || !str.equals(vd4Var.a) || uptimeMillis - vd4Var.b >= 1000) {
                vd4Var.a = str;
                vd4Var.b = uptimeMillis;
                if ("iv".equals(b3)) {
                    final String uri = v11.C(Uri.parse(str)).toString();
                    jj2 jj2Var = nd4.g;
                    Runnable runnable = new Runnable(this) { // from class: x02
                        public final /* synthetic */ z02 b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            switch (b) {
                                case 0:
                                    this.b.a(ca7Var, "open_iv", null, uri, false);
                                    break;
                                default:
                                    this.b.a(ca7Var, "open_link", uri, null, false);
                                    break;
                            }
                        }
                    };
                    jj2Var.b = str;
                    jj2Var.c = runnable;
                    return;
                }
                if (!"external".equals(b3)) {
                    a(ca7Var, "open_link", b3, null, false);
                    return;
                }
                jj2 jj2Var2 = nd4.g;
                Runnable runnable2 = new Runnable(this) { // from class: x02
                    public final /* synthetic */ z02 b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        switch (b2) {
                            case 0:
                                this.b.a(ca7Var, "open_iv", null, b3, false);
                                break;
                            default:
                                this.b.a(ca7Var, "open_link", b3, null, false);
                                break;
                        }
                    }
                };
                jj2Var2.b = str;
                jj2Var2.c = runnable2;
            }
        }
    }

    public final void c(hw1 hw1Var, long j, ViewGroup viewGroup, fs1 fs1Var) {
        this.r = hw1Var;
        this.w = j;
        this.E = viewGroup;
        this.F = fs1Var;
        this.h = new wd4(new fu3((byte) 23), new hd4(nd4.i(hw1Var.getCurrentAccount()), (byte) 0));
        boolean V = ve2.V(hw1Var.e);
        this.x = V;
        String str = j == djc.h(hw1Var.getCurrentAccount()).e() ? "saved" : j > 0 ? rjc.v(hw1Var.i()) ? "bot" : "chat" : V ? "channel" : hw1Var.v4 ? "discussion" : "group";
        this.y = str;
        if (str.equals("saved")) {
            return;
        }
        this.G = new md4(hw1Var.getCurrentAccount(), this.y);
    }

    public final int d(x97 x97Var) {
        ArrayList arrayList = x97Var.d;
        int size = arrayList.size();
        int i = ConnectionsManager.DEFAULT_DATACENTER_ID;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            long[] g = g((ca7) obj);
            if (g != null) {
                i = (int) Math.min(i, g[1]);
            }
        }
        return i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v28 */
    /* JADX WARN: Type inference failed for: r9v4 */
    /* JADX WARN: Type inference failed for: r9v5, types: [td2] */
    public final void e() {
        LongSparseArray longSparseArray;
        int i;
        int i2;
        float f;
        View view;
        byte b;
        long f1;
        x97 x97Var;
        td2 td2Var;
        x97 x97Var2;
        int i3;
        x97 x97Var3;
        int i4;
        float[] fArr;
        float f2;
        int i5;
        int i6;
        int i7;
        td2 td2Var2;
        if (this.E == null || this.F == null || this.G == null) {
            return;
        }
        hw1 hw1Var = this.r;
        long[] jArr = null;
        if (hw1Var.Lb != null) {
            int currentAccount = hw1Var.getCurrentAccount();
            hw1 hw1Var2 = this.r;
            c01 c01Var = hw1Var2.Lb;
            if (((HashMap) nd4.a.b).get(Integer.valueOf(currentAccount)) != hw1Var2 || nd4.c > c01Var.b) {
                this.r.Lb = null;
            }
        }
        LongSparseArray longSparseArray2 = this.e;
        longSparseArray2.clear();
        int childCount = this.F.getChildCount();
        char c = 0;
        int i8 = 0;
        while (i8 < childCount) {
            View childAt = this.F.getChildAt(i8);
            ?? r9 = childAt instanceof td2 ? (td2) childAt : jArr;
            ca7 messageObject = r9 != 0 ? r9.getMessageObject() : jArr;
            long[] g = (messageObject == null || ca7.B0(messageObject.k) != this.w) ? jArr : g(messageObject);
            if (g != null) {
                ViewGroup viewGroup = this.E;
                RectF rectF = this.d;
                if (frc.c(childAt, viewGroup, rectF)) {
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
                    x97 currentMessagesGroup = r9.getCurrentMessagesGroup();
                    u97 currentPosition = r9.getCurrentPosition();
                    if (j != 0) {
                        if (y02Var.i == null) {
                            ArrayList arrayList = new ArrayList();
                            vn6 vn6Var = this.r.P6;
                            int i9 = 0;
                            td2 td2Var3 = r9;
                            while (i9 < vn6Var.m()) {
                                x97 x97Var4 = (x97) vn6Var.n(i9);
                                if (arrayList.contains(x97Var4) || x97Var4.d.isEmpty()) {
                                    i7 = childCount;
                                    td2Var2 = td2Var3;
                                } else {
                                    i7 = childCount;
                                    td2Var2 = td2Var3;
                                    if (((ca7) x97Var4.d.get(0)).k.grouped_id == y02Var.c) {
                                        arrayList.add(x97Var4);
                                    }
                                }
                                i9++;
                                childCount = i7;
                                td2Var3 = td2Var2;
                            }
                            i = childCount;
                            td2Var = td2Var3;
                            if (currentMessagesGroup != null && !currentMessagesGroup.d.isEmpty() && !arrayList.contains(currentMessagesGroup)) {
                                arrayList.add(currentMessagesGroup);
                            }
                            y02Var.i = new float[0];
                            if (!arrayList.isEmpty()) {
                                Collections.sort(arrayList, new s01(this, b));
                                y02Var.f = Math.min(y02Var.f, d((x97) arrayList.get(0)));
                                int size = arrayList.size();
                                int i10 = 0;
                                float f3 = 1.0f;
                                while (i10 < size) {
                                    Object obj = arrayList.get(i10);
                                    i10++;
                                    ArrayList arrayList2 = ((x97) obj).e;
                                    int size2 = arrayList2.size();
                                    int i11 = 0;
                                    while (i11 < size2) {
                                        Object obj2 = arrayList2.get(i11);
                                        i11++;
                                        int i12 = size;
                                        float f4 = ((u97) obj2).s;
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
                                    x97 x97Var5 = (x97) obj3;
                                    int length = y02Var.i.length;
                                    hashMap.put(x97Var5, Integer.valueOf(length));
                                    ArrayList arrayList3 = x97Var5.e;
                                    if (arrayList3.isEmpty()) {
                                        i3 = size3;
                                        x97Var3 = currentMessagesGroup;
                                        float[] copyOf = Arrays.copyOf(y02Var.i, length + 1);
                                        y02Var.i = copyOf;
                                        ca7 ca7Var = (ca7) x97Var5.d.get(0);
                                        if (ca7Var.V2() || ca7Var.J3()) {
                                            fArr = copyOf;
                                            i4 = i8;
                                            f2 = 100.0f;
                                        } else {
                                            fArr = copyOf;
                                            i4 = i8;
                                            TLRPC.PhotoSize x = gf4.x(ca7Var.p0, am.a1(false), false, null, false);
                                            f2 = ((x == null || (i5 = x.w) <= 0 || (i6 = x.h) <= 0) ? 1.0f : Math.min(1.0f, (i6 * 0.98280096f) / i5)) * f3;
                                        }
                                        fArr[length] = f2;
                                    } else {
                                        i3 = size3;
                                        x97Var3 = currentMessagesGroup;
                                        i4 = i8;
                                    }
                                    int size4 = arrayList3.size();
                                    int i14 = 0;
                                    while (i14 < size4) {
                                        Object obj4 = arrayList3.get(i14);
                                        i14++;
                                        int i15 = ((u97) obj4).d + length;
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
                                        u97 u97Var = (u97) obj5;
                                        int i18 = u97Var.c;
                                        int i19 = size5;
                                        while (true) {
                                            if (i18 <= u97Var.d) {
                                                float[] fArr3 = y02Var.i;
                                                int i20 = length + i18;
                                                float f5 = fArr3[i20];
                                                int i21 = i17;
                                                float f6 = u97Var.f;
                                                float f7 = u97Var.s;
                                                if (f7 <= f) {
                                                    f7 = 1.0f;
                                                }
                                                fArr3[i20] = Math.max(f5, (f7 * f6) / ((r2 - u97Var.c) + 1));
                                                i18++;
                                                i17 = i21;
                                            }
                                        }
                                        size5 = i19;
                                    }
                                    size3 = i3;
                                    currentMessagesGroup = x97Var3;
                                    i8 = i4;
                                }
                            }
                            x97Var = currentMessagesGroup;
                            i2 = i8;
                        } else {
                            i = childCount;
                            x97Var = currentMessagesGroup;
                            i2 = i8;
                            td2Var = r9;
                        }
                        if (x97Var == null) {
                            int f13 = messageObject.f1();
                            Iterator it = hashMap.keySet().iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    x97Var2 = null;
                                    break;
                                }
                                x97 x97Var6 = (x97) it.next();
                                ArrayList arrayList4 = x97Var6.d;
                                int size6 = arrayList4.size();
                                int i22 = 0;
                                while (i22 < size6) {
                                    Object obj6 = arrayList4.get(i22);
                                    i22++;
                                    if (((ca7) obj6).f1() == f13) {
                                        x97Var2 = x97Var6;
                                        break;
                                    }
                                }
                            }
                        } else {
                            x97Var2 = x97Var;
                        }
                        Integer num = x97Var2 != null ? (Integer) hashMap.get(x97Var2) : null;
                        if (num != null && (currentPosition != null || x97Var2.e.isEmpty())) {
                            ImageReceiver photoImage = td2Var.getPhotoImage();
                            boolean z = !x97Var2.i && !messageObject.V2() && !messageObject.J3() && photoImage.O0 > f && photoImage.M0 >= f && photoImage.x() <= ((float) view.getHeight());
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
            c01 c01Var2 = this.r.Lb;
            pd4 a = due.a(j2, i27, j3, f19, f20, f21, f22, c01Var2 != null ? c01Var2.a(i27, j3) : null);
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
        md4 md4Var = this.G;
        if (md4Var != null) {
            md4Var.a.e();
        }
        this.h.d(SystemClock.uptimeMillis());
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final long[] g(ca7 ca7Var) {
        long j;
        TLRPC.MessageFwdHeader messageFwdHeader = ca7Var.k.fwd_from;
        if (messageFwdHeader != null) {
            TLRPC.Peer peer = messageFwdHeader.from_id;
            if (peer instanceof TLRPC.TL_peerChannel) {
                j = peer.channel_id;
                if (ca7Var.f1() > 0) {
                    boolean z = this.x;
                    long j2 = this.w;
                    int f1 = ca7Var.f1();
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
        if (ca7Var.f1() > 0) {
        }
        return null;
    }

    public final void h(long j) {
        if (this.I) {
            return;
        }
        this.I = true;
        am.g3(this.f, j);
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
        am.r(this.f);
        this.I = false;
        md4 md4Var = this.G;
        if (md4Var != null) {
            md4Var.a.b(false);
        }
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        if (!this.a) {
            return;
        }
        canvas.drawRect(this.c, jwb.Gm);
        int i = 0;
        while (true) {
            LongSparseArray longSparseArray = this.e;
            if (i >= longSparseArray.size()) {
                return;
            }
            canvas.drawRect(((y02) longSparseArray.valueAt(i)).a, jwb.Hm);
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
