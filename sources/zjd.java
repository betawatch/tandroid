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
import android.util.SparseBooleanArray;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.graphics.drawable.IconCompat;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.concurrent.CopyOnWriteArraySet;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class zjd implements tc9, z05, gk9, kr9 {
    public static volatile zjd f;
    public static final yc8 h = new yc8();
    public final /* synthetic */ byte a;
    public Object b;
    public Object c;
    public Object d;
    public Object e;

    public zjd(me6 me6Var) {
        this.a = (byte) 7;
        LinearLayout linearLayout = new LinearLayout(me6Var.getContext());
        this.e = linearLayout;
        linearLayout.setPadding(cm.M(4.0f), cm.M(2.0f), cm.M(4.0f), cm.M(2.0f));
        if (me6Var.I) {
            TextView textView = new TextView(me6Var.getContext());
            this.d = textView;
            linearLayout.addView(textView);
            textView.getLayoutParams().width = cm.M(36.0f);
            textView.setVisibility(8);
            textView.setTypeface(cm.o());
            textView.setTextSize(1, 13.0f);
        }
        TextView textView2 = new TextView(me6Var.getContext());
        this.c = textView2;
        linearLayout.addView(textView2, zdf.k(0.0f, 0.0f, 20.0f, 0.0f, -2, -2));
        bn bnVar = new bn(me6Var.getContext());
        this.b = bnVar;
        linearLayout.addView(bnVar, zdf.o(-1, -2));
        textView2.setGravity(8388611);
        bnVar.setGravity(8388613);
        bnVar.setTypeface(cm.o());
        bnVar.setTextSize(1, 13.0f);
        textView2.setTextSize(1, 13.0f);
    }

    @Override // gk9
    public final boolean A() {
        byte b = this.a;
        return true;
    }

    @Override // gk9
    public final boolean E() {
        byte b = this.a;
        return false;
    }

    @Override // gk9
    public final void K(Canvas canvas, RectF rectF, float f2, float f3, float f4, int i, boolean z) {
        byte b = this.a;
    }

    @Override // gk9
    public final void O() {
        byte b = this.a;
    }

    @Override // gk9
    public final boolean S() {
        byte b = this.a;
        return false;
    }

    public final void a(x18 x18Var) {
        ((ArrayList) this.b).add(x18Var);
    }

    @Override // kr9
    public final void b() {
        cm.g3(new er9((zw1) this.b, (Activity) this.c, (f6c) this.d, (ug7) this.e, (byte) 2), 200L);
    }

    public final void c(cs7 cs7Var) {
        if (cs7Var instanceof iu7) {
            this.b = (iu7) cs7Var;
            return;
        }
        if (cs7Var instanceof gu7) {
            this.c = (gu7) cs7Var;
            return;
        }
        if (cs7Var instanceof ju7) {
            this.e = (ju7) cs7Var;
        } else if (cs7Var instanceof oy6) {
            ((HashSet) this.d).add((oy6) cs7Var);
        } else {
            nn6.k("Unsupported metadata");
        }
    }

    public final Object clone() {
        switch (this.a) {
            case 11:
                zjd zjdVar = new zjd((byte) 11);
                zjdVar.b = new ArrayList((ArrayList) this.b);
                zjdVar.c = new ArrayList((ArrayList) this.c);
                zjdVar.d = (String) this.d;
                zjdVar.e = (String) this.e;
                return zjdVar;
            default:
                return super.clone();
        }
    }

    public final void d(Canvas canvas, int i) {
        ArrayList arrayList = (ArrayList) this.d;
        canvas.clipRect(0, 0, i, cm.M(14.66f));
        RectF rectF = cm.P;
        float f2 = i;
        rectF.set(0.0f, 0.0f, f2, cm.M(14.66f));
        canvas.saveLayerAlpha(rectF, v18.d4, 31);
        if (on6.a0) {
            canvas.translate(f2, 0.0f);
        }
        int M = i - cm.M(25.0f);
        int i2 = 0;
        while (i2 < arrayList.size()) {
            zk3 zk3Var = (zk3) arrayList.get(i2);
            M = wz8.C(4.0f, zk3Var.g, M);
            if (M < 0) {
                break;
            }
            if (on6.a0) {
                canvas.translate(-zk3Var.g, 0.0f);
                zk3Var.a(canvas);
                canvas.translate(-cm.M(4.0f), 0.0f);
            } else {
                zk3Var.a(canvas);
                canvas.translate(cm.M(4.0f) + zk3Var.g, 0.0f);
            }
            i2++;
        }
        if (i2 < arrayList.size()) {
            int size = arrayList.size() - i2;
            zk3 zk3Var2 = (zk3) this.e;
            if (zk3Var2 == null || zk3Var2.a != size) {
                yk3 yk3Var = (yk3) this.b;
                zk3 zk3Var3 = new zk3();
                zk3Var3.a = size;
                y2c y2cVar = new y2c(le9.l(size, "+"), 10.0f, cm.o());
                y2cVar.q(yk3Var);
                zk3Var3.c = y2cVar;
                int M2 = cm.M(9.32f);
                y2c y2cVar2 = zk3Var3.c;
                zk3Var3.g = M2 + ((int) y2cVar2.c);
                y2cVar2.h();
                int i3 = j6c.h8;
                zk3Var3.f = i3;
                zk3Var3.e = true;
                zk3Var3.d = j6c.v0(null, i3, false);
                this.e = zk3Var3;
                zk3Var2 = zk3Var3;
            }
            if (on6.a0) {
                canvas.translate(-zk3Var2.g, 0.0f);
                ((zk3) this.e).a(canvas);
                canvas.translate(-cm.M(4.0f), 0.0f);
            } else {
                zk3Var2.a(canvas);
                canvas.translate(cm.M(4.0f) + ((zk3) this.e).g, 0.0f);
            }
        }
        canvas.restore();
    }

    @Override // kr9
    public final void e() {
        cm.g3(new io1((zw1) this.b, (ug7) this.e, (byte) 8), 200L);
    }

    @Override // z05
    public final void g(Throwable th) {
        ((pb7) this.e).c.remove((v87) this.b);
        tkf.a((kv5) this.d);
    }

    @Override // uc9
    public final Object get() {
        return new xq4((aq4) ((x16) this.b).a, (gsa) ((tc9) this.c).get(), (i13) ((x16) this.d).a, (esa) ((tc9) this.e).get());
    }

    public final void i(i28 i28Var) {
        Bundle bundle = new Bundle();
        if (!((ArrayList) this.b).isEmpty()) {
            ArrayList<? extends Parcelable> arrayList = new ArrayList<>(((ArrayList) this.b).size());
            ArrayList arrayList2 = (ArrayList) this.b;
            int size = arrayList2.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList2.get(i);
                i++;
                x18 x18Var = (x18) obj;
                IconCompat a = x18Var.a();
                boolean z = x18Var.d;
                Bundle bundle2 = x18Var.a;
                Notification.Action.Builder a2 = t28.a(a != null ? kbf.a(a, null) : null, x18Var.h, x18Var.i);
                Bundle bundle3 = new Bundle(bundle2);
                bundle3.putBoolean("android.support.allowGeneratedReplies", z);
                int i2 = Build.VERSION.SDK_INT;
                if (i2 >= 24) {
                    u28.a(a2, z);
                }
                if (i2 >= 31) {
                    v28.a(a2, false);
                }
                s28.a(a2, bundle3);
                rp9[] rp9VarArr = x18Var.c;
                if (rp9VarArr != null) {
                    for (RemoteInput remoteInput : rp9.a(rp9VarArr)) {
                        s28.b(a2, remoteInput);
                    }
                }
                arrayList.add(s28.c(a2));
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
        Bundle bundle4 = i28Var.v;
        if (bundle4 == null) {
            bundle4 = new Bundle();
            i28Var.v = bundle4;
        }
        bundle4.putBundle("android.wearable.EXTENSIONS", bundle);
    }

    public final void j(yjd yjdVar) {
        if (((yjd) this.c) != yjdVar) {
            return;
        }
        wjd wjdVar = (wjd) this.d;
        if (wjdVar != null) {
            cm.r(wjdVar);
            this.d = null;
        }
        wjd wjdVar2 = (wjd) this.e;
        if (wjdVar2 != null) {
            cm.r(wjdVar2);
            this.e = null;
        }
        synchronized (dkd.y) {
            dkd dkdVar = dkd.A;
            if (dkdVar != null) {
                dkdVar.q();
                dkd.A = null;
            }
        }
        this.c = null;
        yjdVar.c.run(-1L);
        n();
    }

    public final boolean k() {
        return ((ArrayList) this.d).isEmpty();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [byte] */
    /* JADX WARN: Type inference failed for: r2v1, types: [int] */
    /* JADX WARN: Type inference failed for: r2v3, types: [int] */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v6 */
    public final void n() {
        boolean z;
        if (((yjd) this.c) == null) {
            yjd yjdVar = (yjd) ((ArrayDeque) this.b).pollFirst();
            this.c = yjdVar;
            if (yjdVar != null) {
                ?? r2 = 0;
                r2 = 0;
                r2 = 0;
                r2 = 0;
                wjd wjdVar = new wjd(this, yjdVar, r2);
                this.d = wjdVar;
                cm.g3(wjdVar, 10000L);
                jd9 jd9Var = yjdVar.b;
                String str = jd9Var.b;
                String str2 = jd9Var.f;
                xjd xjdVar = new xjd(this, yjdVar);
                e29 k = dkd.k(str);
                byte[] f2 = dkd.f(str2);
                if (k != null && f2 != null) {
                    byte b = 1;
                    try {
                        z = pkd.a("WEB_MESSAGE_LISTENER");
                    } catch (Throwable th) {
                        pj4.g(th, true);
                        z = false;
                    }
                    if (z) {
                        synchronized (dkd.y) {
                            dkd dkdVar = dkd.A;
                            if (dkdVar != null) {
                                dkdVar.q();
                                dkd.A = null;
                            }
                            try {
                                dkd dkdVar2 = new dkd(k, str2, f2);
                                dkd.A = dkdVar2;
                                dkdVar2.x = xjdVar;
                                us usVar = us.f;
                                if (usVar != null) {
                                    usVar.d.add(dkdVar2);
                                }
                                dkdVar2.j.execute(new akd(dkdVar2, b));
                                cm.f3(new akd(dkdVar2, (byte) 2));
                                r2 = dkd.A.i.getLocalPort();
                            } catch (Exception e) {
                                pj4.g(e, true);
                                dkd dkdVar3 = dkd.A;
                                if (dkdVar3 != null) {
                                    dkdVar3.q();
                                    dkd.A = null;
                                }
                            }
                        }
                    }
                }
                yjdVar.d = r2;
                if (r2 == 0) {
                    j(yjdVar);
                }
            }
        }
    }

    @Override // kr9
    public final void o() {
        zw1 zw1Var = (zw1) this.b;
        zw1Var.showDialog(new m09((e) zw1Var, 3, true));
    }

    @Override // z05
    public final void onSuccess(Object obj) {
        t87 t87Var = (t87) obj;
        kv5 kv5Var = (kv5) this.d;
        w97 w97Var = (w97) this.c;
        pb7 pb7Var = (pb7) this.e;
        CopyOnWriteArraySet copyOnWriteArraySet = pb7Var.c;
        p97 p97Var = pb7Var.b;
        v87 v87Var = (v87) this.b;
        copyOnWriteArraySet.remove(v87Var);
        boolean z = false;
        try {
            if (!w97Var.i()) {
                ib7 ib7Var = (ib7) v87Var.e;
                ib7Var.getClass();
                IBinder asBinder = ib7Var.a.asBinder();
                t87Var.getClass();
                if (p97Var.b0(v87Var)) {
                    v0e.g("MediaSessionStub", "Controller " + v87Var + " has sent connection request multiple times");
                }
                p97Var.e(asBinder, v87Var, t87Var.a, t87Var.b);
                s01 V = p97Var.V(v87Var);
                if (V == null) {
                    v0e.g("MediaSessionStub", "Ignoring connection request from unknown controller info");
                } else {
                    w97Var.t();
                    cw8 cw8Var = w97Var.t;
                    yv8 yv8Var = w97Var.s;
                    w97Var.t();
                    nv8 nv8Var = t87Var.b;
                    yv8 a0 = pb7Var.a0(pb7Var.b0(yv8Var));
                    if (p97Var.b0(v87Var)) {
                        uac uacVar = a0.j;
                        ykc ykcVar = a0.F;
                        p97Var.H0();
                        qw2 qw2Var = (qw2) ((rt) p97Var.c).get(v87Var);
                        if (qw2Var != null) {
                            qw2Var.h = uacVar;
                            qw2Var.i = ykcVar;
                        }
                    }
                    MediaSession.Token token = ((e97) w97Var.h.p.a).c.b;
                    w97Var.t();
                    uz5 uz5Var = t87Var.c;
                    if (uz5Var == null) {
                        w97Var.t();
                        uz5Var = w97Var.y;
                    }
                    uz5 uz5Var2 = t87Var.d;
                    if (uz5Var2 == null) {
                        w97Var.t();
                        uz5Var2 = w97Var.z;
                    }
                    w97Var.t();
                    uz5 uz5Var3 = uz5Var;
                    hp9 hp9Var = w97Var.r;
                    uz5 uz5Var4 = uz5Var2;
                    nqa nqaVar = t87Var.a;
                    nv8 q = cw8Var.q();
                    Bundle bundle = new Bundle(w97Var.j.a.d);
                    Bundle bundle2 = t87Var.e;
                    if (bundle2 == null) {
                        w97Var.t();
                        bundle2 = w97Var.A;
                    }
                    tw2 tw2Var = new tw2(pb7Var, uz5Var3, uz5Var4, hp9Var, nqaVar, nv8Var, q, bundle, bundle2, a0, token);
                    if (!w97Var.i()) {
                        try {
                            ((jv5) kv5Var).a(V.d(), tw2Var.a(v87Var.c));
                            z = true;
                        } catch (RemoteException unused) {
                        }
                        if (!z) {
                            tkf.a(kv5Var);
                            return;
                        } else {
                            if (w97Var.x && w97.j(v87Var)) {
                                return;
                            }
                            w97Var.e.getClass();
                            return;
                        }
                    }
                }
            }
            tkf.a(kv5Var);
        } catch (Throwable th) {
            if (0 == 0) {
                tkf.a(kv5Var);
            }
            throw th;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00f2  */
    @Override // gk9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void z(View view, vk9 vk9Var, boolean z, boolean z2) {
        float f2;
        float f3;
        wk9 wk9Var;
        tk9 k;
        float f4;
        int i;
        float f5;
        float f6;
        float f7;
        wk9 wk9Var2;
        tk9 k2;
        float f8;
        int i2;
        float f9;
        float f10 = 0.0f;
        switch (this.a) {
            case 13:
                zw1 zw1Var = (zw1) this.b;
                ch0 R6 = zw1Var.R6(((ug7) this.c).f1(), true);
                if (R6 instanceof bf2) {
                    wk9 wk9Var3 = ((bf2) R6).R;
                    tk9 k3 = wk9Var3.k(vk9Var);
                    if (k3 == null) {
                        f5 = 0.0f;
                        f2 = f10;
                        f3 = f5;
                        zw1Var.Ab(R6, (ug7) this.c, (hk9) this.d, view, f2, f3, vk9Var, false, (vk9Var == null && vk9Var.a) ? true : z, z2, false);
                        ((xx8) this.e).b(false);
                        break;
                    } else {
                        f10 = wk9Var3.b + k3.w + (k3.z / 2.0f);
                        f4 = wk9Var3.c + k3.x;
                        i = k3.A;
                    }
                } else if (!(R6 instanceof hn1) || (k = (wk9Var = ((hn1) R6).d0).k(vk9Var)) == null) {
                    f2 = 0.0f;
                    f3 = 0.0f;
                    zw1Var.Ab(R6, (ug7) this.c, (hk9) this.d, view, f2, f3, vk9Var, false, (vk9Var == null && vk9Var.a) ? true : z, z2, false);
                    ((xx8) this.e).b(false);
                } else {
                    f10 = wk9Var.b + k.w + (k.z / 2.0f);
                    f4 = wk9Var.c + k.x;
                    i = k.A;
                }
                f5 = (i / 2.0f) + f4;
                f2 = f10;
                f3 = f5;
                zw1Var.Ab(R6, (ug7) this.c, (hk9) this.d, view, f2, f3, vk9Var, false, (vk9Var == null && vk9Var.a) ? true : z, z2, false);
                ((xx8) this.e).b(false);
                break;
            default:
                zw1 zw1Var2 = (zw1) this.b;
                ch0 R62 = zw1Var2.R6(((ug7) this.c).f1(), true);
                if (R62 instanceof bf2) {
                    wk9 wk9Var4 = ((bf2) R62).R;
                    tk9 k4 = wk9Var4.k(vk9Var);
                    if (k4 == null) {
                        f9 = 0.0f;
                        f6 = f10;
                        f7 = f9;
                        zw1Var2.Ab(R62, (ug7) this.c, (hk9) this.d, view, f6, f7, vk9Var, false, (vk9Var == null && vk9Var.a) ? true : z, z2, false);
                        ((ecc) this.e).b(false);
                        break;
                    } else {
                        f10 = wk9Var4.b + k4.w + (k4.z / 2.0f);
                        f8 = wk9Var4.c + k4.x;
                        i2 = k4.A;
                    }
                } else if (!(R62 instanceof hn1) || (k2 = (wk9Var2 = ((hn1) R62).d0).k(vk9Var)) == null) {
                    f6 = 0.0f;
                    f7 = 0.0f;
                    zw1Var2.Ab(R62, (ug7) this.c, (hk9) this.d, view, f6, f7, vk9Var, false, (vk9Var == null && vk9Var.a) ? true : z, z2, false);
                    ((ecc) this.e).b(false);
                } else {
                    f10 = wk9Var2.b + k2.w + (k2.z / 2.0f);
                    f8 = wk9Var2.c + k2.x;
                    i2 = k2.A;
                }
                f9 = (i2 / 2.0f) + f8;
                f6 = f10;
                f7 = f9;
                zw1Var2.Ab(R62, (ug7) this.c, (hk9) this.d, view, f6, f7, vk9Var, false, (vk9Var == null && vk9Var.a) ? true : z, z2, false);
                ((ecc) this.e).b(false);
                break;
        }
    }

    private final void l() {
    }

    private final void m() {
    }

    public /* synthetic */ zjd(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }

    public /* synthetic */ zjd(Object obj, Object obj2, Object obj3, Object obj4, boolean z, byte b) {
        this.a = b;
        this.e = obj;
        this.b = obj2;
        this.c = obj3;
        this.d = obj4;
    }

    public zjd(q13 q13Var, mc3 mc3Var, ok1 ok1Var) {
        this.a = (byte) 15;
        this.b = q13Var;
        this.c = ok1Var;
        this.d = rhe.a(ConnectionsManager.DEFAULT_DATACENTER_ID, null, 6);
        this.e = new sud((byte) 7);
        z66 z66Var = (z66) q13Var.c().get(bt7.b);
        if (z66Var != null) {
            z66Var.invokeOnCompletion(new mv7(mc3Var, this, (byte) 1));
        }
    }

    public zjd(yk3 yk3Var) {
        this.a = (byte) 4;
        this.c = new ArrayList();
        this.d = new ArrayList();
        this.e = null;
        this.b = yk3Var;
    }

    public zjd(byte b) {
        this.a = b;
        switch (b) {
            case 9:
                this.b = new iu7(0);
                this.d = new HashSet();
                long currentTimeMillis = (System.currentTimeMillis() / 1000) + 2082844800;
                this.e = new ju7(currentTimeMillis, currentTimeMillis);
                break;
            case 10:
            default:
                this.b = new ArrayDeque();
                break;
            case 11:
                this.b = new ArrayList();
                this.c = new ArrayList();
                break;
        }
    }

    public zjd(Context context) {
        this.a = (byte) 2;
        this.b = context != null ? context.getApplicationContext() : null;
        this.d = ewe.a;
        if (context == null) {
            this.e = h10.f;
        }
    }

    public zjd(ib3 ib3Var, ob3 ob3Var, nd8 nd8Var) {
        this.a = (byte) 12;
        this.b = ib3Var;
        this.c = ob3Var;
        this.d = nd8Var;
    }

    public zjd(ArrayList arrayList, ArrayList arrayList2) {
        this.a = (byte) 1;
        this.b = arrayList;
        this.d = new SparseBooleanArray();
        this.c = new rt(0);
        int size = arrayList.size();
        int i = TLObject.FLAG_31;
        ad8 ad8Var = null;
        for (int i2 = 0; i2 < size; i2++) {
            ad8 ad8Var2 = (ad8) arrayList.get(i2);
            int i3 = ad8Var2.e;
            if (i3 > i) {
                ad8Var = ad8Var2;
                i = i3;
            }
        }
        this.e = ad8Var;
    }

    public /* synthetic */ zjd(byte b, boolean z) {
        this.a = b;
    }

    public zjd(hp9 hp9Var, uw7 uw7Var, lu4 lu4Var, uw7 uw7Var2) {
        Object obj;
        this.a = (byte) 10;
        if (hp9Var != null) {
            obj = uz5.q(hp9Var);
        } else {
            xu4 xu4Var = uz5.b;
            obj = hp9.e;
        }
        this.b = obj;
        this.c = uw7Var;
        this.d = lu4Var;
        this.e = uw7Var2;
    }

    private final void f(Canvas canvas, RectF rectF, float f2, float f3, float f4, int i, boolean z) {
    }

    private final void h(Canvas canvas, RectF rectF, float f2, float f3, float f4, int i, boolean z) {
    }
}
