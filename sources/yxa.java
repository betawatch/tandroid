// default package

import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.media.MediaExtractor;
import android.net.Uri;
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
import java.io.Closeable;
import java.lang.ref.ReferenceQueue;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class yxa implements cgb, pd2, gz7, OnCompleteListener, vh9, emd, end {
    public final /* synthetic */ byte a;
    public Object b;
    public Object c;

    public yxa(byte b) {
        this.a = b;
        switch (b) {
            case 17:
                this.b = new ConcurrentHashMap(16, 0.75f, 10);
                this.c = new ReferenceQueue();
                break;
            default:
                this.c = new tlc();
                break;
        }
    }

    public static String j(yxa yxaVar) {
        List<String> list = (List) yxaVar.c;
        StringBuilder sb = new StringBuilder("com.google.android.gms.cast.CATEGORY_CAST");
        String str = (String) yxaVar.b;
        if (str != null) {
            String upperCase = str.toUpperCase(Locale.ROOT);
            if (!upperCase.matches("[A-F0-9]+")) {
                jh6.j("Invalid application ID: ".concat(str));
                return null;
            }
            sb.append("/");
            sb.append(upperCase);
        }
        if (list != null) {
            if (list.isEmpty()) {
                jh6.j("Must specify at least one namespace");
                return null;
            }
            if (str == null) {
                sb.append("/");
            }
            sb.append("/");
            boolean z = true;
            for (String str2 : list) {
                bf1.b(str2);
                if (!z) {
                    sb.append(",");
                }
                if (!bf1.a.matcher(str2).matches()) {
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

    @Override // pd2
    public final boolean C1(bn bnVar) {
        return false;
    }

    @Override // pd2
    public final boolean D(vd2 vd2Var, TLRPC.TodoItem todoItem) {
        return false;
    }

    @Override // pd2
    public final boolean H0(vd2 vd2Var, TLRPC.TodoItem todoItem, boolean z) {
        return false;
    }

    @Override // pd2
    public final boolean J() {
        return false;
    }

    @Override // pd2
    public final em8 K1() {
        return null;
    }

    @Override // pd2
    public final boolean M() {
        return false;
    }

    @Override // pd2
    public final boolean M1(long j) {
        return ((esb) this.c).r;
    }

    @Override // pd2
    public final int N() {
        return 0;
    }

    @Override // pd2
    public final String N0(vd2 vd2Var) {
        return null;
    }

    @Override // pd2
    public final int P(vd2 vd2Var) {
        return 0;
    }

    @Override // pd2
    public final tw1 R() {
        return null;
    }

    @Override // pd2
    public final boolean R0(vd2 vd2Var, TL_iv.PageBlock pageBlock) {
        return false;
    }

    @Override // pd2
    public final boolean S1(pa7 pa7Var) {
        return true;
    }

    @Override // pd2
    public final boolean W1(vd2 vd2Var, TLRPC.User user) {
        return false;
    }

    @Override // pd2
    public final boolean X1(vd2 vd2Var) {
        return false;
    }

    @Override // pd2
    public final boolean Y() {
        return false;
    }

    @Override // pd2
    public final CharacterStyle Z(vd2 vd2Var) {
        return null;
    }

    public final View a(int i, int i2, int i3, int i4) {
        b32 b32Var = (b32) this.c;
        mpc mpcVar = (mpc) this.b;
        int x = mpcVar.x();
        int B = mpcVar.B();
        int i5 = i2 > i ? 1 : -1;
        View view = null;
        while (i != i2) {
            View I = mpcVar.I(i);
            int f = mpcVar.f(I);
            int M = mpcVar.M(I);
            b32Var.b = x;
            b32Var.c = B;
            b32Var.d = f;
            b32Var.e = M;
            if (i3 != 0) {
                b32Var.a = i3;
                if (b32Var.a()) {
                    return I;
                }
            }
            if (i4 != 0) {
                b32Var.a = i4;
                if (b32Var.a()) {
                    view = I;
                }
            }
            i += i5;
        }
        return view;
    }

    @Override // vh9
    public final void accept(Object obj, Object obj2) {
        int i;
        byte b = 1;
        switch (this.a) {
            case 11:
                vgd vgdVar = new vgd((ae4) this.b, (TaskCompletionSource) obj2, b);
                mgd mgdVar = (mgd) ((khd) obj).k();
                ep epVar = (ep) this.c;
                Parcel c = mgdVar.c();
                agd.c(c, vgdVar);
                agd.b(c, epVar);
                c.writeStrongBinder(null);
                mgdVar.d(c, 2);
                return;
            default:
                ae4 ae4Var = (ae4) this.b;
                w0e w0eVar = (w0e) obj;
                rce rceVar = new rce(ae4Var, (TaskCompletionSource) obj2);
                Context context = ae4Var.a;
                try {
                    i = ncd.a(context).b(0, context.getPackageName()).versionCode;
                } catch (PackageManager.NameNotFoundException unused) {
                    i = 0;
                }
                ah9 ah9Var = (ah9) this.c;
                ah9Var.f = i;
                y6e y6eVar = (y6e) w0eVar.k();
                hp hpVar = new hp(new cs2(-1, -1, 0, true), true);
                hpVar.c = false;
                Parcel obtain = Parcel.obtain();
                obtain.writeInterfaceToken("com.google.android.gms.cloudmessaging.internal.ICloudMessagingService");
                int i2 = hud.a;
                obtain.writeStrongBinder(rceVar);
                obtain.writeInt(1);
                ah9Var.writeToParcel(obtain, 0);
                obtain.writeInt(1);
                hpVar.writeToParcel(obtain, 0);
                Parcel obtain2 = Parcel.obtain();
                try {
                    y6eVar.a.transact(1, obtain, obtain2, 0);
                    obtain2.readException();
                    return;
                } finally {
                    obtain.recycle();
                    obtain2.recycle();
                }
        }
    }

    @Override // pd2
    public final boolean b() {
        return false;
    }

    @Override // end
    public final void b0(String str, long j, int i, pmd pmdVar, long j2, long j3) {
        int i2;
        xmd xmdVar = (xmd) this.c;
        if (((end) this.b) != null) {
            if (i == 2001) {
                Object[] objArr = {Integer.valueOf(xmdVar.i)};
                ek6 ek6Var = xmdVar.a;
                Log.w(ek6Var.a, ek6Var.d("Possibility of local queue out of sync with receiver queue. Refetching sequence number. Current Local Sequence Number = %d", objArr));
                Iterator it = ((yh9) xmdVar.h.b).i.iterator();
                while (it.hasNext()) {
                    ((xh9) it.next()).o();
                }
                i2 = 2001;
            } else {
                i2 = i;
            }
            ((end) this.b).b0(str, j, i2, pmdVar, j2, j3);
        }
    }

    @Override // cgb
    public final String c() {
        return "tg|" + ((Uri) this.b).getQueryParameter("id") + "|" + ((Long) this.c);
    }

    @Override // pd2
    public final boolean c0() {
        return false;
    }

    public final String d(String str) {
        String str2 = (String) this.c;
        Resources resources = (Resources) this.b;
        int identifier = resources.getIdentifier(str, "string", str2);
        if (identifier == 0) {
            return null;
        }
        return resources.getString(identifier);
    }

    @Override // cgb
    public final Closeable e(MediaExtractor mediaExtractor) {
        dgb dgbVar = new dgb(((Long) this.c).longValue(), (Uri) this.b);
        mediaExtractor.setDataSource(dgbVar);
        return dgbVar;
    }

    @Override // pd2
    public final boolean f() {
        return true;
    }

    @Override // gz7
    public final sbd f0(View view, sbd sbdVar) {
        wqc wqcVar = (wqc) this.c;
        sbd i = aqc.i(view, sbdVar);
        if (i.a.n()) {
            return i;
        }
        Rect rect = (Rect) this.b;
        rect.left = i.b();
        rect.top = i.d();
        rect.right = i.c();
        rect.bottom = i.a();
        int childCount = wqcVar.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            sbd b = aqc.b(wqcVar.getChildAt(i2), i);
            rect.left = Math.min(b.b(), rect.left);
            rect.top = Math.min(b.d(), rect.top);
            rect.right = Math.min(b.c(), rect.right);
            rect.bottom = Math.min(b.a(), rect.bottom);
        }
        return i.f(rect.left, rect.top, rect.right, rect.bottom);
    }

    public final boolean h(View view) {
        b32 b32Var = (b32) this.c;
        mpc mpcVar = (mpc) this.b;
        int x = mpcVar.x();
        int B = mpcVar.B();
        int f = mpcVar.f(view);
        int M = mpcVar.M(view);
        b32Var.b = x;
        b32Var.c = B;
        b32Var.d = f;
        b32Var.e = M;
        b32Var.a = 24579;
        return b32Var.a();
    }

    public final synchronized void i(boolean z, boolean z2) {
        boolean z3 = false;
        if (z) {
            if (((PowerManager.WakeLock) this.c) == null) {
                if (((Context) this.b).checkSelfPermission("android.permission.WAKE_LOCK") != 0) {
                    ood.f("WakeLockManager", "WAKE_LOCK permission not granted, can't acquire wake lock for playback");
                    return;
                }
                PowerManager powerManager = (PowerManager) ((Context) this.b).getSystemService("power");
                if (powerManager == null) {
                    ood.f("WakeLockManager", "PowerManager is null, therefore not creating the WakeLock.");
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

    @Override // pd2
    public final boolean j2(int i) {
        return false;
    }

    @Override // pd2
    public final boolean k0(vd2 vd2Var, boolean z) {
        return false;
    }

    @Override // pd2
    public final boolean k2(vd2 vd2Var, pa7 pa7Var) {
        return false;
    }

    @Override // pd2
    public final boolean l1() {
        return false;
    }

    @Override // pd2
    public final /* synthetic */ boolean m1(pa7 pa7Var) {
        return nq1.a(pa7Var);
    }

    @Override // pd2
    public final qub m2() {
        return null;
    }

    @Override // pd2
    public final boolean n1(vd2 vd2Var, int i) {
        return false;
    }

    @Override // pd2
    public final boolean o0(vd2 vd2Var, TLRPC.Chat chat) {
        return false;
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public final void onComplete(Task task) {
        switch (this.a) {
            case 9:
                ddd dddVar = (ddd) this.b;
                TaskCompletionSource taskCompletionSource = (TaskCompletionSource) this.c;
                synchronized (dddVar.f) {
                    dddVar.e.remove(taskCompletionSource);
                }
                return;
            default:
                ((Map) ((vec) this.c).c).remove((TaskCompletionSource) this.b);
                return;
        }
    }

    @Override // pd2
    public final boolean s0(vd2 vd2Var, TLRPC.PollAnswer pollAnswer) {
        return false;
    }

    @Override // pd2
    public final String t(long j) {
        String trim = ((EditTextBoldCursor) this.b).getText().toString().trim();
        if (trim.length() > 16) {
            trim = trim.substring(0, 16);
        }
        if (((esb) this.c).r || !TextUtils.isEmpty(trim)) {
            return trim;
        }
        return null;
    }

    @Override // end
    public final void t0(String str, long j, long j2, long j3) {
        end endVar = (end) this.b;
        if (endVar != null) {
            endVar.t0(str, j, j2, j3);
        }
    }

    public final String toString() {
        switch (this.a) {
            case 8:
                return "Bounds{lower=" + ((yv5) this.b) + " upper=" + ((yv5) this.c) + "}";
            default:
                return super.toString();
        }
    }

    @Override // pd2
    public final boolean w0(vd2 vd2Var) {
        return false;
    }

    @Override // pd2
    public final void w1(vd2 vd2Var, TLRPC.WebPage webPage, String str, boolean z) {
        v11.u(vd2Var.getContext(), str);
    }

    @Override // pd2
    public final boolean y0(long j) {
        return ((esb) this.c).s;
    }

    @Override // pd2
    public final boolean y1() {
        return false;
    }

    @Override // emd
    public final Object zzp() {
        ekd ekdVar = (ekd) this.b;
        njd njdVar = (njd) this.c;
        njdVar.getClass();
        Map a = ekd.e() ? ((Boolean) ekd.c(new cf3("gms:phenotype:phenotype_flag:debug_disable_caching"))).booleanValue() : false ? njdVar.a() : njdVar.e;
        if (a == null) {
            synchronized (njdVar.d) {
                HashMap hashMap = njdVar.e;
                a = hashMap;
                if (hashMap == null) {
                    HashMap a2 = njdVar.a();
                    njdVar.e = a2;
                    a = a2;
                }
            }
        }
        if (a == null) {
            a = Collections.EMPTY_MAP;
        }
        return (String) a.get(ekdVar.b);
    }

    @Override // pd2
    public final void B1() {
    }

    @Override // pd2
    public final void S0() {
    }

    @Override // pd2
    public final void e2() {
    }

    @Override // pd2
    public final void g() {
    }

    @Override // pd2
    public final void l2() {
    }

    @Override // pd2
    public final void q() {
    }

    @Override // pd2
    public final void r0() {
    }

    @Override // pd2
    public final void D0(vd2 vd2Var) {
    }

    @Override // pd2
    public final void F(vd2 vd2Var) {
    }

    @Override // pd2
    public final void H1(vd2 vd2Var) {
    }

    @Override // pd2
    public final void J1(vd2 vd2Var) {
    }

    @Override // pd2
    public final void K0(vd2 vd2Var) {
    }

    @Override // pd2
    public final void O(vd2 vd2Var) {
    }

    @Override // pd2
    public final void O0(vd2 vd2Var) {
    }

    @Override // pd2
    public final void O1(vd2 vd2Var) {
    }

    @Override // pd2
    public final void Q(vd2 vd2Var) {
    }

    @Override // pd2
    public final void S(pa7 pa7Var) {
    }

    @Override // pd2
    public final void W0(vd2 vd2Var) {
    }

    @Override // pd2
    public final void X(int i) {
    }

    @Override // pd2
    public final void a1(vd2 vd2Var) {
    }

    @Override // pd2
    public final void c1(vd2 vd2Var) {
    }

    @Override // pd2
    public final void d0(pa7 pa7Var) {
    }

    @Override // pd2
    public final void f2(vd2 vd2Var) {
    }

    @Override // pd2
    public final void g0(String str) {
    }

    @Override // pd2
    public final void j0(vd2 vd2Var) {
    }

    @Override // pd2
    public final void j1(vd2 vd2Var) {
    }

    @Override // pd2
    public final void k(vd2 vd2Var) {
    }

    @Override // pd2
    public final void n2(vd2 vd2Var) {
    }

    @Override // pd2
    public final void p1(ma7 ma7Var) {
    }

    @Override // pd2
    public final void x1(vd2 vd2Var) {
    }

    @Override // pd2
    public final void z(vd2 vd2Var) {
    }

    @Override // pd2
    public final void A1(vd2 vd2Var, qr0 qr0Var) {
    }

    @Override // pd2
    public final void B0(vd2 vd2Var, boolean z) {
    }

    @Override // pd2
    public final void J0(vd2 vd2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override // pd2
    public final void L1(String str, String str2) {
    }

    @Override // pd2
    public final void N1(vd2 vd2Var, lb8 lb8Var) {
    }

    @Override // pd2
    public final void T(vd2 vd2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
    }

    @Override // pd2
    public final void V1(vd2 vd2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    @Override // pd2
    public final void h0(vd2 vd2Var, int i) {
    }

    @Override // pd2
    public final void l0(vd2 vd2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override // pd2
    public final void o1(vd2 vd2Var, boolean z) {
    }

    @Override // pd2
    public final void t1(vd2 vd2Var, int i) {
    }

    @Override // pd2
    public final void u0(vd2 vd2Var, long j) {
    }

    public /* synthetic */ yxa(Context context, byte b) {
        this.a = b;
        this.b = context;
    }

    public /* synthetic */ yxa(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    public /* synthetic */ yxa(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    public /* synthetic */ yxa(String str, List list) {
        this.a = (byte) 22;
        this.b = str;
        this.c = list;
    }

    public yxa(vec vecVar, TaskCompletionSource taskCompletionSource) {
        this.a = (byte) 12;
        this.b = taskCompletionSource;
        Objects.requireNonNull(vecVar);
        this.c = vecVar;
    }

    public yxa(r6d r6dVar) {
        this.a = (byte) 20;
        this.c = r6dVar == null ? null : r6dVar.b;
    }

    public yxa(Context context) {
        this.a = (byte) 2;
        o5f.h(context);
        Resources resources = context.getResources();
        this.b = resources;
        this.c = resources.getResourcePackageName(R.string.common_google_play_services_unknown_issue);
    }

    public yxa(int i) {
        this.a = (byte) 0;
        Bitmap createBitmap = Bitmap.createBitmap(i, i, Bitmap.Config.ALPHA_8);
        this.b = createBitmap;
        Shader.TileMode tileMode = Shader.TileMode.REPEAT;
        this.c = new BitmapShader(createBitmap, tileMode, tileMode);
    }

    public yxa(mpc mpcVar) {
        this.a = (byte) 4;
        this.b = mpcVar;
        b32 b32Var = new b32();
        b32Var.a = 0;
        this.c = b32Var;
    }

    public /* synthetic */ yxa(byte b, boolean z) {
        this.a = b;
    }

    public yxa(WindowInsetsAnimation.Bounds bounds) {
        this.a = (byte) 8;
        this.b = bbd.f(bounds);
        this.c = bbd.e(bounds);
    }

    public yxa(wqc wqcVar) {
        this.a = (byte) 5;
        this.c = wqcVar;
        this.b = new Rect();
    }

    @Override // pd2
    public final void E(vd2 vd2Var, TLRPC.Document document, RectF rectF) {
    }

    @Override // pd2
    public final void G1(vd2 vd2Var, TLObject tLObject, boolean z) {
    }

    @Override // pd2
    public final void L(vd2 vd2Var, CharacterStyle characterStyle, boolean z) {
    }

    @Override // pd2
    public final void M0(vd2 vd2Var, float f, float f2) {
    }

    @Override // pd2
    public final void b2(vd2 vd2Var, float f, float f2) {
    }

    @Override // pd2
    public final void i1(vd2 vd2Var, float f, float f2) {
    }

    @Override // pd2
    public final void i2(vd2 vd2Var, boolean z, boolean z2) {
    }

    @Override // pd2
    public final void n0(vd2 vd2Var, int i, int i2) {
    }

    @Override // pd2
    public final void u(vd2 vd2Var, float f, float f2) {
    }

    @Override // pd2
    public final void u1(vd2 vd2Var, boolean z, boolean z2) {
    }

    @Override // pd2
    public final void V(vd2 vd2Var, TLRPC.User user, float f, float f2) {
    }

    @Override // pd2
    public final void m(vd2 vd2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
    }

    @Override // pd2
    public final void q0(vd2 vd2Var, float f, float f2, boolean z) {
    }

    @Override // pd2
    public final void y(vd2 vd2Var, TLRPC.User user, TLRPC.Document document, String str) {
    }

    @Override // pd2
    public final void G(vd2 vd2Var, int i, float f, float f2, boolean z) {
    }

    @Override // pd2
    public final void X0(vd2 vd2Var, TLRPC.ReactionCount reactionCount, boolean z, float f, float f2) {
    }

    @Override // pd2
    public final void e1(vd2 vd2Var, ArrayList arrayList, int i, int i2, int i3) {
    }

    @Override // pd2
    public final void U1(vd2 vd2Var, TLRPC.Chat chat, int i, float f, float f2, boolean z) {
    }

    @Override // pd2
    public final void v1(pa7 pa7Var, String str, String str2, String str3, String str4, int i, int i2) {
    }
}
