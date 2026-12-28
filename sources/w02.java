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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class w02 extends View implements ViewTreeObserver.OnPreDrawListener, ViewTreeObserver.OnScrollChangedListener, ViewTreeObserver.OnGlobalLayoutListener {
    public ViewGroup H;
    public cs1 I;
    public te4 J;
    public boolean K;
    public boolean L;
    public ViewTreeObserver M;
    public final boolean a;
    public final RectF b;
    public final RectF c;
    public final RectF d;
    public final LongSparseArray e;
    public final ep1 f;
    public ef4 h;
    public final df4 n;
    public yv1 r;
    public xa7 s;
    public long w;
    public boolean x;
    public String y;

    public w02(Context context) {
        super(context);
        this.b = new RectF();
        this.c = new RectF();
        this.d = new RectF();
        this.e = new LongSparseArray();
        this.f = new ep1(this, (byte) 22);
        this.n = new df4();
        this.a = fna.c1;
    }

    public final void a(xa7 xa7Var, String str, String str2, String str3, boolean z) {
        xa7 xa7Var2 = xa7Var;
        long[] g = (xa7Var2 == null || xa7.E0(xa7Var2.k) != this.w) ? null : g(xa7Var);
        if (g == null) {
            return;
        }
        long j = xa7Var2.k.grouped_id;
        boolean z2 = true;
        int i = (int) g[1];
        xo6 xo6Var = this.r.U6;
        int i2 = i;
        for (int i3 = 0; j != 0 && i3 < xo6Var.m(); i3++) {
            ra7 ra7Var = (ra7) xo6Var.n(i3);
            if (!ra7Var.d.isEmpty() && ((xa7) ra7Var.d.get(0)).k.grouped_id == j) {
                i2 = Math.min(i2, d(ra7Var));
            }
        }
        tub O0 = gj7.w1(this.r.getCurrentAccount()).O0(Long.valueOf(-g[0]));
        long j2 = 0;
        long j3 = g[0];
        if (O0 != null && !O0.min) {
            j2 = O0.access_hash;
        }
        String str4 = this.y;
        j01 j01Var = this.r.Rb;
        xe4 xe4Var = new xe4(j3, j2, i2, str, str2, str4, j01Var != null ? j01Var.a(i2, j) : null, ue4.g(this.r.getCurrentAccount()), Utilities.b.nextLong());
        if (!this.x) {
            xe4Var.k = this.w;
            xe4Var.l = xa7Var2.j1();
        }
        if (!z) {
            xa7Var2 = null;
        }
        this.s = xa7Var2;
        ef4 ef4Var = this.h;
        boolean equals = str.equals("open_media");
        if (!z && (!PhotoViewer.D0() || !PhotoViewer.s0().W0())) {
            z2 = false;
        }
        ef4Var.a(xe4Var, equals, z2);
        ue4.c(this.r.getCurrentAccount(), xe4Var, str3);
        h(100L);
    }

    public final void b(final xa7 xa7Var, String str) {
        final byte b = 0;
        final byte b2 = 1;
        final String b3 = ukh.b(str, str != null && e21.h(str));
        if (b3 != null) {
            long uptimeMillis = SystemClock.uptimeMillis();
            df4 df4Var = this.n;
            if (str == null || !str.equals(df4Var.a) || uptimeMillis - df4Var.b >= 1000) {
                df4Var.a = str;
                df4Var.b = uptimeMillis;
                if ("iv".equals(b3)) {
                    final String uri = e21.C(Uri.parse(str)).toString();
                    dy3 dy3Var = ue4.h;
                    Runnable runnable = new Runnable(this) { // from class: u02
                        public final /* synthetic */ w02 b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            switch (b) {
                                case 0:
                                    this.b.a(xa7Var, "open_iv", null, uri, false);
                                    break;
                                default:
                                    this.b.a(xa7Var, "open_link", uri, null, false);
                                    break;
                            }
                        }
                    };
                    dy3Var.b = str;
                    dy3Var.c = runnable;
                    return;
                }
                if (!"external".equals(b3)) {
                    a(xa7Var, "open_link", b3, null, false);
                    return;
                }
                dy3 dy3Var2 = ue4.h;
                Runnable runnable2 = new Runnable(this) { // from class: u02
                    public final /* synthetic */ w02 b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        switch (b2) {
                            case 0:
                                this.b.a(xa7Var, "open_iv", null, b3, false);
                                break;
                            default:
                                this.b.a(xa7Var, "open_link", b3, null, false);
                                break;
                        }
                    }
                };
                dy3Var2.b = str;
                dy3Var2.c = runnable2;
            }
        }
    }

    public final void c(yv1 yv1Var, long j, ViewGroup viewGroup, cs1 cs1Var) {
        this.r = yv1Var;
        this.w = j;
        this.H = viewGroup;
        this.I = cs1Var;
        this.h = new ef4(new as3((byte) 28), new kd3(ue4.i(yv1Var.getCurrentAccount()), (byte) 1));
        boolean V = pe2.V(yv1Var.e);
        this.x = V;
        String str = j == b6f.h(yv1Var.getCurrentAccount()).e() ? "saved" : j > 0 ? n6f.v(yv1Var.i()) ? "bot" : "chat" : V ? "channel" : yv1Var.z4 ? "discussion" : "group";
        this.y = str;
        if (str.equals("saved")) {
            return;
        }
        this.J = new te4(yv1Var.getCurrentAccount(), this.y);
    }

    public final int d(ra7 ra7Var) {
        ArrayList arrayList = ra7Var.d;
        int size = arrayList.size();
        int i = ConnectionsManager.DEFAULT_DATACENTER_ID;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            long[] g = g((xa7) obj);
            if (g != null) {
                i = (int) Math.min(i, g[1]);
            }
        }
        return i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v28 */
    /* JADX WARN: Type inference failed for: r9v4 */
    /* JADX WARN: Type inference failed for: r9v5, types: [od2] */
    public final void e() {
        LongSparseArray longSparseArray;
        int i;
        int i2;
        float f;
        View view;
        byte b;
        long j1;
        ra7 ra7Var;
        od2 od2Var;
        ra7 ra7Var2;
        int i3;
        ra7 ra7Var3;
        int i4;
        float[] fArr;
        float f2;
        int i5;
        int i6;
        int i7;
        od2 od2Var2;
        if (this.H == null || this.I == null || this.J == null) {
            return;
        }
        yv1 yv1Var = this.r;
        long[] jArr = null;
        if (yv1Var.Rb != null) {
            int currentAccount = yv1Var.getCurrentAccount();
            yv1 yv1Var2 = this.r;
            j01 j01Var = yv1Var2.Rb;
            if (ue4.a.a.get(Integer.valueOf(currentAccount)) != yv1Var2 || ue4.c > j01Var.b) {
                this.r.Rb = null;
            }
        }
        LongSparseArray longSparseArray2 = this.e;
        longSparseArray2.clear();
        int childCount = this.I.getChildCount();
        char c = 0;
        int i8 = 0;
        while (i8 < childCount) {
            View childAt = this.I.getChildAt(i8);
            ?? r9 = childAt instanceof od2 ? (od2) childAt : jArr;
            xa7 messageObject = r9 != 0 ? r9.getMessageObject() : jArr;
            long[] g = (messageObject == null || xa7.E0(messageObject.k) != this.w) ? jArr : g(messageObject);
            if (g != null) {
                ViewGroup viewGroup = this.H;
                RectF rectF = this.d;
                if (wff.c(childAt, viewGroup, rectF)) {
                    long j = messageObject.k.grouped_id;
                    if (j != 0) {
                        view = childAt;
                        j1 = j;
                        f = 0.0f;
                        b = 1;
                    } else {
                        f = 0.0f;
                        view = childAt;
                        b = 1;
                        j1 = messageObject.j1();
                    }
                    v02 v02Var = (v02) longSparseArray2.get(j1);
                    if (v02Var == null) {
                        long j12 = j != 0 ? j : messageObject.j1();
                        v02 v02Var2 = new v02();
                        longSparseArray2.put(j12, v02Var2);
                        v02Var2.a.set(rectF);
                        v02Var2.c = j;
                        v02Var2.d = g[c];
                        v02Var2.e = messageObject.j1();
                        v02Var = v02Var2;
                    }
                    HashMap hashMap = v02Var.j;
                    v02Var.a.union(rectF);
                    v02Var.f = (int) Math.min(v02Var.f, g[b]);
                    ra7 currentMessagesGroup = r9.getCurrentMessagesGroup();
                    oa7 currentPosition = r9.getCurrentPosition();
                    if (j != 0) {
                        if (v02Var.i == null) {
                            ArrayList arrayList = new ArrayList();
                            xo6 xo6Var = this.r.U6;
                            int i9 = 0;
                            od2 od2Var3 = r9;
                            while (i9 < xo6Var.m()) {
                                ra7 ra7Var4 = (ra7) xo6Var.n(i9);
                                if (arrayList.contains(ra7Var4) || ra7Var4.d.isEmpty()) {
                                    i7 = childCount;
                                    od2Var2 = od2Var3;
                                } else {
                                    i7 = childCount;
                                    od2Var2 = od2Var3;
                                    if (((xa7) ra7Var4.d.get(0)).k.grouped_id == v02Var.c) {
                                        arrayList.add(ra7Var4);
                                    }
                                }
                                i9++;
                                childCount = i7;
                                od2Var3 = od2Var2;
                            }
                            i = childCount;
                            od2Var = od2Var3;
                            if (currentMessagesGroup != null && !currentMessagesGroup.d.isEmpty() && !arrayList.contains(currentMessagesGroup)) {
                                arrayList.add(currentMessagesGroup);
                            }
                            v02Var.i = new float[0];
                            if (!arrayList.isEmpty()) {
                                Collections.sort(arrayList, new a11(this, b));
                                v02Var.f = Math.min(v02Var.f, d((ra7) arrayList.get(0)));
                                int size = arrayList.size();
                                int i10 = 0;
                                float f3 = 1.0f;
                                while (i10 < size) {
                                    Object obj = arrayList.get(i10);
                                    i10++;
                                    ArrayList arrayList2 = ((ra7) obj).e;
                                    int size2 = arrayList2.size();
                                    int i11 = 0;
                                    while (i11 < size2) {
                                        Object obj2 = arrayList2.get(i11);
                                        i11++;
                                        int i12 = size;
                                        float f4 = ((oa7) obj2).s;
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
                                    ra7 ra7Var5 = (ra7) obj3;
                                    int length = v02Var.i.length;
                                    hashMap.put(ra7Var5, Integer.valueOf(length));
                                    ArrayList arrayList3 = ra7Var5.e;
                                    if (arrayList3.isEmpty()) {
                                        i3 = size3;
                                        ra7Var3 = currentMessagesGroup;
                                        float[] copyOf = Arrays.copyOf(v02Var.i, length + 1);
                                        v02Var.i = copyOf;
                                        xa7 xa7Var = (xa7) ra7Var5.d.get(0);
                                        if (xa7Var.h3() || xa7Var.V3()) {
                                            fArr = copyOf;
                                            i4 = i8;
                                            f2 = 100.0f;
                                        } else {
                                            fArr = copyOf;
                                            i4 = i8;
                                            TLRPC.PhotoSize y = og4.y(xa7Var.p0, nm.b1(false), false, null, false);
                                            f2 = ((y == null || (i5 = y.w) <= 0 || (i6 = y.h) <= 0) ? 1.0f : Math.min(1.0f, (i6 * 0.98280096f) / i5)) * f3;
                                        }
                                        fArr[length] = f2;
                                    } else {
                                        i3 = size3;
                                        ra7Var3 = currentMessagesGroup;
                                        i4 = i8;
                                    }
                                    int size4 = arrayList3.size();
                                    int i14 = 0;
                                    while (i14 < size4) {
                                        Object obj4 = arrayList3.get(i14);
                                        i14++;
                                        int i15 = ((oa7) obj4).d + length;
                                        float[] fArr2 = v02Var.i;
                                        int i16 = size4;
                                        if (i15 >= fArr2.length) {
                                            v02Var.i = Arrays.copyOf(fArr2, i15 + 1);
                                        }
                                        size4 = i16;
                                    }
                                    int size5 = arrayList3.size();
                                    int i17 = 0;
                                    while (i17 < size5) {
                                        Object obj5 = arrayList3.get(i17);
                                        i17++;
                                        oa7 oa7Var = (oa7) obj5;
                                        int i18 = oa7Var.c;
                                        int i19 = size5;
                                        while (true) {
                                            if (i18 <= oa7Var.d) {
                                                float[] fArr3 = v02Var.i;
                                                int i20 = length + i18;
                                                float f5 = fArr3[i20];
                                                int i21 = i17;
                                                float f6 = oa7Var.f;
                                                float f7 = oa7Var.s;
                                                if (f7 <= f) {
                                                    f7 = 1.0f;
                                                }
                                                fArr3[i20] = Math.max(f5, (f7 * f6) / ((r2 - oa7Var.c) + 1));
                                                i18++;
                                                i17 = i21;
                                            }
                                        }
                                        size5 = i19;
                                    }
                                    size3 = i3;
                                    currentMessagesGroup = ra7Var3;
                                    i8 = i4;
                                }
                            }
                            ra7Var = currentMessagesGroup;
                            i2 = i8;
                        } else {
                            i = childCount;
                            ra7Var = currentMessagesGroup;
                            i2 = i8;
                            od2Var = r9;
                        }
                        if (ra7Var == null) {
                            int j13 = messageObject.j1();
                            Iterator it = hashMap.keySet().iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    ra7Var2 = null;
                                    break;
                                }
                                ra7 ra7Var6 = (ra7) it.next();
                                ArrayList arrayList4 = ra7Var6.d;
                                int size6 = arrayList4.size();
                                int i22 = 0;
                                while (i22 < size6) {
                                    Object obj6 = arrayList4.get(i22);
                                    i22++;
                                    if (((xa7) obj6).j1() == j13) {
                                        ra7Var2 = ra7Var6;
                                        break;
                                    }
                                }
                            }
                        } else {
                            ra7Var2 = ra7Var;
                        }
                        Integer num = ra7Var2 != null ? (Integer) hashMap.get(ra7Var2) : null;
                        if (num != null && (currentPosition != null || ra7Var2.e.isEmpty())) {
                            ImageReceiver photoImage = od2Var.getPhotoImage();
                            boolean z = !ra7Var2.i && !messageObject.h3() && !messageObject.V3() && photoImage.R0 > f && photoImage.P0 >= f && photoImage.w() <= ((float) view.getHeight());
                            float f8 = rectF.top;
                            if (z) {
                                f8 += photoImage.P0;
                            }
                            v02Var.b.union(rectF.left, f8, rectF.right, z ? photoImage.R0 + f8 : rectF.bottom);
                            v02Var.g = Math.min(v02Var.g, num.intValue() + (currentPosition != null ? currentPosition.c : (byte) 0));
                            v02Var.h = Math.max(v02Var.h, num.intValue() + (currentPosition != null ? currentPosition.d : (byte) 0));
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
            v02 v02Var3 = (v02) longSparseArray2.valueAt(i23);
            int i24 = v02Var3.h;
            RectF rectF2 = v02Var3.a;
            if (i24 >= 0) {
                float f9 = rectF2.top;
                float f10 = rectF2.bottom;
                RectF rectF3 = v02Var3.b;
                float f11 = rectF3.top;
                float f12 = rectF3.bottom;
                float[] fArr4 = v02Var3.i;
                int i25 = v02Var3.g;
                longSparseArray = longSparseArray2;
                float f13 = 0.0f;
                float f14 = 0.0f;
                float f15 = 0.0f;
                for (int i26 = 0; i26 < fArr4.length; i26++) {
                    if (i26 < i25) {
                        f14 += fArr4[i26];
                    } else if (i26 > i24) {
                        f15 += fArr4[i26];
                    } else {
                        f13 += fArr4[i26];
                    }
                }
                float f16 = f13 > 0.0f ? (f12 - f11) / f13 : 0.0f;
                float[] fArr5 = {Math.min(f9, f11 - (f14 * f16)), Math.max(f10, (f15 * f16) + f12)};
                rectF2.top = fArr5[0];
                rectF2.bottom = fArr5[1];
            } else {
                longSparseArray = longSparseArray2;
            }
            long j2 = v02Var3.d;
            int i27 = v02Var3.f;
            long j3 = v02Var3.c;
            float f17 = rectF2.top;
            float f18 = rectF2.bottom;
            RectF rectF4 = this.c;
            float f19 = rectF4.top;
            float f20 = rectF4.bottom;
            j01 j01Var2 = this.r.Rb;
            we4 a = ukh.a(j2, i27, j3, f17, f18, f19, f20, j01Var2 != null ? j01Var2.a(i27, j3) : null);
            if (a != null) {
                if (!this.x) {
                    a.a = this.w;
                    a.b = v02Var3.e;
                }
                arrayList5.add(a);
            }
            i23++;
            longSparseArray2 = longSparseArray;
        }
        this.J.a.d(arrayList5);
        if (this.a) {
            invalidate();
        }
    }

    public final void f() {
        te4 te4Var = this.J;
        if (te4Var != null) {
            te4Var.a.e();
        }
        this.h.d(SystemClock.uptimeMillis());
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final long[] g(xa7 xa7Var) {
        long j;
        hfc hfcVar = xa7Var.k.fwd_from;
        if (hfcVar != null) {
            cic cicVar = hfcVar.from_id;
            if (cicVar instanceof pic) {
                j = cicVar.channel_id;
                if (xa7Var.j1() > 0) {
                    boolean z = this.x;
                    long j2 = this.w;
                    int j1 = xa7Var.j1();
                    int i = hfcVar != null ? hfcVar.channel_post : 0;
                    if (z) {
                        return new long[]{j2, j1};
                    }
                    if (j != 0 && i != 0) {
                        return new long[]{-j, i};
                    }
                }
                return null;
            }
        }
        j = 0;
        if (xa7Var.j1() > 0) {
        }
        return null;
    }

    public final void h(long j) {
        if (this.L) {
            return;
        }
        this.L = true;
        nm.i3(this.f, j);
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ViewTreeObserver viewTreeObserver = getViewTreeObserver();
        this.M = viewTreeObserver;
        viewTreeObserver.addOnPreDrawListener(this);
        this.M.addOnGlobalLayoutListener(this);
        this.M.addOnScrollChangedListener(this);
        h(100L);
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        ViewTreeObserver viewTreeObserver = this.M;
        if (viewTreeObserver != null && viewTreeObserver.isAlive()) {
            this.M.removeOnPreDrawListener(this);
            this.M.removeOnGlobalLayoutListener(this);
            this.M.removeOnScrollChangedListener(this);
        }
        this.M = null;
        nm.r(this.f);
        this.L = false;
        te4 te4Var = this.J;
        if (te4Var != null) {
            te4Var.a.b(false);
        }
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        if (!this.a) {
            return;
        }
        canvas.drawRect(this.c, aje.Am);
        int i = 0;
        while (true) {
            LongSparseArray longSparseArray = this.e;
            if (i >= longSparseArray.size()) {
                return;
            }
            canvas.drawRect(((v02) longSparseArray.valueAt(i)).a, aje.Bm);
            i++;
        }
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        this.K = true;
    }

    @Override // android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        RectF rectF = this.b;
        this.c.set(rectF.left, rectF.top, getMeasuredWidth() - rectF.right, getMeasuredHeight() - rectF.bottom);
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        if (!this.K) {
            return true;
        }
        e();
        this.K = false;
        if (this.e.size() <= 0) {
            return true;
        }
        h(100L);
        return true;
    }

    @Override // android.view.ViewTreeObserver.OnScrollChangedListener
    public final void onScrollChanged() {
        this.K = true;
    }
}
