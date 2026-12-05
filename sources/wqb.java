// default package

import android.content.Context;
import android.content.pm.PackageManager;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Parcel;
import android.os.PowerManager;
import android.text.TextUtils;
import android.text.style.CharacterStyle;
import android.util.Log;
import android.view.View;
import android.view.WindowInsetsAnimation;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import j$.util.Objects;
import j$.util.concurrent.ConcurrentHashMap;
import java.lang.ref.ReferenceQueue;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class wqb implements fd2, ux7, OnCompleteListener, hg9, gld, gmd {
    public final /* synthetic */ byte a;
    public Object b;
    public Object c;

    public wqb(byte b) {
        this.a = b;
        switch (b) {
            case 14:
                this.b = new ConcurrentHashMap(16, 0.75f, 10);
                this.c = new ReferenceQueue();
                break;
            default:
                this.b = new skc();
                break;
        }
    }

    public static String j(wqb wqbVar) {
        List<String> list = (List) wqbVar.c;
        StringBuilder sb = new StringBuilder("com.google.android.gms.cast.CATEGORY_CAST");
        String str = (String) wqbVar.b;
        if (str != null) {
            String upperCase = str.toUpperCase(Locale.ROOT);
            if (!upperCase.matches("[A-F0-9]+")) {
                zf6.i("Invalid application ID: ".concat(str));
                return null;
            }
            sb.append("/");
            sb.append(upperCase);
        }
        if (list != null) {
            if (list.isEmpty()) {
                zf6.i("Must specify at least one namespace");
                return null;
            }
            if (str == null) {
                sb.append("/");
            }
            sb.append("/");
            boolean z = true;
            for (String str2 : list) {
                re1.b(str2);
                if (!z) {
                    sb.append(",");
                }
                if (!re1.a.matcher(str2).matches()) {
                    StringBuilder sb2 = new StringBuilder(str2.length());
                    for (int i = 0; i < str2.length(); i++) {
                        char charAt = str2.charAt(i);
                        if ((charAt < 'A' || charAt > 'Z') && ((charAt < 'a' || charAt > 'z') && !((charAt >= '0' && charAt <= '9') || charAt == '_' || charAt == '-' || charAt == '.' || charAt == ':'))) {
                            sb2.append(String.format("%%%04x", Integer.valueOf(charAt)));
                        } else {
                            sb2.append(charAt);
                        }
                    }
                    str2 = sb2.toString();
                }
                sb.append(str2);
                z = false;
            }
        }
        if (str == null && list == null) {
            sb.append("/");
        }
        if (list == null) {
            sb.append("/");
        }
        sb.append("//ALLOW_IPV6");
        return sb.toString();
    }

    @Override // ux7
    public final tad A0(View view, tad tadVar) {
        vpc vpcVar = (vpc) this.c;
        tad i = zoc.i(view, tadVar);
        if (i.a.n()) {
            return i;
        }
        Rect rect = (Rect) this.b;
        rect.left = i.b();
        rect.top = i.d();
        rect.right = i.c();
        rect.bottom = i.a();
        int childCount = vpcVar.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            tad b = zoc.b(vpcVar.getChildAt(i2), i);
            rect.left = Math.min(b.b(), rect.left);
            rect.top = Math.min(b.d(), rect.top);
            rect.right = Math.min(b.c(), rect.right);
            rect.bottom = Math.min(b.a(), rect.bottom);
        }
        return i.f(rect.left, rect.top, rect.right, rect.bottom);
    }

    @Override // fd2
    public final boolean B1(pm pmVar) {
        return false;
    }

    @Override // fd2
    public final boolean E(ld2 ld2Var, TLRPC.TodoItem todoItem) {
        return false;
    }

    @Override // fd2
    public final boolean H0(ld2 ld2Var, TLRPC.TodoItem todoItem, boolean z) {
        return false;
    }

    @Override // fd2
    public final boolean K() {
        return false;
    }

    @Override // fd2
    public final qk8 K1() {
        return null;
    }

    @Override // fd2
    public final boolean M1(long j) {
        return ((crb) this.c).s;
    }

    @Override // fd2
    public final boolean N() {
        return false;
    }

    @Override // fd2
    public final String N0(ld2 ld2Var) {
        return null;
    }

    @Override // fd2
    public final int O() {
        return 0;
    }

    @Override // fd2
    public final int Q(ld2 ld2Var) {
        return 0;
    }

    @Override // fd2
    public final boolean Q0(ld2 ld2Var, TL_iv.PageBlock pageBlock) {
        return false;
    }

    @Override // fd2
    public final kw1 S() {
        return null;
    }

    @Override // fd2
    public final boolean S1(e97 e97Var) {
        return true;
    }

    @Override // fd2
    public final boolean W1(ld2 ld2Var, TLRPC.User user) {
        return false;
    }

    @Override // fd2
    public final boolean X1(ld2 ld2Var) {
        return false;
    }

    @Override // fd2
    public final boolean Z() {
        return false;
    }

    public final View a(int i, int i2, int i3, int i4) {
        s22 s22Var = (s22) this.c;
        loc locVar = (loc) this.b;
        int A = locVar.A();
        int I = locVar.I();
        int i5 = i2 > i ? 1 : -1;
        View view = null;
        while (i != i2) {
            View Q = locVar.Q(i);
            int r = locVar.r(Q);
            int T = locVar.T(Q);
            s22Var.b = A;
            s22Var.c = I;
            s22Var.d = r;
            s22Var.e = T;
            if (i3 != 0) {
                s22Var.a = i3;
                if (s22Var.a()) {
                    return Q;
                }
            }
            if (i4 != 0) {
                s22Var.a = i4;
                if (s22Var.a()) {
                    view = Q;
                }
            }
            i += i5;
        }
        return view;
    }

    @Override // fd2
    public final CharacterStyle a0(ld2 ld2Var) {
        return null;
    }

    @Override // hg9
    public final void accept(Object obj, Object obj2) {
        int i;
        byte b = 1;
        switch (this.a) {
            case 8:
                wfd wfdVar = new wfd((sd4) this.b, (TaskCompletionSource) obj2, b);
                nfd nfdVar = (nfd) ((lgd) obj).k();
                so soVar = (so) this.c;
                Parcel c = nfdVar.c();
                bfd.c(c, wfdVar);
                bfd.b(c, soVar);
                c.writeStrongBinder(null);
                nfdVar.d(c, 2);
                return;
            default:
                sd4 sd4Var = (sd4) this.b;
                zzd zzdVar = (zzd) obj;
                tbe tbeVar = new tbe(sd4Var, (TaskCompletionSource) obj2);
                Context context = sd4Var.a;
                try {
                    i = obd.a(context).c(0, context.getPackageName()).versionCode;
                } catch (PackageManager.NameNotFoundException unused) {
                    i = 0;
                }
                mf9 mf9Var = (mf9) this.c;
                mf9Var.f = i;
                a6e a6eVar = (a6e) zzdVar.k();
                vo voVar = new vo(new tr2(-1, -1, 0, true), true);
                voVar.c = false;
                Parcel obtain = Parcel.obtain();
                obtain.writeInterfaceToken("com.google.android.gms.cloudmessaging.internal.ICloudMessagingService");
                int i2 = ktd.a;
                obtain.writeStrongBinder(tbeVar);
                obtain.writeInt(1);
                mf9Var.writeToParcel(obtain, 0);
                obtain.writeInt(1);
                voVar.writeToParcel(obtain, 0);
                Parcel obtain2 = Parcel.obtain();
                try {
                    a6eVar.a.transact(1, obtain, obtain2, 0);
                    obtain2.readException();
                    return;
                } finally {
                    obtain.recycle();
                    obtain2.recycle();
                }
        }
    }

    @Override // fd2
    public final boolean b() {
        return false;
    }

    public final boolean c(View view) {
        s22 s22Var = (s22) this.c;
        loc locVar = (loc) this.b;
        int A = locVar.A();
        int I = locVar.I();
        int r = locVar.r(view);
        int T = locVar.T(view);
        s22Var.b = A;
        s22Var.c = I;
        s22Var.d = r;
        s22Var.e = T;
        s22Var.a = 24579;
        return s22Var.a();
    }

    @Override // fd2
    public final boolean c0() {
        return false;
    }

    public final synchronized void e(boolean z, boolean z2) {
        boolean z3 = false;
        if (z) {
            if (((PowerManager.WakeLock) this.c) == null) {
                if (((Context) this.b).checkSelfPermission("android.permission.WAKE_LOCK") != 0) {
                    qnd.f("WakeLockManager", "WAKE_LOCK permission not granted, can't acquire wake lock for playback");
                    return;
                }
                PowerManager powerManager = (PowerManager) ((Context) this.b).getSystemService("power");
                if (powerManager == null) {
                    qnd.f("WakeLockManager", "PowerManager is null, therefore not creating the WakeLock.");
                    return;
                } else {
                    PowerManager.WakeLock newWakeLock = powerManager.newWakeLock(1, "ExoPlayer:WakeLockManager");
                    this.c = newWakeLock;
                    newWakeLock.setReferenceCounted(false);
                }
            }
        }
        PowerManager.WakeLock wakeLock = (PowerManager.WakeLock) this.c;
        if (wakeLock == null) {
            return;
        }
        if (z && z2) {
            z3 = true;
        }
        if (z3) {
            wakeLock.acquire();
        } else {
            wakeLock.release();
        }
    }

    @Override // gmd
    public final void f(String str, long j, int i, rld rldVar, long j2, long j3) {
        int i2;
        zld zldVar = (zld) this.c;
        if (((gmd) this.b) != null) {
            if (i == 2001) {
                Object[] objArr = {Integer.valueOf(zldVar.i)};
                ui6 ui6Var = zldVar.a;
                Log.w(ui6Var.a, ui6Var.d("Possibility of local queue out of sync with receiver queue. Refetching sequence number. Current Local Sequence Number = %d", objArr));
                Iterator it = ((kg9) zldVar.h.b).i.iterator();
                while (it.hasNext()) {
                    ((jg9) it.next()).o();
                }
                i2 = 2001;
            } else {
                i2 = i;
            }
            ((gmd) this.b).f(str, j, i2, rldVar, j2, j3);
        }
    }

    @Override // fd2
    public final boolean g() {
        return true;
    }

    @Override // gmd
    public final void i(String str, long j, long j2, long j3) {
        gmd gmdVar = (gmd) this.b;
        if (gmdVar != null) {
            gmdVar.i(str, j, j2, j3);
        }
    }

    @Override // fd2
    public final boolean j1() {
        return false;
    }

    @Override // fd2
    public final boolean k0(ld2 ld2Var, boolean z) {
        return false;
    }

    @Override // fd2
    public final /* synthetic */ boolean k1(e97 e97Var) {
        return cq1.a(e97Var);
    }

    @Override // fd2
    public final boolean k2(int i) {
        return false;
    }

    @Override // fd2
    public final boolean l1(ld2 ld2Var, int i) {
        return false;
    }

    @Override // fd2
    public final boolean l2(ld2 ld2Var, e97 e97Var) {
        return false;
    }

    @Override // fd2
    public final ntb n2() {
        return null;
    }

    @Override // fd2
    public final boolean o0(ld2 ld2Var, TLRPC.Chat chat) {
        return false;
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public final void onComplete(Task task) {
        switch (this.a) {
            case 6:
                ecd ecdVar = (ecd) this.b;
                TaskCompletionSource taskCompletionSource = (TaskCompletionSource) this.c;
                synchronized (ecdVar.f) {
                    ecdVar.e.remove(taskCompletionSource);
                }
                return;
            default:
                ((Map) ((dkb) this.c).c).remove((TaskCompletionSource) this.b);
                return;
        }
    }

    @Override // fd2
    public final boolean s0(ld2 ld2Var, TLRPC.PollAnswer pollAnswer) {
        return false;
    }

    @Override // fd2
    public final String t(long j) {
        String trim = ((EditTextBoldCursor) this.b).getText().toString().trim();
        if (trim.length() > 16) {
            trim = trim.substring(0, 16);
        }
        if (((crb) this.c).s || !TextUtils.isEmpty(trim)) {
            return trim;
        }
        return null;
    }

    public final String toString() {
        switch (this.a) {
            case 5:
                return "Bounds{lower=" + ((nu5) this.b) + " upper=" + ((nu5) this.c) + "}";
            default:
                return super.toString();
        }
    }

    @Override // fd2
    public final boolean v0(ld2 ld2Var) {
        return false;
    }

    @Override // fd2
    public final void v1(ld2 ld2Var, TLRPC.WebPage webPage, String str, boolean z) {
        l11.u(ld2Var.getContext(), str);
    }

    @Override // fd2
    public final boolean x1() {
        return false;
    }

    @Override // fd2
    public final boolean y0(long j) {
        return ((crb) this.c).w;
    }

    @Override // gld
    public final Object zzp() {
        fjd fjdVar = (fjd) this.b;
        oid oidVar = (oid) this.c;
        oidVar.getClass();
        Map a = fjd.e() ? ((Boolean) fjd.c(new qu5("gms:phenotype:phenotype_flag:debug_disable_caching"))).booleanValue() : false ? oidVar.a() : oidVar.e;
        if (a == null) {
            synchronized (oidVar.d) {
                HashMap hashMap = oidVar.e;
                a = hashMap;
                if (hashMap == null) {
                    HashMap a2 = oidVar.a();
                    oidVar.e = a2;
                    a = a2;
                }
            }
        }
        if (a == null) {
            a = Collections.EMPTY_MAP;
        }
        return (String) a.get(fjdVar.b);
    }

    @Override // fd2
    public final void A1() {
    }

    @Override // fd2
    public final void R0() {
    }

    @Override // fd2
    public final void d() {
    }

    @Override // fd2
    public final void e2() {
    }

    @Override // fd2
    public final void h() {
    }

    @Override // fd2
    public final void m2() {
    }

    @Override // fd2
    public final void r() {
    }

    @Override // fd2
    public final void r0() {
    }

    @Override // fd2
    public final void A(ld2 ld2Var) {
    }

    @Override // fd2
    public final void D0(ld2 ld2Var) {
    }

    @Override // fd2
    public final void G(ld2 ld2Var) {
    }

    @Override // fd2
    public final void H1(ld2 ld2Var) {
    }

    @Override // fd2
    public final void J1(ld2 ld2Var) {
    }

    @Override // fd2
    public final void K0(ld2 ld2Var) {
    }

    @Override // fd2
    public final void O0(ld2 ld2Var) {
    }

    @Override // fd2
    public final void O1(ld2 ld2Var) {
    }

    @Override // fd2
    public final void P(ld2 ld2Var) {
    }

    @Override // fd2
    public final void R(ld2 ld2Var) {
    }

    @Override // fd2
    public final void T(e97 e97Var) {
    }

    @Override // fd2
    public final void T0(ld2 ld2Var) {
    }

    @Override // fd2
    public final void X0(ld2 ld2Var) {
    }

    @Override // fd2
    public final void Y(int i) {
    }

    @Override // fd2
    public final void Z0(ld2 ld2Var) {
    }

    @Override // fd2
    public final void d0(e97 e97Var) {
    }

    @Override // fd2
    public final void g0(String str) {
    }

    @Override // fd2
    public final void g2(ld2 ld2Var) {
    }

    @Override // fd2
    public final void i1(ld2 ld2Var) {
    }

    @Override // fd2
    public final void j0(ld2 ld2Var) {
    }

    @Override // fd2
    public final void l(ld2 ld2Var) {
    }

    @Override // fd2
    public final void o1(b97 b97Var) {
    }

    @Override // fd2
    public final void o2(ld2 ld2Var) {
    }

    @Override // fd2
    public final void w1(ld2 ld2Var) {
    }

    @Override // fd2
    public final void B0(ld2 ld2Var, boolean z) {
    }

    @Override // fd2
    public final void J0(ld2 ld2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override // fd2
    public final void L1(String str, String str2) {
    }

    @Override // fd2
    public final void N1(ld2 ld2Var, z98 z98Var) {
    }

    @Override // fd2
    public final void U(ld2 ld2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
    }

    @Override // fd2
    public final void V1(ld2 ld2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    @Override // fd2
    public final void h0(ld2 ld2Var, int i) {
    }

    @Override // fd2
    public final void l0(ld2 ld2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override // fd2
    public final void m1(ld2 ld2Var, boolean z) {
    }

    @Override // fd2
    public final void r1(ld2 ld2Var, int i) {
    }

    @Override // fd2
    public final void t0(ld2 ld2Var, long j) {
    }

    @Override // fd2
    public final void z1(ld2 ld2Var, gr0 gr0Var) {
    }

    public /* synthetic */ wqb(Context context, byte b) {
        this.a = b;
        this.b = context;
    }

    public /* synthetic */ wqb(Object obj, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    public /* synthetic */ wqb(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    public /* synthetic */ wqb(String str, List list) {
        this.a = (byte) 19;
        this.b = str;
        this.c = list;
    }

    public wqb(dkb dkbVar, TaskCompletionSource taskCompletionSource) {
        this.a = (byte) 9;
        this.b = taskCompletionSource;
        Objects.requireNonNull(dkbVar);
        this.c = dkbVar;
    }

    public wqb(r5d r5dVar) {
        this.a = (byte) 17;
        this.b = r5dVar == null ? null : r5dVar.b;
    }

    public wqb(loc locVar) {
        this.a = (byte) 1;
        this.b = locVar;
        s22 s22Var = new s22();
        s22Var.a = 0;
        this.c = s22Var;
    }

    public /* synthetic */ wqb(byte b, boolean z) {
        this.a = b;
    }

    public wqb(WindowInsetsAnimation.Bounds bounds) {
        this.a = (byte) 5;
        this.b = cad.f(bounds);
        this.c = cad.e(bounds);
    }

    public wqb(vpc vpcVar) {
        this.a = (byte) 2;
        this.c = vpcVar;
        this.b = new Rect();
    }

    @Override // fd2
    public final void F(ld2 ld2Var, TLRPC.Document document, RectF rectF) {
    }

    @Override // fd2
    public final void G1(ld2 ld2Var, TLObject tLObject, boolean z) {
    }

    @Override // fd2
    public final void L0(ld2 ld2Var, float f, float f2) {
    }

    @Override // fd2
    public final void M(ld2 ld2Var, CharacterStyle characterStyle, boolean z) {
    }

    @Override // fd2
    public final void b2(ld2 ld2Var, float f, float f2) {
    }

    @Override // fd2
    public final void g1(ld2 ld2Var, float f, float f2) {
    }

    @Override // fd2
    public final void j2(ld2 ld2Var, boolean z, boolean z2) {
    }

    @Override // fd2
    public final void n0(ld2 ld2Var, int i, int i2) {
    }

    @Override // fd2
    public final void s1(ld2 ld2Var, boolean z, boolean z2) {
    }

    @Override // fd2
    public final void u(ld2 ld2Var, float f, float f2) {
    }

    @Override // fd2
    public final void W(ld2 ld2Var, TLRPC.User user, float f, float f2) {
    }

    @Override // fd2
    public final void p(ld2 ld2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
    }

    @Override // fd2
    public final void q0(ld2 ld2Var, float f, float f2, boolean z) {
    }

    @Override // fd2
    public final void z(ld2 ld2Var, TLRPC.User user, TLRPC.Document document, String str) {
    }

    @Override // fd2
    public final void H(ld2 ld2Var, int i, float f, float f2, boolean z) {
    }

    @Override // fd2
    public final void U0(ld2 ld2Var, TLRPC.ReactionCount reactionCount, boolean z, float f, float f2) {
    }

    @Override // fd2
    public final void b1(ld2 ld2Var, ArrayList arrayList, int i, int i2, int i3) {
    }

    @Override // fd2
    public final void U1(ld2 ld2Var, TLRPC.Chat chat, int i, float f, float f2, boolean z) {
    }

    @Override // fd2
    public final void u1(e97 e97Var, String str, String str2, String str3, String str4, int i, int i2) {
    }
}
