// default package

import android.app.Activity;
import android.app.Notification;
import android.app.RemoteInput;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.media.session.MediaSession;
import android.os.Build;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcelable;
import android.os.RemoteException;
import android.os.SystemClock;
import android.util.Base64;
import android.util.Log;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.util.SparseIntArray;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.graphics.drawable.IconCompat;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.net.Socket;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.CountDownLatch;
import org.json.JSONObject;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class zzf implements zx4, me9, jl9 {
    public static volatile zzf f;
    public static final g88 h = new g88();
    public final /* synthetic */ byte a;
    public Object b;
    public Object c;
    public Object d;
    public Object e;

    public zzf(p96 p96Var) {
        this.a = (byte) 8;
        LinearLayout linearLayout = new LinearLayout(p96Var.getContext());
        this.e = linearLayout;
        linearLayout.setPadding(nm.M(4.0f), nm.M(2.0f), nm.M(4.0f), nm.M(2.0f));
        if (p96Var.I) {
            TextView textView = new TextView(p96Var.getContext());
            this.d = textView;
            linearLayout.addView(textView);
            textView.getLayoutParams().width = nm.M(36.0f);
            textView.setVisibility(8);
            textView.setTypeface(nm.o());
            textView.setTextSize(1, 13.0f);
        }
        TextView textView2 = new TextView(p96Var.getContext());
        this.c = textView2;
        linearLayout.addView(textView2, euh.k(0.0f, 0.0f, 20.0f, 0.0f, -2, -2));
        mn mnVar = new mn(p96Var.getContext());
        this.b = mnVar;
        linearLayout.addView(mnVar, euh.o(-1, -2));
        textView2.setGravity(8388611);
        mnVar.setGravity(8388613);
        mnVar.setTypeface(nm.o());
        mnVar.setTextSize(1, 13.0f);
        textView2.setTextSize(1, 13.0f);
    }

    public static zzf o(z9d z9dVar) {
        zzf zzfVar;
        int i;
        Calendar calendar = Calendar.getInstance();
        int i2 = calendar.get(5);
        int i3 = calendar.get(2) + 1;
        int i4 = calendar.get(1);
        calendar.add(5, -1);
        int i5 = calendar.get(5);
        int i6 = calendar.get(2) + 1;
        calendar.get(1);
        Calendar calendar2 = Calendar.getInstance();
        calendar2.add(5, 1);
        int i7 = calendar2.get(5);
        int i8 = calendar2.get(2) + 1;
        calendar2.get(1);
        zzf zzfVar2 = new zzf(i2 + "_" + i3 + "_" + i4);
        ArrayList<a0c> arrayList = z9dVar.contacts;
        int size = arrayList.size();
        int i9 = 0;
        while (i9 < size) {
            a0c a0cVar = arrayList.get(i9);
            i9++;
            a0c a0cVar2 = a0cVar;
            osb osbVar = a0cVar2.birthday;
            int i10 = osbVar.day;
            k2d k2dVar = null;
            ArrayList arrayList2 = (i10 == i2 && osbVar.month == i3) ? (ArrayList) zzfVar2.d : (i10 == i5 && osbVar.month == i6) ? (ArrayList) zzfVar2.c : (i10 == i7 && osbVar.month == i8) ? (ArrayList) zzfVar2.e : null;
            if (arrayList2 != null) {
                int i11 = 0;
                while (true) {
                    if (i11 >= z9dVar.users.size()) {
                        zzfVar = zzfVar2;
                        i = i7;
                        break;
                    }
                    zzfVar = zzfVar2;
                    i = i7;
                    if (z9dVar.users.get(i11).id == a0cVar2.contact_id) {
                        k2dVar = z9dVar.users.get(i11);
                        break;
                    }
                    i11++;
                    i7 = i;
                    zzfVar2 = zzfVar;
                }
                if (k2dVar != null && !faf.D(k2dVar)) {
                    arrayList2.add(k2dVar);
                }
            } else {
                zzfVar = zzfVar2;
                i = i7;
            }
            i7 = i;
            zzfVar2 = zzfVar;
        }
        return zzfVar2;
    }

    public final void A(int i, t2a t2aVar) {
        SparseArray sparseArray = (SparseArray) this.c;
        String str = lbf.a;
        wyh.p("Exactly one SampleExporter can be added for each track type.", !(sparseArray.indexOfKey(i) >= 0));
        sparseArray.put(i, t2aVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0066  */
    @Override // me9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void B(View view, af9 af9Var, boolean z, boolean z2) {
        float f2;
        float f3;
        bf9 bf9Var;
        ye9 k;
        float f4;
        int i;
        float f5;
        yv1 yv1Var = (yv1) this.b;
        hh0 U6 = yv1Var.U6(((dc7) this.c).j1(), true);
        float f6 = 0.0f;
        if (U6 instanceof pd2) {
            bf9 bf9Var2 = ((pd2) U6).R;
            ye9 k2 = bf9Var2.k(af9Var);
            if (k2 == null) {
                f5 = 0.0f;
                f3 = f5;
                f2 = f6;
                yv1Var.Hb(U6, (dc7) this.c, (ne9) this.d, view, f2, f3, af9Var, false, (af9Var == null && af9Var.a) ? true : z, z2, false);
                ((ns8) this.e).b(false);
            }
            f6 = bf9Var2.b + k2.w + (k2.z / 2.0f);
            f4 = bf9Var2.c + k2.x;
            i = k2.A;
        } else {
            if (!(U6 instanceof pm1) || (k = (bf9Var = ((pm1) U6).d0).k(af9Var)) == null) {
                f2 = 0.0f;
                f3 = 0.0f;
                yv1Var.Hb(U6, (dc7) this.c, (ne9) this.d, view, f2, f3, af9Var, false, (af9Var == null && af9Var.a) ? true : z, z2, false);
                ((ns8) this.e).b(false);
            }
            f6 = bf9Var.b + k.w + (k.z / 2.0f);
            f4 = bf9Var.c + k.x;
            i = k.A;
        }
        f5 = f4 + (i / 2.0f);
        f3 = f5;
        f2 = f6;
        yv1Var.Hb(U6, (dc7) this.c, (ne9) this.d, view, f2, f3, af9Var, false, (af9Var == null && af9Var.a) ? true : z, z2, false);
        ((ns8) this.e).b(false);
    }

    /* JADX WARN: Code restructure failed: missing block: B:40:0x005f, code lost:
    
        if (r9.d(r0) != r6) goto L42;
     */
    /* JADX WARN: Removed duplicated region for block: B:27:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0071 A[Catch: all -> 0x008d, TRY_ENTER, TRY_LEAVE, TryCatch #1 {all -> 0x008d, blocks: (B:25:0x0061, B:29:0x0071), top: B:24:0x0061 }] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object C(xy2 xy2Var) {
        v1a v1aVar;
        int i;
        tr7 tr7Var;
        Throwable th;
        tr7 tr7Var2;
        zzf zzfVar;
        try {
            if (xy2Var instanceof v1a) {
                v1aVar = (v1a) xy2Var;
                int i2 = v1aVar.e;
                if ((i2 & TLObject.FLAG_31) != 0) {
                    v1aVar.e = i2 - TLObject.FLAG_31;
                    Object obj = v1aVar.c;
                    i = v1aVar.e;
                    a8f a8fVar = a8f.a;
                    sz2 sz2Var = sz2.a;
                    if (i != 0) {
                        wzh.b(obj);
                        if (!(((sr2) this.c).v() instanceof zv5)) {
                            return a8fVar;
                        }
                        tr7Var = (tr7) this.b;
                        v1aVar.a = this;
                        v1aVar.b = tr7Var;
                        v1aVar.e = 1;
                    } else {
                        if (i != 1) {
                            if (i != 2) {
                                rfe.b("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            tr7Var2 = v1aVar.b;
                            zzfVar = v1aVar.a;
                            try {
                                wzh.b(obj);
                                ((sr2) zzfVar.c).B(a8fVar);
                                tr7Var2.f(null);
                                return a8fVar;
                            } catch (Throwable th2) {
                                th = th2;
                                tr7Var2.f(null);
                                throw th;
                            }
                        }
                        tr7 tr7Var3 = v1aVar.b;
                        zzf zzfVar2 = v1aVar.a;
                        wzh.b(obj);
                        tr7Var = tr7Var3;
                        this = zzfVar2;
                    }
                    if (((sr2) this.c).v() instanceof zv5) {
                        tr7Var.f(null);
                        return a8fVar;
                    }
                    v1aVar.a = this;
                    v1aVar.b = tr7Var;
                    v1aVar.e = 2;
                    if (this.f(v1aVar) != sz2Var) {
                        zzfVar = this;
                        tr7Var2 = tr7Var;
                        ((sr2) zzfVar.c).B(a8fVar);
                        tr7Var2.f(null);
                        return a8fVar;
                    }
                    return sz2Var;
                }
            }
            if (((sr2) this.c).v() instanceof zv5) {
            }
        } catch (Throwable th3) {
            tr7 tr7Var4 = tr7Var;
            th = th3;
            tr7Var2 = tr7Var4;
            tr7Var2.f(null);
            throw th;
        }
        v1aVar = new v1a(this, xy2Var);
        Object obj2 = v1aVar.c;
        i = v1aVar.e;
        a8f a8fVar2 = a8f.a;
        sz2 sz2Var2 = sz2.a;
        if (i != 0) {
        }
    }

    public final synchronized void D(Exception exc) {
        CountDownLatch countDownLatch = (CountDownLatch) this.b;
        if (countDownLatch == null || ((ArrayList) this.c) == null) {
            throw new IllegalStateException("Cannot set exception before awaiting!");
        }
        if (((Exception) this.e) == null) {
            this.e = exc;
        }
        countDownLatch.countDown();
    }

    public final Bundle E(String str, Bundle bundle) {
        HashMap hashMap = (HashMap) this.d;
        return bundle != null ? (Bundle) hashMap.put(str, bundle) : (Bundle) hashMap.remove(str);
    }

    public final synchronized void F(vxa vxaVar, Socket socket) {
        ArrayList arrayList;
        if (((CountDownLatch) this.b) == null || (arrayList = (ArrayList) this.c) == null) {
            throw new IllegalStateException("Cannot set socket before awaiting!");
        }
        if (((Socket) this.d) == null) {
            this.d = socket;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                vxa vxaVar2 = (vxa) obj;
                if (vxaVar2 != vxaVar) {
                    vxaVar2.a(new InterruptedException());
                    vxaVar2.interrupt();
                }
            }
        } else {
            try {
                socket.close();
            } catch (IOException unused) {
            }
        }
        ((CountDownLatch) this.b).countDown();
    }

    @Override // me9
    public final boolean J() {
        return true;
    }

    @Override // me9
    public final boolean L() {
        return false;
    }

    public final void a(gx7 gx7Var) {
        ((ArrayList) this.b).add(gx7Var);
    }

    public final void b(au4 au4Var) {
        if (((ArrayList) this.b).contains(au4Var)) {
            gn4.g(au4Var, "Fragment already added: ");
            return;
        }
        synchronized (((ArrayList) this.b)) {
            ((ArrayList) this.b).add(au4Var);
        }
        au4Var.w = true;
    }

    @Override // jl9
    public final void c() {
        nm.i3(new el9((yv1) this.b, (Activity) this.c, (ule) this.d, (dc7) this.e, (byte) 2), 200L);
    }

    public final Object clone() {
        switch (this.a) {
            case 12:
                zzf zzfVar = new zzf((byte) 12);
                zzfVar.b = new ArrayList((ArrayList) this.b);
                zzfVar.c = new ArrayList((ArrayList) this.c);
                zzfVar.d = (String) this.d;
                zzfVar.e = (String) this.e;
                return zzfVar;
            default:
                return super.clone();
        }
    }

    public final void d(mn7 mn7Var) {
        if (mn7Var instanceof sp7) {
            this.b = (sp7) mn7Var;
            return;
        }
        if (mn7Var instanceof qp7) {
            this.c = (qp7) mn7Var;
            return;
        }
        if (mn7Var instanceof tp7) {
            this.e = (tp7) mn7Var;
        } else if (mn7Var instanceof au6) {
            ((HashSet) this.d).add((au6) mn7Var);
        } else {
            ej6.j("Unsupported metadata");
        }
    }

    public final boolean e(long j) {
        ArrayList arrayList = (ArrayList) this.c;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            if (((k2d) obj).id == j) {
                return true;
            }
        }
        ArrayList arrayList2 = (ArrayList) this.d;
        int size2 = arrayList2.size();
        int i2 = 0;
        while (i2 < size2) {
            Object obj2 = arrayList2.get(i2);
            i2++;
            if (((k2d) obj2).id == j) {
                return true;
            }
        }
        ArrayList arrayList3 = (ArrayList) this.e;
        int size3 = arrayList3.size();
        int i3 = 0;
        while (i3 < size3) {
            Object obj3 = arrayList3.get(i3);
            i3++;
            if (((k2d) obj3).id == j) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x005d, code lost:
    
        if (r7 != r2) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x006b, code lost:
    
        if (r7 == r2) goto L25;
     */
    /* JADX WARN: Removed duplicated region for block: B:19:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object f(xy2 xy2Var) {
        q93 q93Var;
        int i;
        l83 l83Var;
        pa3 pa3Var = (pa3) this.e;
        if (xy2Var instanceof q93) {
            q93Var = (q93) xy2Var;
            int i2 = q93Var.d;
            if ((i2 & TLObject.FLAG_31) != 0) {
                q93Var.d = i2 - TLObject.FLAG_31;
                Object obj = q93Var.b;
                i = q93Var.d;
                if (i != 0) {
                    wzh.b(obj);
                    List list = (List) this.d;
                    sz2 sz2Var = sz2.a;
                    if (list == null || list.isEmpty()) {
                        q93Var.a = this;
                        q93Var.d = 1;
                        obj = pa3Var.h(false, q93Var);
                    } else {
                        oy5 c = pa3Var.c();
                        t93 t93Var = new t93(pa3Var, this, null);
                        q93Var.a = this;
                        q93Var.d = 2;
                        obj = c.c(t93Var, q93Var);
                    }
                    return sz2Var;
                }
                if (i == 1) {
                    this = q93Var.a;
                    wzh.b(obj);
                    l83Var = (l83) obj;
                } else {
                    if (i != 2) {
                        rfe.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    this = q93Var.a;
                    wzh.b(obj);
                    l83Var = (l83) obj;
                }
                ((pa3) this.e).h.G(l83Var);
                return a8f.a;
            }
        }
        q93Var = new q93(this, xy2Var);
        Object obj2 = q93Var.b;
        i = q93Var.d;
        if (i != 0) {
        }
        ((pa3) this.e).h.G(l83Var);
        return a8f.a;
    }

    public final void g(long j, long[] jArr) {
        if (j - jArr[3] >= 2000) {
            HashSet hashSet = (HashSet) this.c;
            StringBuilder sb = new StringBuilder();
            byte b = 0;
            sb.append(jArr[0]);
            sb.append(":");
            sb.append(jArr[1]);
            if (hashSet.add(sb.toString())) {
                xf xfVar = (xf) this.d;
                long j2 = jArr[0];
                int i = (int) jArr[1];
                long j3 = jArr[3];
                int i2 = xfVar.b;
                bxb O0 = mk7.w1(i2).O0(Long.valueOf(-j2));
                ye4 ye4Var = new ye4(j2, (O0 == null || O0.min) ? 0L : O0.access_hash, i, "list_view", null, "chat_list", null, ve4.g(i2) - ((int) ((SystemClock.uptimeMillis() - j3) / 1000)), Utilities.b.nextLong());
                ye4Var.i = Integer.valueOf((int) (j - j3));
                String i3 = ve4.i(i2);
                if (i3 != null) {
                    ve4.e.postRunnable(new pe4(i3, ye4Var, b));
                }
            }
        }
    }

    @Override // zx4
    public final void h(Throwable th) {
        ((f77) this.e).c.remove((j47) this.b);
        z0i.a((vq5) this.d);
    }

    public final void i(rx7 rx7Var) {
        Bundle bundle = new Bundle();
        if (!((ArrayList) this.b).isEmpty()) {
            ArrayList<? extends Parcelable> arrayList = new ArrayList<>(((ArrayList) this.b).size());
            ArrayList arrayList2 = (ArrayList) this.b;
            int size = arrayList2.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList2.get(i);
                i++;
                gx7 gx7Var = (gx7) obj;
                IconCompat a = gx7Var.a();
                boolean z = gx7Var.d;
                Bundle bundle2 = gx7Var.a;
                Notification.Action.Builder a2 = cy7.a(a != null ? mrh.a(a, null) : null, gx7Var.h, gx7Var.i);
                Bundle bundle3 = new Bundle(bundle2);
                bundle3.putBoolean("android.support.allowGeneratedReplies", z);
                int i2 = Build.VERSION.SDK_INT;
                if (i2 >= 24) {
                    dy7.a(a2, z);
                }
                if (i2 >= 31) {
                    ey7.a(a2, false);
                }
                by7.a(a2, bundle3);
                qj9[] qj9VarArr = gx7Var.c;
                if (qj9VarArr != null) {
                    for (RemoteInput remoteInput : qj9.a(qj9VarArr)) {
                        by7.b(a2, remoteInput);
                    }
                }
                arrayList.add(by7.c(a2));
            }
            bundle.putParcelableArrayList("actions", arrayList);
        }
        if (!((ArrayList) this.c).isEmpty()) {
            ArrayList arrayList3 = (ArrayList) this.c;
            bundle.putParcelableArray("pages", (Parcelable[]) arrayList3.toArray(new Notification[arrayList3.size()]));
        }
        String str = (String) this.d;
        if (str != null) {
            bundle.putString("dismissalId", str);
        }
        String str2 = (String) this.e;
        if (str2 != null) {
            bundle.putString("bridgeTag", str2);
        }
        Bundle bundle4 = rx7Var.v;
        if (bundle4 == null) {
            bundle4 = new Bundle();
            rx7Var.v = bundle4;
        }
        bundle4.putBundle("android.wearable.EXTENSIONS", bundle);
    }

    @Override // jl9
    public final void j() {
        nm.i3(new rn1((yv1) this.b, (dc7) this.e, (byte) 8), 200L);
    }

    @Override // jl9
    public final void k() {
        yv1 yv1Var = (yv1) this.b;
        yv1Var.showDialog(new dv8((e) yv1Var, 3, true));
    }

    public final void l(yzf yzfVar) {
        if (((yzf) this.c) != yzfVar) {
            return;
        }
        wzf wzfVar = (wzf) this.d;
        if (wzfVar != null) {
            nm.r(wzfVar);
            this.d = null;
        }
        wzf wzfVar2 = (wzf) this.e;
        if (wzfVar2 != null) {
            nm.r(wzfVar2);
            this.e = null;
        }
        synchronized (d0g.y) {
            d0g d0gVar = d0g.A;
            if (d0gVar != null) {
                d0gVar.q();
                d0g.A = null;
            }
        }
        this.c = null;
        yzfVar.c.run(-1L);
        z();
    }

    public final au4 m(String str) {
        pv4 pv4Var = (pv4) ((HashMap) this.c).get(str);
        if (pv4Var != null) {
            return pv4Var.c;
        }
        return null;
    }

    public final au4 n(String str) {
        for (pv4 pv4Var : ((HashMap) this.c).values()) {
            if (pv4Var != null) {
                au4 au4Var = pv4Var.c;
                if (!str.equals(au4Var.e)) {
                    au4Var = au4Var.P.c.n(str);
                }
                if (au4Var != null) {
                    return au4Var;
                }
            }
        }
        return null;
    }

    @Override // me9
    public final boolean n0() {
        return false;
    }

    @Override // zx4
    public final void onSuccess(Object obj) {
        h47 h47Var = (h47) obj;
        vq5 vq5Var = (vq5) this.d;
        l57 l57Var = (l57) this.c;
        f77 f77Var = (f77) this.e;
        CopyOnWriteArraySet copyOnWriteArraySet = f77Var.c;
        cl2 cl2Var = f77Var.b;
        j47 j47Var = (j47) this.b;
        copyOnWriteArraySet.remove(j47Var);
        boolean z = false;
        try {
            if (!l57Var.i()) {
                y67 y67Var = (y67) j47Var.e;
                y67Var.getClass();
                IBinder asBinder = y67Var.a.asBinder();
                h47Var.getClass();
                if (cl2Var.B(j47Var)) {
                    tgg.g("MediaSessionStub", "Controller " + j47Var + " has sent connection request multiple times");
                }
                cl2Var.f(asBinder, j47Var, h47Var.a, h47Var.b);
                l01 x = cl2Var.x(j47Var);
                if (x == null) {
                    tgg.g("MediaSessionStub", "Ignoring connection request from unknown controller info");
                } else {
                    l57Var.t();
                    sq8 sq8Var = l57Var.t;
                    oq8 oq8Var = l57Var.s;
                    l57Var.t();
                    dq8 dq8Var = h47Var.b;
                    oq8 a0 = f77Var.a0(f77Var.b0(oq8Var));
                    if (cl2Var.B(j47Var)) {
                        dqe dqeVar = a0.j;
                        l0f l0fVar = a0.F;
                        cl2Var.K();
                        uu2 uu2Var = (uu2) ((bu) cl2Var.c).get(j47Var);
                        if (uu2Var != null) {
                            uu2Var.h = dqeVar;
                            uu2Var.i = l0fVar;
                        }
                    }
                    MediaSession.Token token = ((s47) l57Var.h.p.b).c.b;
                    l57Var.t();
                    fv5 fv5Var = h47Var.c;
                    if (fv5Var == null) {
                        l57Var.t();
                        fv5Var = l57Var.y;
                    }
                    fv5 fv5Var2 = h47Var.d;
                    if (fv5Var2 == null) {
                        l57Var.t();
                        fv5Var2 = l57Var.z;
                    }
                    l57Var.t();
                    fv5 fv5Var3 = fv5Var;
                    gj9 gj9Var = l57Var.r;
                    fv5 fv5Var4 = fv5Var2;
                    ija ijaVar = h47Var.a;
                    dq8 q = sq8Var.q();
                    Bundle bundle = new Bundle(l57Var.j.a.d);
                    Bundle bundle2 = h47Var.e;
                    if (bundle2 == null) {
                        l57Var.t();
                        bundle2 = l57Var.A;
                    }
                    xu2 xu2Var = new xu2(f77Var, fv5Var3, fv5Var4, gj9Var, ijaVar, dq8Var, q, bundle, bundle2, a0, token);
                    if (!l57Var.i()) {
                        try {
                            ((uq5) vq5Var).a(x.l(), xu2Var.a(j47Var.c));
                            z = true;
                        } catch (RemoteException unused) {
                        }
                        if (!z) {
                            z0i.a(vq5Var);
                            return;
                        } else {
                            if (l57Var.x && l57.j(j47Var)) {
                                return;
                            }
                            l57Var.e.getClass();
                            return;
                        }
                    }
                }
            }
            z0i.a(vq5Var);
        } catch (Throwable th) {
            if (0 == 0) {
                z0i.a(vq5Var);
            }
            throw th;
        }
    }

    public final bqb p(g9 g9Var) {
        ArrayList arrayList = (ArrayList) this.d;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            bqb bqbVar = (bqb) arrayList.get(i);
            if (bqbVar != null && bqbVar.b == g9Var) {
                return bqbVar;
            }
        }
        bqb bqbVar2 = new bqb((Context) this.c, g9Var);
        arrayList.add(bqbVar2);
        return bqbVar2;
    }

    public final ArrayList q() {
        ArrayList arrayList = new ArrayList();
        for (pv4 pv4Var : ((HashMap) this.c).values()) {
            if (pv4Var != null) {
                arrayList.add(pv4Var);
            }
        }
        return arrayList;
    }

    public final ArrayList r() {
        ArrayList arrayList = new ArrayList();
        for (pv4 pv4Var : ((HashMap) this.c).values()) {
            if (pv4Var != null) {
                arrayList.add(pv4Var.c);
            } else {
                arrayList.add(null);
            }
        }
        return arrayList;
    }

    public final List s() {
        ArrayList arrayList;
        if (((ArrayList) this.b).isEmpty()) {
            return Collections.EMPTY_LIST;
        }
        synchronized (((ArrayList) this.b)) {
            arrayList = new ArrayList((ArrayList) this.b);
        }
        return arrayList;
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x0031, code lost:
    
        return false;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean t() {
        ArrayList arrayList = (ArrayList) this.b;
        int i = 0;
        while (true) {
            if (i >= arrayList.size()) {
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    i1f i1fVar = (i1f) arrayList.get(i2);
                    if (i1fVar.b == i1fVar.a.size()) {
                    }
                }
                return true;
            }
            if (((i1f) arrayList.get(i)).b == -1) {
                break;
            }
            i++;
        }
    }

    public final void u(pv4 pv4Var) {
        au4 au4Var = pv4Var.c;
        String str = au4Var.e;
        HashMap hashMap = (HashMap) this.c;
        if (hashMap.get(str) != null) {
            return;
        }
        hashMap.put(au4Var.e, pv4Var);
        if (cv4.K(2)) {
            Log.v("FragmentManager", "Added fragment to active set " + au4Var);
        }
    }

    public final void v(pv4 pv4Var) {
        HashMap hashMap = (HashMap) this.c;
        au4 au4Var = pv4Var.c;
        if (au4Var.W) {
            ((fv4) this.e).f(au4Var);
        }
        if (hashMap.get(au4Var.e) == pv4Var && ((pv4) hashMap.put(au4Var.e, null)) != null && cv4.K(2)) {
            Log.v("FragmentManager", "Removed fragment from active set " + au4Var);
        }
    }

    public final void w() {
        long uptimeMillis = SystemClock.uptimeMillis();
        Iterator it = ((LinkedHashMap) this.e).values().iterator();
        while (it.hasNext()) {
            g(uptimeMillis, (long[]) it.next());
        }
        this.e = new LinkedHashMap();
    }

    public final boolean x(g9 g9Var, MenuItem menuItem) {
        return ((ActionMode.Callback) this.b).onActionItemClicked(p(g9Var), new x97((Context) this.c, (gqb) menuItem));
    }

    public final boolean y(g9 g9Var, p97 p97Var) {
        ActionMode.Callback callback = (ActionMode.Callback) this.b;
        bqb p = p(g9Var);
        qva qvaVar = (qva) this.e;
        Menu menu = (Menu) qvaVar.get(p97Var);
        if (menu == null) {
            menu = new na7((Context) this.c, p97Var);
            qvaVar.put(p97Var, menu);
        }
        return callback.onCreateActionMode(p, menu);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [byte] */
    /* JADX WARN: Type inference failed for: r2v1, types: [int] */
    /* JADX WARN: Type inference failed for: r2v3, types: [int] */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v6 */
    public final void z() {
        boolean z;
        if (((yzf) this.c) == null) {
            yzf yzfVar = (yzf) ((ArrayDeque) this.b).pollFirst();
            this.c = yzfVar;
            if (yzfVar != null) {
                ?? r2 = 0;
                r2 = 0;
                r2 = 0;
                r2 = 0;
                wzf wzfVar = new wzf(this, yzfVar, r2);
                this.d = wzfVar;
                nm.i3(wzfVar, 10000L);
                r79 r79Var = yzfVar.b;
                String str = r79Var.b;
                String str2 = r79Var.f;
                xzf xzfVar = new xzf(this, yzfVar);
                wp3 k = d0g.k(str);
                byte[] f2 = d0g.f(str2);
                if (k != null && f2 != null) {
                    byte b = 1;
                    try {
                        z = p0g.a("WEB_MESSAGE_LISTENER");
                    } catch (Throwable th) {
                        ug4.g(th, true);
                        z = false;
                    }
                    if (z) {
                        synchronized (d0g.y) {
                            d0g d0gVar = d0g.A;
                            if (d0gVar != null) {
                                d0gVar.q();
                                d0g.A = null;
                            }
                            try {
                                d0g d0gVar2 = new d0g(k, str2, f2);
                                d0g.A = d0gVar2;
                                d0gVar2.x = xzfVar;
                                ft ftVar = ft.f;
                                if (ftVar != null) {
                                    ftVar.d.add(d0gVar2);
                                }
                                d0gVar2.j.execute(new a0g(d0gVar2, b));
                                nm.h3(new a0g(d0gVar2, (byte) 2));
                                r2 = d0g.A.i.getLocalPort();
                            } catch (Exception e) {
                                ug4.g(e, true);
                                d0g d0gVar3 = d0g.A;
                                if (d0gVar3 != null) {
                                    d0gVar3.q();
                                    d0g.A = null;
                                }
                            }
                        }
                    }
                }
                yzfVar.d = r2;
                if (r2 == 0) {
                    l(yzfVar);
                }
            }
        }
    }

    @Override // me9
    public final void b0() {
    }

    public /* synthetic */ zzf(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.e = obj;
        this.b = obj2;
        this.c = obj3;
        this.d = obj4;
    }

    public /* synthetic */ zzf(Object obj, Object obj2, Object obj3, Object obj4, boolean z, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }

    public zzf(byte b) {
        this.a = b;
        switch (b) {
            case 6:
                this.b = new ArrayList();
                this.c = new HashMap();
                this.d = new HashMap();
                break;
            case 10:
                this.b = new sp7(0);
                this.d = new HashSet();
                long currentTimeMillis = (System.currentTimeMillis() / 1000) + 2082844800;
                this.e = new tp7(currentTimeMillis, currentTimeMillis);
                break;
            case 12:
                this.b = new ArrayList();
                this.c = new ArrayList();
                break;
            default:
                this.b = new ArrayDeque();
                break;
        }
    }

    public zzf(Context context) {
        this.a = (byte) 2;
        this.b = context != null ? context.getApplicationContext() : null;
        this.d = ach.a;
        if (context == null) {
            this.e = q10.f;
        }
    }

    public zzf(i93 i93Var, o93 o93Var, v88 v88Var) {
        this.a = (byte) 13;
        this.b = i93Var;
        this.c = o93Var;
        this.d = v88Var;
    }

    public zzf(Context context, ActionMode.Callback callback) {
        this.a = (byte) 18;
        this.c = context;
        this.b = callback;
        this.d = new ArrayList();
        this.e = new qva(0);
    }

    public zzf(ArrayList arrayList, ArrayList arrayList2) {
        this.a = (byte) 1;
        this.b = arrayList;
        this.d = new SparseBooleanArray();
        this.c = new bu(0);
        int size = arrayList.size();
        int i = TLObject.FLAG_31;
        i88 i88Var = null;
        for (int i2 = 0; i2 < size; i2++) {
            i88 i88Var2 = (i88) arrayList.get(i2);
            int i3 = i88Var2.e;
            if (i3 > i) {
                i88Var = i88Var2;
                i = i3;
            }
        }
        this.e = i88Var;
    }

    public zzf(String str) {
        this.a = (byte) 3;
        this.c = new ArrayList();
        this.d = new ArrayList();
        this.e = new ArrayList();
        this.b = str;
    }

    public zzf(dz0 dz0Var) {
        this.a = (byte) 20;
        this.c = new ArrayList();
        this.d = new ArrayList();
        this.b = new WeakReference(dz0Var);
    }

    public /* synthetic */ zzf(byte b, boolean z) {
        this.a = b;
    }

    public zzf(gj9 gj9Var, cs7 cs7Var, kf4 kf4Var, cs7 cs7Var2) {
        Object obj;
        this.a = (byte) 11;
        if (gj9Var != null) {
            obj = fv5.q(gj9Var);
        } else {
            yr4 yr4Var = fv5.b;
            obj = gj9.e;
        }
        this.b = obj;
        this.c = cs7Var;
        this.d = kf4Var;
        this.e = cs7Var2;
    }

    public zzf(bs3 bs3Var, HashSet hashSet, xf xfVar) {
        this.a = (byte) 5;
        this.e = new LinkedHashMap();
        this.b = bs3Var;
        this.c = hashSet;
        this.d = xfVar;
    }

    public zzf(JSONObject jSONObject) {
        this.a = (byte) 7;
        this.b = jSONObject.getString("clientId");
        this.c = jSONObject.has("challengeAnswer") ? Base64.decode(jSONObject.getString("challengeAnswer"), 2) : null;
        this.d = jSONObject.has("body") ? Base64.decode(jSONObject.getString("body"), 2) : null;
    }

    public zzf(pa3 pa3Var, List list) {
        this.a = (byte) 4;
        this.e = pa3Var;
        this.b = new tr7();
        this.c = agh.a();
        this.d = nn2.k(list);
    }

    public zzf(ht2 ht2Var) {
        this.a = (byte) 19;
        this.b = new ArrayList();
        for (int i = 0; i < ht2Var.b.size(); i++) {
            ((ArrayList) this.b).add(new i1f());
        }
        this.c = new SparseArray();
        this.d = new SparseBooleanArray();
        this.e = new SparseIntArray();
    }

    @Override // me9
    public final void a0(Canvas canvas, RectF rectF, float f2, float f3, float f4, int i, boolean z) {
    }
}
