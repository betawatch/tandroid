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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class y22 extends View implements ViewTreeObserver.OnPreDrawListener, ViewTreeObserver.OnScrollChangedListener, ViewTreeObserver.OnGlobalLayoutListener {
    public ViewGroup H;
    public vt1 I;
    public ti4 J;
    public boolean K;
    public boolean L;
    public ViewTreeObserver M;
    public final boolean a;
    public final RectF b;
    public final RectF c;
    public final RectF d;
    public final LongSparseArray e;
    public final zq1 f;
    public ej4 h;
    public final dj4 n;
    public yx1 r;
    public fi7 s;
    public long w;
    public boolean x;
    public String y;

    public y22(Context context) {
        super(context);
        this.b = new RectF();
        this.c = new RectF();
        this.d = new RectF();
        this.e = new LongSparseArray();
        this.f = new zq1(this, (byte) 21);
        this.n = new dj4();
        this.a = yxa.c1;
    }

    public final void a(fi7 fi7Var, String str, String str2, String str3, boolean z) {
        fi7 fi7Var2 = fi7Var;
        long[] g = (fi7Var2 == null || fi7.E0(fi7Var2.k) != this.w) ? null : g(fi7Var);
        if (g == null) {
            return;
        }
        long j = fi7Var2.k.grouped_id;
        boolean z2 = true;
        int i = (int) g[1];
        mv6 mv6Var = this.r.T6;
        int i2 = i;
        for (int i3 = 0; j != 0 && i3 < mv6Var.m(); i3++) {
            ai7 ai7Var = (ai7) mv6Var.n(i3);
            if (!ai7Var.d.isEmpty() && ((fi7) ai7Var.d.get(0)).k.grouped_id == j) {
                i2 = Math.min(i2, d(ai7Var));
            }
        }
        TLRPC.Chat N0 = pq7.v1(this.r.getCurrentAccount()).N0(Long.valueOf(-g[0]));
        long j2 = 0;
        long j3 = g[0];
        if (N0 != null && !N0.min) {
            j2 = N0.access_hash;
        }
        String str4 = this.y;
        q11 q11Var = this.r.Qb;
        xi4 xi4Var = new xi4(j3, j2, i2, str, str2, str4, q11Var != null ? q11Var.a(i2, j) : null, ui4.g(this.r.getCurrentAccount()), Utilities.b.nextLong());
        if (!this.x) {
            xi4Var.k = this.w;
            xi4Var.l = fi7Var2.i1();
        }
        if (!z) {
            fi7Var2 = null;
        }
        this.s = fi7Var2;
        ej4 ej4Var = this.h;
        boolean equals = str.equals("open_media");
        if (!z && (!PhotoViewer.D0() || !PhotoViewer.r0().W0())) {
            z2 = false;
        }
        ej4Var.a(xi4Var, equals, z2);
        ui4.c(this.r.getCurrentAccount(), xi4Var, str3);
        h(100L);
    }

    public final void b(final fi7 fi7Var, String str) {
        final byte b = 0;
        final byte b2 = 1;
        final String b3 = naf.b(str, str != null && m31.h(str));
        if (b3 != null) {
            long uptimeMillis = SystemClock.uptimeMillis();
            dj4 dj4Var = this.n;
            if (str == null || !str.equals(dj4Var.a) || uptimeMillis - dj4Var.b >= 1000) {
                dj4Var.a = str;
                dj4Var.b = uptimeMillis;
                if ("iv".equals(b3)) {
                    final String uri = m31.C(Uri.parse(str)).toString();
                    aj4 aj4Var = ui4.h;
                    Runnable runnable = new Runnable(this) { // from class: w22
                        public final /* synthetic */ y22 b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            switch (b) {
                                case 0:
                                    this.b.a(fi7Var, "open_iv", null, uri, false);
                                    break;
                                default:
                                    this.b.a(fi7Var, "open_link", uri, null, false);
                                    break;
                            }
                        }
                    };
                    aj4Var.b = str;
                    aj4Var.c = runnable;
                    return;
                }
                if (!"external".equals(b3)) {
                    a(fi7Var, "open_link", b3, null, false);
                    return;
                }
                aj4 aj4Var2 = ui4.h;
                Runnable runnable2 = new Runnable(this) { // from class: w22
                    public final /* synthetic */ y22 b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        switch (b2) {
                            case 0:
                                this.b.a(fi7Var, "open_iv", null, b3, false);
                                break;
                            default:
                                this.b.a(fi7Var, "open_link", b3, null, false);
                                break;
                        }
                    }
                };
                aj4Var2.b = str;
                aj4Var2.c = runnable2;
            }
        }
    }

    public final void c(yx1 yx1Var, long j, ViewGroup viewGroup, vt1 vt1Var) {
        this.r = yx1Var;
        this.w = j;
        this.H = viewGroup;
        this.I = vt1Var;
        this.h = new ej4(new hv3((byte) 27), new pg3(ui4.i(yx1Var.getCurrentAccount()), (byte) 1));
        boolean V = hh2.V(yx1Var.e);
        this.x = V;
        String str = j == hwc.h(yx1Var.getCurrentAccount()).e() ? "saved" : j > 0 ? uwc.v(yx1Var.j()) ? "bot" : "chat" : V ? "channel" : yx1Var.z4 ? "discussion" : "group";
        this.y = str;
        if (str.equals("saved")) {
            return;
        }
        this.J = new ti4(yx1Var.getCurrentAccount(), this.y);
    }

    public final int d(ai7 ai7Var) {
        ArrayList arrayList = ai7Var.d;
        int size = arrayList.size();
        int i = ConnectionsManager.DEFAULT_DATACENTER_ID;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            long[] g = g((fi7) obj);
            if (g != null) {
                i = (int) Math.min(i, g[1]);
            }
        }
        return i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v28 */
    /* JADX WARN: Type inference failed for: r9v4 */
    /* JADX WARN: Type inference failed for: r9v5, types: [eg2] */
    public final void e() {
        LongSparseArray longSparseArray;
        int i;
        int i2;
        float f;
        View view;
        byte b;
        long i1;
        ai7 ai7Var;
        eg2 eg2Var;
        ai7 ai7Var2;
        int i3;
        ai7 ai7Var3;
        int i4;
        float[] fArr;
        float f2;
        int i5;
        int i6;
        int i7;
        eg2 eg2Var2;
        if (this.H == null || this.I == null || this.J == null) {
            return;
        }
        yx1 yx1Var = this.r;
        long[] jArr = null;
        if (yx1Var.Qb != null) {
            int currentAccount = yx1Var.getCurrentAccount();
            yx1 yx1Var2 = this.r;
            q11 q11Var = yx1Var2.Qb;
            if (((HashMap) ui4.a.a).get(Integer.valueOf(currentAccount)) != yx1Var2 || ui4.c > q11Var.b) {
                this.r.Qb = null;
            }
        }
        LongSparseArray longSparseArray2 = this.e;
        longSparseArray2.clear();
        int childCount = this.I.getChildCount();
        char c = 0;
        int i8 = 0;
        while (i8 < childCount) {
            View childAt = this.I.getChildAt(i8);
            ?? r9 = childAt instanceof eg2 ? (eg2) childAt : jArr;
            fi7 messageObject = r9 != 0 ? r9.getMessageObject() : jArr;
            long[] g = (messageObject == null || fi7.E0(messageObject.k) != this.w) ? jArr : g(messageObject);
            if (g != null) {
                ViewGroup viewGroup = this.H;
                RectF rectF = this.d;
                if (c6d.c(childAt, viewGroup, rectF)) {
                    long j = messageObject.k.grouped_id;
                    if (j != 0) {
                        view = childAt;
                        i1 = j;
                        f = 0.0f;
                        b = 1;
                    } else {
                        f = 0.0f;
                        view = childAt;
                        b = 1;
                        i1 = messageObject.i1();
                    }
                    x22 x22Var = (x22) longSparseArray2.get(i1);
                    if (x22Var == null) {
                        long i12 = j != 0 ? j : messageObject.i1();
                        x22 x22Var2 = new x22();
                        longSparseArray2.put(i12, x22Var2);
                        x22Var2.a.set(rectF);
                        x22Var2.c = j;
                        x22Var2.d = g[c];
                        x22Var2.e = messageObject.i1();
                        x22Var = x22Var2;
                    }
                    HashMap hashMap = x22Var.j;
                    x22Var.a.union(rectF);
                    x22Var.f = (int) Math.min(x22Var.f, g[b]);
                    ai7 currentMessagesGroup = r9.getCurrentMessagesGroup();
                    xh7 currentPosition = r9.getCurrentPosition();
                    if (j != 0) {
                        if (x22Var.i == null) {
                            ArrayList arrayList = new ArrayList();
                            mv6 mv6Var = this.r.T6;
                            int i9 = 0;
                            eg2 eg2Var3 = r9;
                            while (i9 < mv6Var.m()) {
                                ai7 ai7Var4 = (ai7) mv6Var.n(i9);
                                if (arrayList.contains(ai7Var4) || ai7Var4.d.isEmpty()) {
                                    i7 = childCount;
                                    eg2Var2 = eg2Var3;
                                } else {
                                    i7 = childCount;
                                    eg2Var2 = eg2Var3;
                                    if (((fi7) ai7Var4.d.get(0)).k.grouped_id == x22Var.c) {
                                        arrayList.add(ai7Var4);
                                    }
                                }
                                i9++;
                                childCount = i7;
                                eg2Var3 = eg2Var2;
                            }
                            i = childCount;
                            eg2Var = eg2Var3;
                            if (currentMessagesGroup != null && !currentMessagesGroup.d.isEmpty() && !arrayList.contains(currentMessagesGroup)) {
                                arrayList.add(currentMessagesGroup);
                            }
                            x22Var.i = new float[0];
                            if (!arrayList.isEmpty()) {
                                Collections.sort(arrayList, new i21(this, b));
                                x22Var.f = Math.min(x22Var.f, d((ai7) arrayList.get(0)));
                                int size = arrayList.size();
                                int i10 = 0;
                                float f3 = 1.0f;
                                while (i10 < size) {
                                    Object obj = arrayList.get(i10);
                                    i10++;
                                    ArrayList arrayList2 = ((ai7) obj).e;
                                    int size2 = arrayList2.size();
                                    int i11 = 0;
                                    while (i11 < size2) {
                                        Object obj2 = arrayList2.get(i11);
                                        i11++;
                                        int i13 = size;
                                        float f4 = ((xh7) obj2).s;
                                        if (f4 > f) {
                                            f3 = f4;
                                        }
                                        size = i13;
                                    }
                                }
                                int size3 = arrayList.size();
                                int i14 = 0;
                                while (i14 < size3) {
                                    Object obj3 = arrayList.get(i14);
                                    i14++;
                                    ai7 ai7Var5 = (ai7) obj3;
                                    int length = x22Var.i.length;
                                    hashMap.put(ai7Var5, Integer.valueOf(length));
                                    ArrayList arrayList3 = ai7Var5.e;
                                    if (arrayList3.isEmpty()) {
                                        i3 = size3;
                                        ai7Var3 = currentMessagesGroup;
                                        float[] copyOf = Arrays.copyOf(x22Var.i, length + 1);
                                        x22Var.i = copyOf;
                                        fi7 fi7Var = (fi7) ai7Var5.d.get(0);
                                        if (fi7Var.g3() || fi7Var.U3()) {
                                            fArr = copyOf;
                                            i4 = i8;
                                            f2 = 100.0f;
                                        } else {
                                            fArr = copyOf;
                                            i4 = i8;
                                            TLRPC.PhotoSize y = ok4.y(fi7Var.p0, cn.b1(false), false, null, false);
                                            f2 = ((y == null || (i5 = y.w) <= 0 || (i6 = y.h) <= 0) ? 1.0f : Math.min(1.0f, (i6 * 0.98280096f) / i5)) * f3;
                                        }
                                        fArr[length] = f2;
                                    } else {
                                        i3 = size3;
                                        ai7Var3 = currentMessagesGroup;
                                        i4 = i8;
                                    }
                                    int size4 = arrayList3.size();
                                    int i15 = 0;
                                    while (i15 < size4) {
                                        Object obj4 = arrayList3.get(i15);
                                        i15++;
                                        int i16 = ((xh7) obj4).d + length;
                                        float[] fArr2 = x22Var.i;
                                        int i17 = size4;
                                        if (i16 >= fArr2.length) {
                                            x22Var.i = Arrays.copyOf(fArr2, i16 + 1);
                                        }
                                        size4 = i17;
                                    }
                                    int size5 = arrayList3.size();
                                    int i18 = 0;
                                    while (i18 < size5) {
                                        Object obj5 = arrayList3.get(i18);
                                        i18++;
                                        xh7 xh7Var = (xh7) obj5;
                                        int i19 = xh7Var.c;
                                        int i20 = size5;
                                        while (true) {
                                            if (i19 <= xh7Var.d) {
                                                float[] fArr3 = x22Var.i;
                                                int i21 = length + i19;
                                                float f5 = fArr3[i21];
                                                int i22 = i18;
                                                float f6 = xh7Var.f;
                                                float f7 = xh7Var.s;
                                                if (f7 <= f) {
                                                    f7 = 1.0f;
                                                }
                                                fArr3[i21] = Math.max(f5, (f7 * f6) / ((r2 - xh7Var.c) + 1));
                                                i19++;
                                                i18 = i22;
                                            }
                                        }
                                        size5 = i20;
                                    }
                                    size3 = i3;
                                    currentMessagesGroup = ai7Var3;
                                    i8 = i4;
                                }
                            }
                            ai7Var = currentMessagesGroup;
                            i2 = i8;
                        } else {
                            i = childCount;
                            ai7Var = currentMessagesGroup;
                            i2 = i8;
                            eg2Var = r9;
                        }
                        if (ai7Var == null) {
                            int i110 = messageObject.i1();
                            Iterator it = hashMap.keySet().iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    ai7Var2 = null;
                                    break;
                                }
                                ai7 ai7Var6 = (ai7) it.next();
                                ArrayList arrayList4 = ai7Var6.d;
                                int size6 = arrayList4.size();
                                int i23 = 0;
                                while (i23 < size6) {
                                    Object obj6 = arrayList4.get(i23);
                                    i23++;
                                    if (((fi7) obj6).i1() == i110) {
                                        ai7Var2 = ai7Var6;
                                        break;
                                    }
                                }
                            }
                        } else {
                            ai7Var2 = ai7Var;
                        }
                        Integer num = ai7Var2 != null ? (Integer) hashMap.get(ai7Var2) : null;
                        if (num != null && (currentPosition != null || ai7Var2.e.isEmpty())) {
                            ImageReceiver photoImage = eg2Var.getPhotoImage();
                            boolean z = !ai7Var2.i && !messageObject.g3() && !messageObject.U3() && photoImage.R0 > f && photoImage.P0 >= f && photoImage.w() <= ((float) view.getHeight());
                            float f8 = rectF.top;
                            if (z) {
                                f8 += photoImage.P0;
                            }
                            x22Var.b.union(rectF.left, f8, rectF.right, z ? photoImage.R0 + f8 : rectF.bottom);
                            x22Var.g = Math.min(x22Var.g, num.intValue() + (currentPosition != null ? currentPosition.c : (byte) 0));
                            x22Var.h = Math.max(x22Var.h, num.intValue() + (currentPosition != null ? currentPosition.d : (byte) 0));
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
        int i24 = 0;
        while (i24 < longSparseArray2.size()) {
            x22 x22Var3 = (x22) longSparseArray2.valueAt(i24);
            int i25 = x22Var3.h;
            RectF rectF2 = x22Var3.a;
            if (i25 >= 0) {
                float f9 = rectF2.top;
                float f10 = rectF2.bottom;
                RectF rectF3 = x22Var3.b;
                float f11 = rectF3.top;
                float f12 = rectF3.bottom;
                float[] fArr4 = x22Var3.i;
                int i26 = x22Var3.g;
                longSparseArray = longSparseArray2;
                float f13 = 0.0f;
                float f14 = 0.0f;
                float f15 = 0.0f;
                for (int i27 = 0; i27 < fArr4.length; i27++) {
                    if (i27 < i26) {
                        f14 += fArr4[i27];
                    } else if (i27 > i25) {
                        f15 += fArr4[i27];
                    } else {
                        f13 += fArr4[i27];
                    }
                }
                float f16 = f13 > 0.0f ? (f12 - f11) / f13 : 0.0f;
                float[] fArr5 = {Math.min(f9, f11 - (f14 * f16)), Math.max(f10, (f15 * f16) + f12)};
                rectF2.top = fArr5[0];
                rectF2.bottom = fArr5[1];
            } else {
                longSparseArray = longSparseArray2;
            }
            long j2 = x22Var3.d;
            int i28 = x22Var3.f;
            long j3 = x22Var3.c;
            float f17 = rectF2.top;
            float f18 = rectF2.bottom;
            RectF rectF4 = this.c;
            float f19 = rectF4.top;
            float f20 = rectF4.bottom;
            q11 q11Var2 = this.r.Qb;
            wi4 a = naf.a(j2, i28, j3, f17, f18, f19, f20, q11Var2 != null ? q11Var2.a(i28, j3) : null);
            if (a != null) {
                if (!this.x) {
                    a.a = this.w;
                    a.b = x22Var3.e;
                }
                arrayList5.add(a);
            }
            i24++;
            longSparseArray2 = longSparseArray;
        }
        this.J.a.d(arrayList5);
        if (this.a) {
            invalidate();
        }
    }

    public final void f() {
        ti4 ti4Var = this.J;
        if (ti4Var != null) {
            ti4Var.a.e();
        }
        this.h.d(SystemClock.uptimeMillis());
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final long[] g(fi7 fi7Var) {
        long j;
        TLRPC.MessageFwdHeader messageFwdHeader = fi7Var.k.fwd_from;
        if (messageFwdHeader != null) {
            TLRPC.Peer peer = messageFwdHeader.from_id;
            if (peer instanceof TLRPC.TL_peerChannel) {
                j = peer.channel_id;
                if (fi7Var.i1() > 0) {
                    boolean z = this.x;
                    long j2 = this.w;
                    int i1 = fi7Var.i1();
                    int i = messageFwdHeader != null ? messageFwdHeader.channel_post : 0;
                    if (z) {
                        return new long[]{j2, i1};
                    }
                    if (j != 0 && i != 0) {
                        return new long[]{-j, i};
                    }
                }
                return null;
            }
        }
        j = 0;
        if (fi7Var.i1() > 0) {
        }
        return null;
    }

    public final void h(long j) {
        if (this.L) {
            return;
        }
        this.L = true;
        cn.h3(this.f, j);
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
        cn.r(this.f);
        this.L = false;
        ti4 ti4Var = this.J;
        if (ti4Var != null) {
            ti4Var.a.b(false);
        }
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        if (!this.a) {
            return;
        }
        canvas.drawRect(this.c, l8c.Am);
        int i = 0;
        while (true) {
            LongSparseArray longSparseArray = this.e;
            if (i >= longSparseArray.size()) {
                return;
            }
            canvas.drawRect(((x22) longSparseArray.valueAt(i)).a, l8c.Bm);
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
