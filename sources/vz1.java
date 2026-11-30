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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class vz1 extends View implements ViewTreeObserver.OnPreDrawListener, ViewTreeObserver.OnScrollChangedListener, ViewTreeObserver.OnGlobalLayoutListener {
    public ViewGroup E;
    public yq1 F;
    public za4 G;
    public boolean H;
    public boolean I;
    public ViewTreeObserver J;
    public final boolean a;
    public final RectF b;
    public final RectF c;
    public final RectF d;
    public final LongSparseArray e;
    public final io1 f;
    public jb4 h;
    public final hh2 n;
    public cv1 r;
    public y57 s;
    public long w;
    public boolean x;
    public String y;

    public vz1(Context context) {
        super(context);
        this.b = new RectF();
        this.c = new RectF();
        this.d = new RectF();
        this.e = new LongSparseArray();
        this.f = new io1(this, (byte) 18);
        this.n = new hh2((byte) 2);
        this.a = kha.c1;
    }

    public final void a(y57 y57Var, String str, String str2, String str3, boolean z) {
        y57 y57Var2 = y57Var;
        long[] g = (y57Var2 == null || y57.B0(y57Var2.k) != this.w) ? null : g(y57Var);
        if (g == null) {
            return;
        }
        long j = y57Var2.k.grouped_id;
        boolean z2 = true;
        int i = (int) g[1];
        ej6 ej6Var = this.r.P6;
        int i2 = i;
        for (int i3 = 0; j != 0 && i3 < ej6Var.m(); i3++) {
            t57 t57Var = (t57) ej6Var.n(i3);
            if (!t57Var.d.isEmpty() && ((y57) t57Var.d.get(0)).k.grouped_id == j) {
                i2 = Math.min(i2, d(t57Var));
            }
        }
        TLRPC.Chat M0 = ce7.s1(this.r.getCurrentAccount()).M0(Long.valueOf(-g[0]));
        long j2 = 0;
        long j3 = g[0];
        if (M0 != null && !M0.min) {
            j2 = M0.access_hash;
        }
        String str4 = this.y;
        uy0 uy0Var = this.r.zb;
        db4 db4Var = new db4(j3, j2, i2, str, str2, str4, uy0Var != null ? uy0Var.a(i2, j) : null, ab4.g(this.r.getCurrentAccount()), Utilities.b.nextLong());
        if (!this.x) {
            db4Var.k = this.w;
            db4Var.l = y57Var2.e1();
        }
        if (!z) {
            y57Var2 = null;
        }
        this.s = y57Var2;
        jb4 jb4Var = this.h;
        boolean equals = str.equals("open_media");
        if (!z && (!PhotoViewer.C0() || !PhotoViewer.q0().V0())) {
            z2 = false;
        }
        jb4Var.a(db4Var, equals, z2);
        ab4.c(this.r.getCurrentAccount(), db4Var, str3);
        h(100L);
    }

    public final void b(final y57 y57Var, String str) {
        final byte b = 0;
        final byte b2 = 1;
        final String b3 = sne.b(str, str != null && n01.h(str));
        if (b3 != null) {
            long uptimeMillis = SystemClock.uptimeMillis();
            hh2 hh2Var = this.n;
            if (str == null || !str.equals((String) hh2Var.c) || uptimeMillis - hh2Var.b >= 1000) {
                hh2Var.c = str;
                hh2Var.b = uptimeMillis;
                if ("iv".equals(b3)) {
                    final String uri = n01.C(Uri.parse(str)).toString();
                    uy6 uy6Var = ab4.g;
                    Runnable runnable = new Runnable(this) { // from class: tz1
                        public final /* synthetic */ vz1 b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            switch (b) {
                                case 0:
                                    this.b.a(y57Var, "open_iv", null, uri, false);
                                    break;
                                default:
                                    this.b.a(y57Var, "open_link", uri, null, false);
                                    break;
                            }
                        }
                    };
                    uy6Var.b = str;
                    uy6Var.c = runnable;
                    return;
                }
                if (!"external".equals(b3)) {
                    a(y57Var, "open_link", b3, null, false);
                    return;
                }
                uy6 uy6Var2 = ab4.g;
                Runnable runnable2 = new Runnable(this) { // from class: tz1
                    public final /* synthetic */ vz1 b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        switch (b2) {
                            case 0:
                                this.b.a(y57Var, "open_iv", null, b3, false);
                                break;
                            default:
                                this.b.a(y57Var, "open_link", b3, null, false);
                                break;
                        }
                    }
                };
                uy6Var2.b = str;
                uy6Var2.c = runnable2;
            }
        }
    }

    public final void c(cv1 cv1Var, long j, ViewGroup viewGroup, yq1 yq1Var) {
        this.r = cv1Var;
        this.w = j;
        this.E = viewGroup;
        this.F = yq1Var;
        this.h = new jb4(new bv3((byte) 21), new ua4(ab4.i(cv1Var.getCurrentAccount()), (byte) 0));
        boolean V = fd2.V(cv1Var.e);
        this.x = V;
        String str = j == pdc.h(cv1Var.getCurrentAccount()).e() ? "saved" : j > 0 ? cec.v(cv1Var.h()) ? "bot" : "chat" : V ? "channel" : cv1Var.v4 ? "discussion" : "group";
        this.y = str;
        if (str.equals("saved")) {
            return;
        }
        this.G = new za4(cv1Var.getCurrentAccount(), this.y);
    }

    public final int d(t57 t57Var) {
        ArrayList arrayList = t57Var.d;
        int size = arrayList.size();
        int i = ConnectionsManager.DEFAULT_DATACENTER_ID;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            long[] g = g((y57) obj);
            if (g != null) {
                i = (int) Math.min(i, g[1]);
            }
        }
        return i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v28 */
    /* JADX WARN: Type inference failed for: r9v4 */
    /* JADX WARN: Type inference failed for: r9v5, types: [ec2] */
    public final void e() {
        LongSparseArray longSparseArray;
        int i;
        int i2;
        float f;
        View view;
        byte b;
        long e1;
        t57 t57Var;
        ec2 ec2Var;
        t57 t57Var2;
        int i3;
        t57 t57Var3;
        int i4;
        float[] fArr;
        float f2;
        int i5;
        int i6;
        int i7;
        ec2 ec2Var2;
        if (this.E == null || this.F == null || this.G == null) {
            return;
        }
        cv1 cv1Var = this.r;
        long[] jArr = null;
        if (cv1Var.zb != null) {
            int currentAccount = cv1Var.getCurrentAccount();
            cv1 cv1Var2 = this.r;
            uy0 uy0Var = cv1Var2.zb;
            if (ab4.a.a.get(Integer.valueOf(currentAccount)) != cv1Var2 || ab4.c > uy0Var.b) {
                this.r.zb = null;
            }
        }
        LongSparseArray longSparseArray2 = this.e;
        longSparseArray2.clear();
        int childCount = this.F.getChildCount();
        char c = 0;
        int i8 = 0;
        while (i8 < childCount) {
            View childAt = this.F.getChildAt(i8);
            ?? r9 = childAt instanceof ec2 ? (ec2) childAt : jArr;
            y57 messageObject = r9 != 0 ? r9.getMessageObject() : jArr;
            long[] g = (messageObject == null || y57.B0(messageObject.k) != this.w) ? jArr : g(messageObject);
            if (g != null) {
                ViewGroup viewGroup = this.E;
                RectF rectF = this.d;
                if (plc.c(childAt, viewGroup, rectF)) {
                    long j = messageObject.k.grouped_id;
                    if (j != 0) {
                        view = childAt;
                        e1 = j;
                        f = 0.0f;
                        b = 1;
                    } else {
                        f = 0.0f;
                        view = childAt;
                        b = 1;
                        e1 = messageObject.e1();
                    }
                    uz1 uz1Var = (uz1) longSparseArray2.get(e1);
                    if (uz1Var == null) {
                        long e12 = j != 0 ? j : messageObject.e1();
                        uz1 uz1Var2 = new uz1();
                        longSparseArray2.put(e12, uz1Var2);
                        uz1Var2.a.set(rectF);
                        uz1Var2.c = j;
                        uz1Var2.d = g[c];
                        uz1Var2.e = messageObject.e1();
                        uz1Var = uz1Var2;
                    }
                    HashMap hashMap = uz1Var.j;
                    uz1Var.a.union(rectF);
                    uz1Var.f = (int) Math.min(uz1Var.f, g[b]);
                    t57 currentMessagesGroup = r9.getCurrentMessagesGroup();
                    q57 currentPosition = r9.getCurrentPosition();
                    if (j != 0) {
                        if (uz1Var.i == null) {
                            ArrayList arrayList = new ArrayList();
                            ej6 ej6Var = this.r.P6;
                            int i9 = 0;
                            ec2 ec2Var3 = r9;
                            while (i9 < ej6Var.m()) {
                                t57 t57Var4 = (t57) ej6Var.n(i9);
                                if (arrayList.contains(t57Var4) || t57Var4.d.isEmpty()) {
                                    i7 = childCount;
                                    ec2Var2 = ec2Var3;
                                } else {
                                    i7 = childCount;
                                    ec2Var2 = ec2Var3;
                                    if (((y57) t57Var4.d.get(0)).k.grouped_id == uz1Var.c) {
                                        arrayList.add(t57Var4);
                                    }
                                }
                                i9++;
                                childCount = i7;
                                ec2Var3 = ec2Var2;
                            }
                            i = childCount;
                            ec2Var = ec2Var3;
                            if (currentMessagesGroup != null && !currentMessagesGroup.d.isEmpty() && !arrayList.contains(currentMessagesGroup)) {
                                arrayList.add(currentMessagesGroup);
                            }
                            uz1Var.i = new float[0];
                            if (!arrayList.isEmpty()) {
                                Collections.sort(arrayList, new kz0(this, b));
                                uz1Var.f = Math.min(uz1Var.f, d((t57) arrayList.get(0)));
                                int size = arrayList.size();
                                int i10 = 0;
                                float f3 = 1.0f;
                                while (i10 < size) {
                                    Object obj = arrayList.get(i10);
                                    i10++;
                                    ArrayList arrayList2 = ((t57) obj).e;
                                    int size2 = arrayList2.size();
                                    int i11 = 0;
                                    while (i11 < size2) {
                                        Object obj2 = arrayList2.get(i11);
                                        i11++;
                                        int i12 = size;
                                        float f4 = ((q57) obj2).s;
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
                                    t57 t57Var5 = (t57) obj3;
                                    int length = uz1Var.i.length;
                                    hashMap.put(t57Var5, Integer.valueOf(length));
                                    ArrayList arrayList3 = t57Var5.e;
                                    if (arrayList3.isEmpty()) {
                                        i3 = size3;
                                        t57Var3 = currentMessagesGroup;
                                        float[] copyOf = Arrays.copyOf(uz1Var.i, length + 1);
                                        uz1Var.i = copyOf;
                                        y57 y57Var = (y57) t57Var5.d.get(0);
                                        if (y57Var.U2() || y57Var.I3()) {
                                            fArr = copyOf;
                                            i4 = i8;
                                            f2 = 100.0f;
                                        } else {
                                            fArr = copyOf;
                                            i4 = i8;
                                            TLRPC.PhotoSize x = tc4.x(y57Var.p0, gl.Z0(false), false, null, false);
                                            f2 = ((x == null || (i5 = x.w) <= 0 || (i6 = x.h) <= 0) ? 1.0f : Math.min(1.0f, (i6 * 0.98280096f) / i5)) * f3;
                                        }
                                        fArr[length] = f2;
                                    } else {
                                        i3 = size3;
                                        t57Var3 = currentMessagesGroup;
                                        i4 = i8;
                                    }
                                    int size4 = arrayList3.size();
                                    int i14 = 0;
                                    while (i14 < size4) {
                                        Object obj4 = arrayList3.get(i14);
                                        i14++;
                                        int i15 = ((q57) obj4).d + length;
                                        float[] fArr2 = uz1Var.i;
                                        int i16 = size4;
                                        if (i15 >= fArr2.length) {
                                            uz1Var.i = Arrays.copyOf(fArr2, i15 + 1);
                                        }
                                        size4 = i16;
                                    }
                                    int size5 = arrayList3.size();
                                    int i17 = 0;
                                    while (i17 < size5) {
                                        Object obj5 = arrayList3.get(i17);
                                        i17++;
                                        q57 q57Var = (q57) obj5;
                                        int i18 = q57Var.c;
                                        int i19 = size5;
                                        while (true) {
                                            if (i18 <= q57Var.d) {
                                                float[] fArr3 = uz1Var.i;
                                                int i20 = length + i18;
                                                float f5 = fArr3[i20];
                                                int i21 = i17;
                                                float f6 = q57Var.f;
                                                float f7 = q57Var.s;
                                                if (f7 <= f) {
                                                    f7 = 1.0f;
                                                }
                                                fArr3[i20] = Math.max(f5, (f7 * f6) / ((r2 - q57Var.c) + 1));
                                                i18++;
                                                i17 = i21;
                                            }
                                        }
                                        size5 = i19;
                                    }
                                    size3 = i3;
                                    currentMessagesGroup = t57Var3;
                                    i8 = i4;
                                }
                            }
                            t57Var = currentMessagesGroup;
                            i2 = i8;
                        } else {
                            i = childCount;
                            t57Var = currentMessagesGroup;
                            i2 = i8;
                            ec2Var = r9;
                        }
                        if (t57Var == null) {
                            int e13 = messageObject.e1();
                            Iterator it = hashMap.keySet().iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    t57Var2 = null;
                                    break;
                                }
                                t57 t57Var6 = (t57) it.next();
                                ArrayList arrayList4 = t57Var6.d;
                                int size6 = arrayList4.size();
                                int i22 = 0;
                                while (i22 < size6) {
                                    Object obj6 = arrayList4.get(i22);
                                    i22++;
                                    if (((y57) obj6).e1() == e13) {
                                        t57Var2 = t57Var6;
                                        break;
                                    }
                                }
                            }
                        } else {
                            t57Var2 = t57Var;
                        }
                        Integer num = t57Var2 != null ? (Integer) hashMap.get(t57Var2) : null;
                        if (num != null && (currentPosition != null || t57Var2.e.isEmpty())) {
                            ImageReceiver photoImage = ec2Var.getPhotoImage();
                            boolean z = !t57Var2.i && !messageObject.U2() && !messageObject.I3() && photoImage.O0 > f && photoImage.M0 >= f && photoImage.x() <= ((float) view.getHeight());
                            float f8 = rectF.top;
                            if (z) {
                                f8 += photoImage.M0;
                            }
                            uz1Var.b.union(rectF.left, f8, rectF.right, z ? photoImage.O0 + f8 : rectF.bottom);
                            uz1Var.g = Math.min(uz1Var.g, num.intValue() + (currentPosition != null ? currentPosition.c : (byte) 0));
                            uz1Var.h = Math.max(uz1Var.h, num.intValue() + (currentPosition != null ? currentPosition.d : (byte) 0));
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
            uz1 uz1Var3 = (uz1) longSparseArray2.valueAt(i23);
            int i24 = uz1Var3.h;
            RectF rectF2 = uz1Var3.a;
            if (i24 >= 0) {
                float f9 = rectF2.top;
                float f10 = rectF2.bottom;
                RectF rectF3 = uz1Var3.b;
                float f11 = rectF3.top;
                float f12 = rectF3.bottom;
                float[] fArr4 = uz1Var3.i;
                int i25 = uz1Var3.g;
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
            long j2 = uz1Var3.d;
            int i27 = uz1Var3.f;
            long j3 = uz1Var3.c;
            float f17 = rectF2.top;
            float f18 = rectF2.bottom;
            RectF rectF4 = this.c;
            float f19 = rectF4.top;
            float f20 = rectF4.bottom;
            uy0 uy0Var2 = this.r.zb;
            cb4 a = sne.a(j2, i27, j3, f17, f18, f19, f20, uy0Var2 != null ? uy0Var2.a(i27, j3) : null);
            if (a != null) {
                if (!this.x) {
                    a.a = this.w;
                    a.b = uz1Var3.e;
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
        za4 za4Var = this.G;
        if (za4Var != null) {
            za4Var.a.e();
        }
        this.h.d(SystemClock.uptimeMillis());
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final long[] g(y57 y57Var) {
        long j;
        TLRPC.MessageFwdHeader messageFwdHeader = y57Var.k.fwd_from;
        if (messageFwdHeader != null) {
            TLRPC.Peer peer = messageFwdHeader.from_id;
            if (peer instanceof TLRPC.TL_peerChannel) {
                j = peer.channel_id;
                if (y57Var.e1() > 0) {
                    boolean z = this.x;
                    long j2 = this.w;
                    int e1 = y57Var.e1();
                    int i = messageFwdHeader != null ? messageFwdHeader.channel_post : 0;
                    if (z) {
                        return new long[]{j2, e1};
                    }
                    if (j != 0 && i != 0) {
                        return new long[]{-j, i};
                    }
                }
                return null;
            }
        }
        j = 0;
        if (y57Var.e1() > 0) {
        }
        return null;
    }

    public final void h(long j) {
        if (this.I) {
            return;
        }
        this.I = true;
        gl.e3(this.f, j);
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
        gl.r(this.f);
        this.I = false;
        za4 za4Var = this.G;
        if (za4Var != null) {
            za4Var.a.b(false);
        }
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        if (!this.a) {
            return;
        }
        canvas.drawRect(this.c, pqb.Im);
        int i = 0;
        while (true) {
            LongSparseArray longSparseArray = this.e;
            if (i >= longSparseArray.size()) {
                return;
            }
            canvas.drawRect(((uz1) longSparseArray.valueAt(i)).a, pqb.Jm);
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
