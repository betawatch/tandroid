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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class y4b implements qm0, iqb, of2, v68, OnCompleteListener, dq9, tif, rjf {
    public final /* synthetic */ byte a;
    public Object b;
    public Object c;

    public y4b(byte b) {
        this.a = b;
        switch (b) {
            case 18:
                this.b = new ConcurrentHashMap(16, 0.75f, 10);
                this.c = new ReferenceQueue();
                break;
            default:
                this.b = new rge();
                break;
        }
    }

    public static String g(y4b y4bVar) {
        List<String> list = (List) y4bVar.c;
        StringBuilder sb = new StringBuilder("com.google.android.gms.cast.CATEGORY_CAST");
        String str = (String) y4bVar.b;
        if (str != null) {
            String upperCase = str.toUpperCase(Locale.ROOT);
            if (!upperCase.matches("[A-F0-9]+")) {
                no6.j("Invalid application ID: ".concat(str));
                return null;
            }
            sb.append("/");
            sb.append(upperCase);
        }
        if (list != null) {
            if (list.isEmpty()) {
                no6.j("Must specify at least one namespace");
                return null;
            }
            if (str == null) {
                sb.append("/");
            }
            sb.append("/");
            boolean z = true;
            for (String str2 : list) {
                og1.b(str2);
                if (!z) {
                    sb.append(",");
                }
                if (!og1.a.matcher(str2).matches()) {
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

    @Override // of2
    public final boolean A1(ao aoVar) {
        return false;
    }

    @Override // v68
    public final h8f C1(View view, h8f h8fVar) {
        ane aneVar = (ane) this.c;
        h8f i = dme.i(view, h8fVar);
        if (i.a.n()) {
            return i;
        }
        Rect rect = (Rect) this.b;
        rect.left = i.b();
        rect.top = i.d();
        rect.right = i.c();
        rect.bottom = i.a();
        int childCount = aneVar.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            h8f b = dme.b(aneVar.getChildAt(i2), i);
            rect.left = Math.min(b.b(), rect.left);
            rect.top = Math.min(b.d(), rect.top);
            rect.right = Math.min(b.c(), rect.right);
            rect.bottom = Math.min(b.a(), rect.bottom);
        }
        return i.f(rect.left, rect.top, rect.right, rect.bottom);
    }

    @Override // of2
    public final boolean J() {
        return false;
    }

    @Override // of2
    public final yt8 J1() {
        return null;
    }

    @Override // of2
    public final boolean L() {
        return false;
    }

    @Override // of2
    public final boolean L1(long j) {
        return ((xld) this.c).r;
    }

    @Override // qm0
    public final vk6 M(f67 f67Var) {
        vk6 M = ((re) this.b).M(f67Var);
        if (M == null) {
            return null;
        }
        return e4.o(M, new c05(this, (byte) 2));
    }

    @Override // of2
    public final boolean N0(vf2 vf2Var, i8c i8cVar) {
        return false;
    }

    @Override // of2
    public final int O() {
        return 0;
    }

    @Override // of2
    public final String O0(vf2 vf2Var) {
        return null;
    }

    @Override // of2
    public final int Q(vf2 vf2Var) {
        return 0;
    }

    @Override // of2
    public final boolean Q0(vf2 vf2Var, TL_iv.PageBlock pageBlock) {
        return false;
    }

    @Override // qm0
    public final vk6 S(byte[] bArr) {
        return e4.o(((re) this.b).S(bArr), new c05(this, (byte) 2));
    }

    @Override // of2
    public final boolean S1(hh7 hh7Var) {
        return true;
    }

    @Override // of2
    public final ay1 T() {
        return null;
    }

    @Override // of2
    public final boolean W1(vf2 vf2Var, TLRPC.User user) {
        return false;
    }

    @Override // of2
    public final boolean Y1(vf2 vf2Var) {
        return false;
    }

    @Override // of2
    public final boolean Z() {
        return false;
    }

    public final View a(int i, int i2, int i3, int i4) {
        o42 o42Var = (o42) this.c;
        ple pleVar = (ple) this.b;
        int i0 = pleVar.i0();
        int U0 = pleVar.U0();
        int i5 = i2 > i ? 1 : -1;
        View view = null;
        while (i != i2) {
            View O1 = pleVar.O1(i);
            int I = pleVar.I(O1);
            int X1 = pleVar.X1(O1);
            o42Var.b = i0;
            o42Var.c = U0;
            o42Var.d = I;
            o42Var.e = X1;
            if (i3 != 0) {
                o42Var.a = i3;
                if (o42Var.a()) {
                    return O1;
                }
            }
            if (i4 != 0) {
                o42Var.a = i4;
                if (o42Var.a()) {
                    view = O1;
                }
            }
            i += i5;
        }
        return view;
    }

    @Override // of2
    public final CharacterStyle a0(vf2 vf2Var) {
        return null;
    }

    @Override // dq9
    public final void accept(Object obj, Object obj2) {
        int i;
        byte b = 1;
        switch (this.a) {
            case 12:
                kdf kdfVar = new kdf((zi4) this.b, (TaskCompletionSource) obj2, b);
                bdf bdfVar = (bdf) ((aef) obj).k();
                eq eqVar = (eq) this.c;
                Parcel c = bdfVar.c();
                pcf.c(c, kdfVar);
                pcf.b(c, eqVar);
                c.writeStrongBinder(null);
                bdfVar.d(c, 2);
                return;
            default:
                zi4 zi4Var = (zi4) this.b;
                jxf jxfVar = (jxf) obj;
                d9g d9gVar = new d9g(zi4Var, (TaskCompletionSource) obj2);
                Context context = zi4Var.a;
                try {
                    i = b9f.a(context).b(0, context.getPackageName()).versionCode;
                } catch (PackageManager.NameNotFoundException unused) {
                    i = 0;
                }
                ip9 ip9Var = (ip9) this.c;
                ip9Var.f = i;
                k3g k3gVar = (k3g) jxfVar.k();
                hq hqVar = new hq(new mu2(-1, -1, 0, true), true);
                hqVar.c = false;
                Parcel obtain = Parcel.obtain();
                obtain.writeInterfaceToken("com.google.android.gms.cloudmessaging.internal.ICloudMessagingService");
                int i2 = uqf.a;
                obtain.writeStrongBinder(d9gVar);
                obtain.writeInt(1);
                ip9Var.writeToParcel(obtain, 0);
                obtain.writeInt(1);
                hqVar.writeToParcel(obtain, 0);
                Parcel obtain2 = Parcel.obtain();
                try {
                    k3gVar.a.transact(1, obtain, obtain2, 0);
                    obtain2.readException();
                    return;
                } finally {
                    obtain.recycle();
                    obtain2.recycle();
                }
        }
    }

    @Override // of2
    public final boolean b() {
        return false;
    }

    public final String c(String str) {
        String str2 = (String) this.c;
        Resources resources = (Resources) this.b;
        int identifier = resources.getIdentifier(str, "string", str2);
        if (identifier == 0) {
            return null;
        }
        return resources.getString(identifier);
    }

    @Override // of2
    public final boolean c0() {
        return false;
    }

    @Override // iqb
    public final boolean d() {
        return true;
    }

    public final boolean e(View view) {
        o42 o42Var = (o42) this.c;
        ple pleVar = (ple) this.b;
        int i0 = pleVar.i0();
        int U0 = pleVar.U0();
        int I = pleVar.I(view);
        int X1 = pleVar.X1(view);
        o42Var.b = i0;
        o42Var.c = U0;
        o42Var.d = I;
        o42Var.e = X1;
        o42Var.a = 24579;
        return o42Var.a();
    }

    public final synchronized void f(boolean z, boolean z2) {
        boolean z3 = false;
        if (z) {
            if (((PowerManager.WakeLock) this.c) == null) {
                if (((Context) this.b).checkSelfPermission("android.permission.WAKE_LOCK") != 0) {
                    flf.g("WakeLockManager", "WAKE_LOCK permission not granted, can't acquire wake lock for playback");
                    return;
                }
                PowerManager powerManager = (PowerManager) ((Context) this.b).getSystemService("power");
                if (powerManager == null) {
                    flf.g("WakeLockManager", "PowerManager is null, therefore not creating the WakeLock.");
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

    @Override // of2
    public final boolean g1(vf2 vf2Var, i8c i8cVar, boolean z) {
        return false;
    }

    @Override // of2
    public final boolean h1() {
        return false;
    }

    @Override // of2
    public final boolean i() {
        return true;
    }

    @Override // of2
    public final /* synthetic */ boolean i1(hh7 hh7Var) {
        return wr1.a(hh7Var);
    }

    @Override // of2
    public final boolean i2(int i) {
        return false;
    }

    @Override // of2
    public final boolean j0(vf2 vf2Var, boolean z) {
        return false;
    }

    @Override // of2
    public final boolean j1(vf2 vf2Var, int i) {
        return false;
    }

    @Override // of2
    public final boolean j2(vf2 vf2Var, hh7 hh7Var) {
        return false;
    }

    @Override // iqb
    public final String k() {
        return "tg|" + ((Uri) this.b).getQueryParameter("id") + "|" + ((Long) this.c);
    }

    @Override // rjf
    public final void l(String str, long j, long j2, long j3) {
        rjf rjfVar = (rjf) this.b;
        if (rjfVar != null) {
            rjfVar.l(str, j, j2, j3);
        }
    }

    @Override // of2
    public final iod l2() {
        return null;
    }

    @Override // of2
    public final boolean n0(vf2 vf2Var, TLRPC.Chat chat) {
        return false;
    }

    @Override // iqb
    public final Closeable o(MediaExtractor mediaExtractor) {
        jqb jqbVar = new jqb(((Long) this.c).longValue(), (Uri) this.b);
        mediaExtractor.setDataSource(jqbVar);
        return jqbVar;
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public final void onComplete(Task task) {
        switch (this.a) {
            case 10:
                s9f s9fVar = (s9f) this.b;
                TaskCompletionSource taskCompletionSource = (TaskCompletionSource) this.c;
                synchronized (s9fVar.f) {
                    s9fVar.e.remove(taskCompletionSource);
                }
                return;
            default:
                ((Map) ((m7b) this.c).c).remove((TaskCompletionSource) this.b);
                return;
        }
    }

    @Override // of2
    public final boolean q0(vf2 vf2Var, TLRPC.PollAnswer pollAnswer) {
        return false;
    }

    @Override // of2
    public final boolean t0(vf2 vf2Var) {
        return false;
    }

    public final String toString() {
        switch (this.a) {
            case 9:
                return "Bounds{lower=" + ((r26) this.b) + " upper=" + ((r26) this.c) + "}";
            default:
                return super.toString();
        }
    }

    @Override // of2
    public final String u(long j) {
        String trim = ((EditTextBoldCursor) this.b).getText().toString().trim();
        if (trim.length() > 16) {
            trim = trim.substring(0, 16);
        }
        if (((xld) this.c).r || !TextUtils.isEmpty(trim)) {
            return trim;
        }
        return null;
    }

    @Override // of2
    public final int u0() {
        return 0;
    }

    @Override // of2
    public final void u1(vf2 vf2Var, TLRPC.WebPage webPage, String str, boolean z) {
        f31.u(vf2Var.getContext(), str);
    }

    @Override // of2
    public final boolean w1() {
        return false;
    }

    @Override // rjf
    public final void x(String str, long j, int i, d7f d7fVar, long j2, long j3) {
        int i2;
        kjf kjfVar = (kjf) this.c;
        if (((rjf) this.b) != null) {
            if (i == 2001) {
                Object[] objArr = {Integer.valueOf(kjfVar.i)};
                jr6 jr6Var = kjfVar.a;
                Log.w(jr6Var.a, jr6Var.d("Possibility of local queue out of sync with receiver queue. Refetching sequence number. Current Local Sequence Number = %d", objArr));
                Iterator it = ((gq9) kjfVar.h.b).i.iterator();
                while (it.hasNext()) {
                    ((fq9) it.next()).o();
                }
                i2 = 2001;
            } else {
                i2 = i;
            }
            ((rjf) this.b).x(str, j, i2, d7fVar, j2, j3);
        }
    }

    @Override // of2
    public final boolean x0(long j) {
        return ((xld) this.c).s;
    }

    @Override // tif
    public final Object zzp() {
        tgf tgfVar = (tgf) this.b;
        fgf fgfVar = (fgf) this.c;
        fgfVar.getClass();
        Map a = tgf.e() ? ((Boolean) tgf.c(new ei3("gms:phenotype:phenotype_flag:debug_disable_caching", (byte) 2))).booleanValue() : false ? fgfVar.a() : fgfVar.e;
        if (a == null) {
            synchronized (fgfVar.d) {
                HashMap hashMap = fgfVar.e;
                a = hashMap;
                if (hashMap == null) {
                    HashMap a2 = fgfVar.a();
                    fgfVar.e = a2;
                    a = a2;
                }
            }
        }
        if (a == null) {
            a = Collections.EMPTY_MAP;
        }
        return (String) a.get(tgfVar.b);
    }

    @Override // of2
    public final void R0() {
    }

    @Override // of2
    public final void d2() {
    }

    @Override // of2
    public final void j() {
    }

    @Override // of2
    public final void k2() {
    }

    @Override // of2
    public final void p0() {
    }

    @Override // of2
    public final void r() {
    }

    @Override // of2
    public final void z1() {
    }

    @Override // of2
    public final void B(vf2 vf2Var) {
    }

    @Override // of2
    public final void C0(vf2 vf2Var) {
    }

    @Override // of2
    public final void F(vf2 vf2Var) {
    }

    @Override // of2
    public final void G1(vf2 vf2Var) {
    }

    @Override // of2
    public final void I1(vf2 vf2Var) {
    }

    @Override // of2
    public final void K0(vf2 vf2Var) {
    }

    @Override // of2
    public final void P(vf2 vf2Var) {
    }

    @Override // of2
    public final void P0(vf2 vf2Var) {
    }

    @Override // of2
    public final void P1(vf2 vf2Var) {
    }

    @Override // of2
    public final void R(vf2 vf2Var) {
    }

    @Override // of2
    public final void S0(vf2 vf2Var) {
    }

    @Override // of2
    public final void U(hh7 hh7Var) {
    }

    @Override // of2
    public final void V0(vf2 vf2Var) {
    }

    @Override // of2
    public final void Y(int i) {
    }

    @Override // of2
    public final void Y0(vf2 vf2Var) {
    }

    @Override // of2
    public final void d0(hh7 hh7Var) {
    }

    @Override // of2
    public final void e0(String str) {
    }

    @Override // of2
    public final void e2(vf2 vf2Var) {
    }

    @Override // of2
    public final void f1(vf2 vf2Var) {
    }

    @Override // of2
    public final void h0(vf2 vf2Var) {
    }

    @Override // of2
    public final void l1(eh7 eh7Var) {
    }

    @Override // of2
    public final void m2(vf2 vf2Var) {
    }

    @Override // of2
    public final void n(vf2 vf2Var) {
    }

    @Override // of2
    public final void v1(vf2 vf2Var) {
    }

    @Override // of2
    public final void A0(vf2 vf2Var, boolean z) {
    }

    @Override // of2
    public final void H0(vf2 vf2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override // of2
    public final void K1(String str, String str2) {
    }

    @Override // of2
    public final void N1(vf2 vf2Var, hj8 hj8Var) {
    }

    @Override // of2
    public final void V(vf2 vf2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
    }

    @Override // of2
    public final void V1(vf2 vf2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    @Override // of2
    public final void f0(vf2 vf2Var, int i) {
    }

    @Override // of2
    public final void k0(vf2 vf2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override // of2
    public final void k1(vf2 vf2Var, boolean z) {
    }

    @Override // of2
    public final void q1(vf2 vf2Var, int i) {
    }

    @Override // of2
    public final void s0(vf2 vf2Var, long j) {
    }

    @Override // of2
    public final void x1(vf2 vf2Var, ct0 ct0Var) {
    }

    public /* synthetic */ y4b(Context context, byte b) {
        this.a = b;
        this.b = context;
    }

    public /* synthetic */ y4b(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    public /* synthetic */ y4b(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    public /* synthetic */ y4b(String str, List list) {
        this.a = (byte) 23;
        this.b = str;
        this.c = list;
    }

    public y4b(m7b m7bVar, TaskCompletionSource taskCompletionSource) {
        this.a = (byte) 13;
        this.b = taskCompletionSource;
        Objects.requireNonNull(m7bVar);
        this.c = m7bVar;
    }

    public y4b(c3f c3fVar) {
        this.a = (byte) 21;
        this.b = c3fVar == null ? null : c3fVar.b;
    }

    public y4b(Context context) {
        this.a = (byte) 3;
        t2h.h(context);
        Resources resources = context.getResources();
        this.b = resources;
        this.c = resources.getResourcePackageName(R.string.common_google_play_services_unknown_issue);
    }

    public y4b(int i) {
        this.a = (byte) 1;
        Bitmap createBitmap = Bitmap.createBitmap(i, i, Bitmap.Config.ALPHA_8);
        this.b = createBitmap;
        Shader.TileMode tileMode = Shader.TileMode.REPEAT;
        this.c = new BitmapShader(createBitmap, tileMode, tileMode);
    }

    public y4b(ple pleVar) {
        this.a = (byte) 5;
        this.b = pleVar;
        o42 o42Var = new o42();
        o42Var.a = 0;
        this.c = o42Var;
    }

    public /* synthetic */ y4b(byte b, boolean z) {
        this.a = b;
    }

    public y4b(WindowInsetsAnimation.Bounds bounds) {
        this.a = (byte) 9;
        this.b = q7f.f(bounds);
        this.c = q7f.e(bounds);
    }

    public y4b(ane aneVar) {
        this.a = (byte) 6;
        this.c = aneVar;
        this.b = new Rect();
    }

    @Override // of2
    public final void E(vf2 vf2Var, TLRPC.Document document, RectF rectF) {
    }

    @Override // of2
    public final void E1(vf2 vf2Var, TLObject tLObject, boolean z) {
    }

    @Override // of2
    public final void K(vf2 vf2Var, CharacterStyle characterStyle, boolean z) {
    }

    @Override // of2
    public final void L0(vf2 vf2Var, float f, float f2) {
    }

    @Override // of2
    public final void c2(vf2 vf2Var, float f, float f2) {
    }

    @Override // of2
    public final void e1(vf2 vf2Var, float f, float f2) {
    }

    @Override // of2
    public final void h2(vf2 vf2Var, boolean z, boolean z2) {
    }

    @Override // of2
    public final void m0(vf2 vf2Var, int i, int i2) {
    }

    @Override // of2
    public final void r1(vf2 vf2Var, boolean z, boolean z2) {
    }

    @Override // of2
    public final void w(vf2 vf2Var, float f, float f2) {
    }

    @Override // of2
    public final void A(vf2 vf2Var, TLRPC.User user, TLRPC.Document document, String str) {
    }

    @Override // of2
    public final void W(vf2 vf2Var, TLRPC.User user, float f, float f2) {
    }

    @Override // of2
    public final void o0(vf2 vf2Var, float f, float f2, boolean z) {
    }

    @Override // of2
    public final void q(vf2 vf2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
    }

    @Override // of2
    public final void H(vf2 vf2Var, int i, float f, float f2, boolean z) {
    }

    @Override // of2
    public final void T0(vf2 vf2Var, TLRPC.ReactionCount reactionCount, boolean z, float f, float f2) {
    }

    @Override // of2
    public final void a1(vf2 vf2Var, ArrayList arrayList, int i, int i2, int i3) {
    }

    @Override // of2
    public final void U1(vf2 vf2Var, TLRPC.Chat chat, int i, float f, float f2, boolean z) {
    }

    @Override // of2
    public final void t1(hh7 hh7Var, String str, String str2, String str3, String str4, int i, int i2) {
    }
}
