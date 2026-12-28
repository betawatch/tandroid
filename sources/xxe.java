// default package

import android.R;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.StateSet;
import j$.util.DesugarCollections;
import j$.util.Objects;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.Dictation.DictationLid;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public abstract class xxe {
    public static HashMap Q;
    public static HashMap R;
    public static ArrayList S;
    public static wd1 X;
    private Path D;
    private Path E;
    public int F;
    public int G;
    public float H;
    public float I;
    public Paint J;
    public Paint K;
    public Paint L;
    public float M;
    private Path N;
    public float[] O;
    public int a;
    public int b;
    public int c;
    public int d;
    public float e;
    public Paint f;
    public Paint g;
    private Path h;
    public boolean i;
    public final sn j;
    public boolean k;
    public final sn l;
    public int m;
    public final pa9 n;
    public int o;
    public final pa9 p;
    public wu9 q;
    public final od2 r;
    public final d7a s;
    public final Rect u;
    public final Rect v;
    public final boolean x;
    public boolean y;
    public boolean z;
    public static final int[] P = {R.attr.state_enabled, R.attr.state_pressed};
    public static final Set T = DesugarCollections.synchronizedSet(new HashSet());
    public static final HashMap U = new HashMap();
    public static final HashMap V = new HashMap();
    public static final HashMap W = new HashMap();
    public boolean w = false;
    public boolean A = false;
    public float B = 0.156f;
    public final pc4 C = new pc4((byte) 1);
    public long t = SystemClock.elapsedRealtime();

    public xxe(od2 od2Var, d7a d7aVar) {
        boolean z = false;
        z = false;
        final byte b = 1;
        this.r = od2Var;
        this.s = d7aVar;
        Rect rect = new Rect(0, 0, nm.M(30.0f), nm.M(30.0f));
        this.u = rect;
        Rect rect2 = new Rect(rect);
        this.v = rect2;
        rect2.inset(nm.M(8.0f), nm.M(8.0f));
        pa9 pa9Var = new pa9(org.telegram.messenger.beta.R.raw.transcribe_out, nm.M(26.0f), nm.M(26.0f));
        this.p = pa9Var;
        pa9Var.I(0);
        pa9Var.setCallback(od2Var);
        final byte b2 = z ? (byte) 1 : (byte) 0;
        pa9Var.O(19, new Runnable(this) { // from class: txe
            public final /* synthetic */ xxe b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b3 = b2;
                xxe xxeVar = this.b;
                switch (b3) {
                    case 0:
                        xxeVar.p.stop();
                        pa9 pa9Var2 = xxeVar.n;
                        pa9Var2.stop();
                        xxeVar.z = true;
                        xxeVar.y = true;
                        pa9Var2.I(0);
                        break;
                    default:
                        xxeVar.n.stop();
                        pa9 pa9Var3 = xxeVar.p;
                        pa9Var3.stop();
                        xxeVar.z = false;
                        xxeVar.y = false;
                        pa9Var3.I(0);
                        break;
                }
            }
        });
        pa9Var.F(true);
        pa9 pa9Var2 = new pa9(org.telegram.messenger.beta.R.raw.transcribe_in, nm.M(26.0f), nm.M(26.0f));
        this.n = pa9Var2;
        pa9Var2.I(0);
        pa9Var2.setCallback(od2Var);
        pa9Var2.N(od2Var);
        pa9Var2.O(19, new Runnable(this) { // from class: txe
            public final /* synthetic */ xxe b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b3 = b;
                xxe xxeVar = this.b;
                switch (b3) {
                    case 0:
                        xxeVar.p.stop();
                        pa9 pa9Var22 = xxeVar.n;
                        pa9Var22.stop();
                        xxeVar.z = true;
                        xxeVar.y = true;
                        pa9Var22.I(0);
                        break;
                    default:
                        xxeVar.n.stop();
                        pa9 pa9Var3 = xxeVar.p;
                        pa9Var3.stop();
                        xxeVar.z = false;
                        xxeVar.y = false;
                        pa9Var3.I(0);
                        break;
                }
            }
        });
        pa9Var2.F(true);
        this.y = false;
        this.z = false;
        if (od2Var.getMessageObject() != null && b6f.h(od2Var.getMessageObject().K1).p()) {
            z = true;
        }
        this.x = z;
        h63 h63Var = h63.h;
        this.l = new sn(250L, od2Var, h63Var);
        this.j = new sn(250L, od2Var, h63Var);
    }

    public static boolean A(xa7 xa7Var) {
        if (xa7Var != null) {
            int i = xa7Var.K1;
            if (xa7Var.k == null || l(xa7Var) || F(xa7Var) || !TextUtils.isEmpty(xa7Var.k.voiceTranscription)) {
                return false;
            }
            ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i);
            gj7 w1 = gj7.w1(i);
            if (!b6f.h(i).p() && w1.N3 != 0 && connectionsManager.getCurrentTime() <= w1.N3 && w1.O3 <= 0) {
                return true;
            }
        }
        return false;
    }

    public static void B(xa7 xa7Var) {
        Integer valueOf = Integer.valueOf(v(xa7Var));
        xa7 xa7Var2 = (xa7) U.remove(valueOf);
        Runnable runnable = (Runnable) V.remove(valueOf);
        q(valueOf);
        if (xa7Var2 == null) {
            return;
        }
        if (runnable != null) {
            runnable.run();
        }
        HashMap hashMap = R;
        if (hashMap != null) {
            hashMap.remove(valueOf);
        }
        xa7[] xa7VarArr = {xa7Var2, xa7Var};
        for (int i = 0; i < 2; i++) {
            TLRPC.Message message = xa7VarArr[i].k;
            if (message != null && message.voiceTranscriptionLocal && !message.voiceTranscriptionFinal) {
                message.voiceTranscription = null;
                message.voiceTranscriptionWords = null;
                message.voiceTranscriptionLocal = false;
                message.voiceTranscriptionOpen = false;
            }
        }
        if (y21.a) {
            tg4.b("local transcription of msg_id=" + xa7Var.j1() + " stopped");
        }
        yv7.f(xa7Var2.K1).k(yv7.C1, xa7Var2);
    }

    public static void C(xa7 xa7Var, hd2 hd2Var) {
        int i = xa7Var.K1;
        if (R == null) {
            R = new HashMap();
        }
        Integer valueOf = Integer.valueOf(v(xa7Var));
        R.put(valueOf, xa7Var);
        U.put(valueOf, xa7Var);
        og4.I(i);
        File P2 = og4.P(xa7Var.k, false, true);
        if (P2 != null && P2.exists()) {
            D(xa7Var, P2.getAbsolutePath());
            return;
        }
        String t = og4.t(null, xa7Var.I0());
        yv7 f = yv7.f(i);
        uxe uxeVar = new uxe(t, f, xa7Var, hd2Var);
        f.a(uxeVar, yv7.a2);
        f.a(uxeVar, yv7.b2);
        V.put(valueOf, new joe((Object) f, (Object) uxeVar, (byte) 9));
        og4.I(i).a0(xa7Var.I0(), xa7Var, 3, 0);
    }

    public static void D(xa7 xa7Var, String str) {
        boolean z;
        int i = xa7Var.K1;
        long E0 = xa7.E0(xa7Var.k);
        long elapsedRealtime = SystemClock.elapsedRealtime();
        final bl2 w0 = DictationAsr.w0(sq3.g(E0));
        if (y21.a) {
            tg4.b("local transcription of msg_id=" + xa7Var.j1() + " with " + w0);
        }
        Integer valueOf = Integer.valueOf(v(xa7Var));
        vp3 y = DictationAsr.y(i, E0, xa7Var);
        HashMap hashMap = V;
        vxe vxeVar = new vxe(valueOf, xa7Var, i, E0, elapsedRealtime);
        boolean[] zArr = {false};
        Context context = a.b;
        ExecutorService executorService = DictationLid.a;
        xp3[] k0 = DictationAsr.k0();
        int length = k0.length;
        int i2 = 0;
        while (true) {
            if (i2 >= length) {
                z = false;
                break;
            }
            xp3 xp3Var = k0[i2];
            if (DictationAsr.N(xp3Var) && DictationAsr.V(xp3Var)) {
                z = true;
                break;
            }
            i2++;
        }
        DictationLid.a(context, z, true);
        if (w0 != null && !DictationAsr.S((xp3) w0.b) && DictationAsr.N((xp3) w0.b)) {
            DictationAsr.O0((xp3) w0.b, false, new yp3() { // from class: qp3
                @Override // yp3
                public final void a(boolean z2) {
                    bl2 bl2Var = bl2.this;
                    xp3[] xp3VarArr = DictationAsr.a;
                    if (z2) {
                        new Thread(new mp3(bl2Var, (byte) 0), "DictationAsr").start();
                    }
                }
            });
        }
        new Thread(new sg7((Object) str, (Object) zArr, (Object) vxeVar, (Object) w0, (Object) y, (byte) 28), "DictationAsrFile").start();
        hashMap.put(valueOf, new yn1(zArr, (byte) 2));
    }

    public static void E(final xa7 xa7Var, boolean z, final hd2 hd2Var) {
        String str;
        if (xa7Var == null || xa7Var.k == null || !xa7Var.C4()) {
            return;
        }
        final int i = xa7Var.K1;
        final long elapsedRealtime = SystemClock.elapsedRealtime();
        p5c p1 = gj7.w1(i).p1(xa7Var.k.peer_id);
        final long m = fj3.m(p1);
        TLRPC.Message message = xa7Var.k;
        final int i2 = message.id;
        final byte b = 1;
        if (!z) {
            B(xa7Var);
            HashMap hashMap = R;
            if (hashMap != null) {
                hashMap.remove(Integer.valueOf(v(xa7Var)));
            }
            TLRPC.Message message2 = xa7Var.k;
            message2.voiceTranscriptionOpen = false;
            message2.voiceTranscriptionExpanded = true;
            xl7.b0(i).i2(m, i2, xa7Var.k);
            nm.h3(new Runnable() { // from class: rxe
                @Override // java.lang.Runnable
                public final void run() {
                    byte b2 = b;
                    xa7 xa7Var2 = xa7Var;
                    int i3 = i;
                    switch (b2) {
                        case 0:
                            yv7 f = yv7.f(i3);
                            Boolean bool = Boolean.TRUE;
                            f.k(yv7.C1, xa7Var2, null, null, bool, bool);
                            break;
                        default:
                            yv7.f(i3).k(yv7.C1, xa7Var2, null, null, Boolean.FALSE, null);
                            break;
                    }
                }
            });
            return;
        }
        message.voiceTranscriptionExpanded = true;
        if (message.voiceTranscription != null && message.voiceTranscriptionFinal && (!message.voiceTranscriptionLocal || F(xa7Var))) {
            u(xa7Var);
            xa7Var.k.voiceTranscriptionOpen = true;
            xl7.b0(i).i2(m, i2, xa7Var.k);
            nm.h3(new Runnable() { // from class: rxe
                @Override // java.lang.Runnable
                public final void run() {
                    byte b2 = r3;
                    xa7 xa7Var2 = xa7Var;
                    int i3 = i;
                    switch (b2) {
                        case 0:
                            yv7 f = yv7.f(i3);
                            Boolean bool = Boolean.TRUE;
                            f.k(yv7.C1, xa7Var2, null, null, bool, bool);
                            break;
                        default:
                            yv7.f(i3).k(yv7.C1, xa7Var2, null, null, Boolean.FALSE, null);
                            break;
                    }
                }
            });
            return;
        }
        if (F(xa7Var)) {
            bl2 w0 = DictationAsr.w0(sq3.g(xa7.E0(xa7Var.k)));
            if (w0 == null) {
                str = null;
            } else {
                if (!DictationAsr.m0((xp3) w0.b)) {
                    C(xa7Var, hd2Var);
                    return;
                }
                str = w0.o();
            }
            s(xa7Var, str);
            return;
        }
        if (m(xa7Var)) {
            r(xa7Var);
            return;
        }
        if (y21.a) {
            tg4.b("sending Transcription request, msg_id=" + i2 + " dialog_id=" + m);
        }
        xl7.b0(i).i2(m, i2, xa7Var.k);
        a4e a4eVar = new a4e();
        a4eVar.peer = p1;
        a4eVar.msg_id = i2;
        if (R == null) {
            R = new HashMap();
        }
        final Integer valueOf = Integer.valueOf(v(xa7Var));
        R.put(valueOf, xa7Var);
        T.remove(valueOf);
        ConnectionsManager.getInstance(i).sendRequest(a4eVar, new RequestDelegate() { // from class: sxe
            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                long j;
                boolean z2;
                String str2;
                boolean remove = xxe.T.remove(valueOf);
                int i3 = i2;
                if (remove) {
                    if (y21.a) {
                        tg4.b("Transcription reply for msg_id=" + i3 + " dropped: on-device now");
                        return;
                    }
                    return;
                }
                boolean z3 = tLObject instanceof ged;
                byte b2 = 8;
                int i4 = i;
                hd2 hd2Var2 = hd2Var;
                xa7 xa7Var2 = xa7Var;
                String str3 = "";
                if (z3) {
                    ged gedVar = (ged) tLObject;
                    String str4 = gedVar.text;
                    long j2 = gedVar.transcription_id;
                    boolean z4 = gedVar.pending;
                    boolean z5 = !z4;
                    if (!TextUtils.isEmpty(str4)) {
                        str3 = str4;
                    } else if (z4) {
                        str3 = null;
                    }
                    if ((gedVar.flags & 2) != 0) {
                        gj7 w1 = gj7.w1(i4);
                        int i5 = gedVar.trial_remains_num;
                        if (i5 != w1.O3) {
                            w1.O3 = i5;
                            w1.d4.edit().putInt("transcribeAudioTrialCurrentNumber", w1.O3).apply();
                        }
                        gj7 w12 = gj7.w1(i4);
                        int i6 = gedVar.trial_remains_until_date;
                        if (i6 != w12.N3) {
                            w12.N3 = i6;
                            w12.d4.edit().putInt("transcribeAudioTrialCooldownUntil", w12.N3).apply();
                            nm.h3(new sd7(w12, b2));
                        }
                        nm.h3(new joe(hd2Var2, gedVar, b2));
                    }
                    HashMap hashMap2 = xxe.Q;
                    if (hashMap2 == null) {
                        hashMap2 = new HashMap();
                        xxe.Q = hashMap2;
                    }
                    hashMap2.put(Long.valueOf(j2), xa7Var2);
                    xa7Var2.k.voiceTranscriptionId = j2;
                    j = j2;
                    z2 = z5;
                } else {
                    if (tL_error != null && (str2 = tL_error.text) != null && str2.startsWith("FLOOD_WAIT_")) {
                        gj7 w13 = gj7.w1(i4);
                        if (w13.O3 != 0) {
                            w13.O3 = 0;
                            w13.d4.edit().putInt("transcribeAudioTrialCurrentNumber", w13.O3).apply();
                        }
                        gj7 w14 = gj7.w1(i4);
                        int intValue = Utilities.A(tL_error.text).intValue() + ConnectionsManager.getInstance(i4).getCurrentTime();
                        if (intValue != w14.N3) {
                            w14.N3 = intValue;
                            w14.d4.edit().putInt("transcribeAudioTrialCooldownUntil", w14.N3).apply();
                            nm.h3(new sd7(w14, b2));
                        }
                        nm.h3(new ame(xa7Var2, hd2Var2, i4, (byte) 3));
                        return;
                    }
                    j = 0;
                    z2 = true;
                }
                String str5 = str3;
                long elapsedRealtime2 = SystemClock.elapsedRealtime() - elapsedRealtime;
                xxe.u(xa7Var2);
                TLRPC.Message message3 = xa7Var2.k;
                message3.voiceTranscriptionOpen = true;
                message3.voiceTranscriptionFinal = z2;
                message3.voiceTranscriptionLocal = false;
                message3.voiceTranscriptionWords = null;
                if (y21.a) {
                    tg4.b("Transcription request sent, received final=" + z2 + " id=" + j + " text=" + str5);
                }
                xl7 b0 = xl7.b0(i4);
                b0.a.b(new v00((Object) b0, i3, m, (Object) xa7Var2.k, (Object) str5, (byte) 6));
                if (z2) {
                    nm.i3(new qxe(xa7Var2, j, str5, (byte) 1), Math.max(0L, 350 - elapsedRealtime2));
                }
            }
        }, b6f.h(i).p() ? (byte) 0 : ConnectionsManager.USE_IPV4_ONLY);
    }

    public static boolean F(xa7 xa7Var) {
        if (xa7Var != null) {
            int i = xa7Var.K1;
            if ((xa7.e5(xa7Var.k) || xa7Var.t4()) && ((m(xa7Var) || DictationAsr.T(i)) && DictationAsr.U(i) && xa7Var.P0() * 16000.0d * 4.0d < 3.145728E8d)) {
                return true;
            }
        }
        return false;
    }

    public static void a(Path path, int i, int i2, int i3, int i4, float f, float f2) {
        float a = trh.a(f, 0.0f, 1.0f);
        float a2 = trh.a(f2, 0.0f, 1.0f) - a;
        if (a2 <= 0.0f) {
            return;
        }
        if (i4 == 1) {
            nm.P.set(i - i3, i2, i, i2 + i3);
        } else if (i4 == 2) {
            nm.P.set(i - i3, i2 - i3, i, i2);
        } else if (i4 == 3) {
            nm.P.set(i, i2 - i3, i + i3, i2);
        } else if (i4 == 4) {
            nm.P.set(i, i2, i + i3, i2 + i3);
        }
        path.addArc(nm.P, (a * 90.0f) + ((i4 * 90) - 180), a2 * 90.0f);
    }

    public static void b(Path path, int i, int i2, int i3, int i4, float f, float f2, float f3, float f4) {
        if (f <= f2) {
            float f5 = f4 - f3;
            a(path, i, i2, i3, i4, Math.max(0.0f, f - f3) / f5, (Math.min(f2, f4) - f3) / f5);
        } else {
            float f6 = f4 - f3;
            a(path, i, i2, i3, i4, (f - f3) / f6, 1.0f);
            a(path, i, i2, i3, i4, 0.0f, (f2 - f3) / f6);
        }
    }

    public static void c(Path path, int i, int i2, int i3, int i4, float f, float f2) {
        if (i == i3 && i2 == i4) {
            return;
        }
        float a = trh.a(f, 0.0f, 1.0f);
        if (trh.a(f2, 0.0f, 1.0f) - a <= 0.0f) {
            return;
        }
        path.moveTo(nm.Y1(a, i, i3), nm.Y1(a, i2, i4));
        path.lineTo(nm.Y1(r8, i, i3), nm.Y1(r8, i2, i4));
    }

    public static void d(Path path, int i, int i2, int i3, int i4, float f, float f2, float f3, float f4) {
        if (i == i3 && i2 == i4) {
            return;
        }
        if (f <= f2) {
            float f5 = f4 - f3;
            c(path, i, i2, i3, i4, Math.max(0.0f, f - f3) / f5, (Math.min(f2, f4) - f3) / f5);
        } else {
            float f6 = f4 - f3;
            c(path, i, i2, i3, i4, (f - f3) / f6, 1.0f);
            c(path, i, i2, i3, i4, 0.0f, (f2 - f3) / f6);
        }
    }

    public static boolean e(xa7 xa7Var) {
        if (xa7Var != null) {
            int i = xa7Var.K1;
            if (xa7Var.k != null) {
                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i);
                gj7 w1 = gj7.w1(i);
                if (l(xa7Var)) {
                    return true;
                }
                if (w1.M3 > 0 && xa7Var.P0() <= w1.r4.f2.f()) {
                    return w1.N3 == 0 || connectionsManager.getCurrentTime() > w1.N3 || w1.O3 > 0;
                }
            }
        }
        return false;
    }

    public static void f(xa7 xa7Var) {
        if (!k(xa7Var)) {
            if (n(xa7Var)) {
                E(xa7Var, false, null);
                return;
            }
            return;
        }
        int i = xa7Var.K1;
        Integer valueOf = Integer.valueOf(v(xa7Var));
        TLRPC.Message message = xa7Var.k;
        HashMap hashMap = R;
        if (hashMap != null && hashMap.remove(valueOf) != null) {
            T.add(valueOf);
        }
        HashMap hashMap2 = Q;
        if (hashMap2 != null) {
            long j = message.voiceTranscriptionId;
            if (j != 0) {
                hashMap2.remove(Long.valueOf(j));
            }
        }
        message.voiceTranscription = null;
        message.voiceTranscriptionWords = null;
        message.voiceTranscriptionId = 0L;
        message.voiceTranscriptionFinal = false;
        message.voiceTranscriptionOpen = false;
        xl7 b0 = xl7.b0(i);
        b0.a.b(new v00((Object) b0, xa7Var.j1(), xa7.E0(xa7Var.k), (Object) message, (Object) null, (byte) 6));
        if (y21.a) {
            tg4.b("server transcription of msg_id=" + xa7Var.j1() + " pending while on-device now: transcribing on the device");
        }
        bl2 w0 = DictationAsr.w0(sq3.g(xa7.E0(xa7Var.k)));
        int i2 = yv7.C1;
        if (w0 == null || DictationAsr.m0((xp3) w0.b)) {
            yv7.f(i).k(i2, xa7Var, null, null, Boolean.FALSE, null);
        } else {
            C(xa7Var, null);
            yv7.f(i).k(i2, xa7Var);
        }
    }

    public static boolean h(xa7 xa7Var, long j, String str) {
        try {
            HashMap hashMap = Q;
            xa7 xa7Var2 = xa7Var == null ? (hashMap == null || !hashMap.containsKey(Long.valueOf(j))) ? null : (xa7) Q.remove(Long.valueOf(j)) : xa7Var;
            if (xa7Var2 != null && xa7Var2.k != null) {
                HashMap hashMap2 = R;
                if (hashMap2 != null) {
                    hashMap2.remove(Integer.valueOf(v(xa7Var2)));
                }
                TLRPC.Message message = xa7Var2.k;
                message.voiceTranscriptionFinal = true;
                message.voiceTranscriptionLocal = false;
                message.voiceTranscriptionWords = null;
                xl7 b0 = xl7.b0(xa7Var2.K1);
                b0.a.b(new v00((Object) b0, xa7Var2.j1(), xa7.E0(xa7Var2.k), (Object) xa7Var2.k, (Object) str, (byte) 6));
                nm.h3(new qxe(xa7Var2, j, str, (byte) 0));
                return true;
            }
        } catch (Exception unused) {
        }
        return false;
    }

    public static int i(int i) {
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i);
        gj7 w1 = gj7.w1(i);
        if (w1.M3 <= 0) {
            return 0;
        }
        return (w1.N3 == 0 || connectionsManager.getCurrentTime() > w1.N3) ? w1.M3 : w1.O3;
    }

    public static boolean k(xa7 xa7Var) {
        if (xa7Var != null && xa7Var.k != null && F(xa7Var) && !m(xa7Var)) {
            TLRPC.Message message = xa7Var.k;
            if (!message.voiceTranscriptionLocal && !message.voiceTranscriptionFinal) {
                if (!U.containsKey(Integer.valueOf(v(xa7Var)))) {
                    return message.voiceTranscriptionOpen || o(xa7Var);
                }
            }
        }
        return false;
    }

    public static boolean l(xa7 xa7Var) {
        if (xa7Var != null && xa7Var.k != null) {
            gj7 w1 = gj7.w1(xa7Var.K1);
            tub O0 = w1.O0(Long.valueOf(xa7Var.y0()));
            if (pe2.n0(O0) && O0.level >= w1.r4.p2.f()) {
                return true;
            }
        }
        return false;
    }

    public static boolean m(xa7 xa7Var) {
        return xa7Var != null && fj3.B(xa7.E0(xa7Var.k));
    }

    public static boolean n(xa7 xa7Var) {
        TLRPC.Message message;
        if (xa7Var != null && (message = xa7Var.k) != null && ((xa7.e5(message) || xa7Var.t4()) && xa7Var.C4())) {
            TLRPC.Message message2 = xa7Var.k;
            if (message2.voiceTranscriptionOpen && message2.voiceTranscriptionFinal && message2.voiceTranscription != null && message2.voiceTranscriptionLocal && !F(xa7Var) && ((b6f.h(xa7Var.K1).p() || e(xa7Var)) && !o(xa7Var))) {
                return true;
            }
        }
        return k(xa7Var);
    }

    public static boolean o(xa7 xa7Var) {
        TLRPC.Message message;
        HashMap hashMap = R;
        if (hashMap != null && (hashMap.containsValue(xa7Var) || R.containsKey(Integer.valueOf(v(xa7Var))))) {
            return true;
        }
        HashMap hashMap2 = Q;
        return (hashMap2 == null || xa7Var == null || (message = xa7Var.k) == null || !hashMap2.containsKey(Long.valueOf(message.voiceTranscriptionId))) ? false : true;
    }

    public static boolean p(xa7 xa7Var) {
        if (!xa7Var.t4()) {
            return true;
        }
        ArrayList arrayList = S;
        return arrayList != null && arrayList.contains(Integer.valueOf(v(xa7Var)));
    }

    public static void q(Integer num) {
        wd1 wd1Var;
        HashMap hashMap = W;
        hashMap.remove(num);
        if (!hashMap.isEmpty() || (wd1Var = X) == null) {
            return;
        }
        wd1Var.e();
        X = null;
    }

    public static void r(xa7 xa7Var) {
        q(Integer.valueOf(v(xa7Var)));
        U.remove(Integer.valueOf(v(xa7Var)));
        V.remove(Integer.valueOf(v(xa7Var)));
        HashMap hashMap = R;
        if (hashMap != null) {
            hashMap.remove(Integer.valueOf(v(xa7Var)));
        }
        if (y21.a) {
            tg4.b("local transcription of msg_id=" + xa7Var.j1() + " failed");
        }
        yv7.f(xa7Var.K1).k(yv7.C1, xa7Var);
    }

    public static void s(xa7 xa7Var, String str) {
        r(xa7Var);
        if (y21.a) {
            tg4.b("local transcription of msg_id=" + xa7Var.j1() + ": no model and no auto-download, opening speech settings (lang=" + str + ")");
        }
        e T2 = LaunchActivity.T();
        if (T2 != null) {
            T2.presentFragment(new xwa(str));
        }
    }

    public static void u(xa7 xa7Var) {
        if (xa7Var == null || p(xa7Var)) {
            return;
        }
        ArrayList arrayList = S;
        if (arrayList == null) {
            arrayList = new ArrayList(1);
            S = arrayList;
        }
        arrayList.add(Integer.valueOf(v(xa7Var)));
    }

    public static int v(xa7 xa7Var) {
        if (xa7Var == null) {
            return 0;
        }
        return Objects.hash(Integer.valueOf(xa7Var.K1), Long.valueOf(xa7.E0(xa7Var.k)), Integer.valueOf(xa7Var.j1()));
    }

    public static void z(xa7 xa7Var, boolean z) {
        TLRPC.Message message = xa7Var.k;
        if (message != null) {
            message.voiceTranscriptionForce = true;
            xl7.b0(xa7Var.K1).i2(xa7.E0(xa7Var.k), xa7Var.j1(), xa7Var.k);
            if (z) {
                nm.h3(new cu1(xa7Var, (byte) 4));
            }
        }
    }

    public final int G() {
        return this.u.width();
    }

    public final void g(Canvas canvas, float f) {
        float f2;
        boolean z;
        float[] fArr;
        Rect rect = this.u;
        this.v.set(rect.left - nm.M(8.0f), rect.top - nm.M(8.0f), nm.M(8.0f) + rect.right, nm.M(8.0f) + rect.bottom);
        Path path = this.D;
        if (path == null) {
            this.D = new Path();
        } else {
            path.rewind();
        }
        RectF rectF = nm.P;
        rectF.set(rect);
        Path path2 = this.D;
        float f3 = this.F;
        path2.addRoundRect(rectF, f3, f3, Path.Direction.CW);
        canvas.save();
        canvas.clipPath(this.D);
        float f4 = this.e * f;
        float f5 = 1.0f;
        if (f4 > 0.0f) {
            od2 od2Var = ((uc2) this).Y.a;
            od2Var.Q3();
            Paint e2 = od2Var.W5.e6() ? od2Var.e2(1.0f, 1) : od2Var.h2("paintChatTimeBackground");
            int alpha = e2.getAlpha();
            e2.setAlpha((int) (alpha * f4));
            canvas.drawRect(rect, e2);
            e2.setAlpha(alpha);
        }
        Paint paint = this.f;
        if (paint != null) {
            int alpha2 = paint.getAlpha();
            this.f.setAlpha((int) (alpha2 * f));
            canvas.drawRect(rect, this.f);
            this.f.setAlpha(alpha2);
        }
        wu9 wu9Var = this.q;
        if (wu9Var != null) {
            wu9Var.setBounds(rect);
            this.q.draw(canvas);
        }
        canvas.restore();
        boolean z2 = false;
        float f6 = this.l.f(false, this.k ? 1.0f : 0.0f);
        if (f6 > 0.0f) {
            long elapsedRealtime = (long) ((SystemClock.elapsedRealtime() - this.t) * 0.75f);
            float[] fArr2 = this.O;
            if (fArr2 == null) {
                fArr2 = new float[2];
                this.O = fArr2;
            }
            long j = elapsedRealtime % 5400;
            float f7 = (1520 * j) / 5400.0f;
            fArr2[0] = f7 - 20.0f;
            fArr2[1] = f7;
            int i = 0;
            while (true) {
                fArr = this.O;
                if (i >= 4) {
                    break;
                }
                float f8 = fArr[1];
                int i2 = i * 1350;
                boolean z3 = z2;
                pc4 pc4Var = this.C;
                fArr[1] = (pc4Var.getInterpolation((j - i2) / 667.0f) * 250.0f) + f8;
                float[] fArr3 = this.O;
                fArr3[z3 ? 1 : 0] = (pc4Var.getInterpolation((j - (i2 + 667)) / 667.0f) * 250.0f) + fArr3[z3 ? 1 : 0];
                i++;
                f5 = f5;
                z2 = z3 ? 1 : 0;
            }
            f2 = f5;
            z = z2;
            Path path3 = this.h;
            if (path3 == null) {
                this.h = new Path();
            } else {
                path3.rewind();
            }
            float max = Math.max(40.0f * f6, fArr[1] - fArr[z ? 1 : 0]);
            float f9 = ((f2 - f6) * max * (this.k ? 0.0f : f2)) + fArr[z ? 1 : 0];
            float f10 = (max * f6) + f9;
            float f11 = f9 % 360.0f;
            float f12 = f10 % 360.0f;
            if (f11 < 0.0f) {
                f11 += 360.0f;
            }
            float f13 = f11;
            if (f12 < 0.0f) {
                f12 += 360.0f;
            }
            float f14 = f12;
            Path path4 = this.h;
            int centerX = rect.centerX();
            int i3 = rect.top;
            d(path4, centerX, i3, rect.right - this.F, i3, f13, f14, 0.0f, this.H);
            b(this.h, rect.right, rect.top, this.G, 1, f13, f14, this.H, this.I);
            Path path5 = this.h;
            int i4 = rect.right;
            int i5 = rect.top;
            int i6 = this.F;
            int i7 = i5 + i6;
            int i8 = rect.bottom - i6;
            float f15 = this.I;
            d(path5, i4, i7, i4, i8, f13, f14, f15, 180.0f - f15);
            b(this.h, rect.right, rect.bottom, this.G, 2, f13, f14, 180.0f - this.I, 180.0f - this.H);
            Path path6 = this.h;
            int i9 = rect.right;
            int i10 = this.F;
            int i11 = i9 - i10;
            int i12 = rect.bottom;
            int i13 = rect.left + i10;
            float f16 = this.H;
            d(path6, i11, i12, i13, i12, f13, f14, 180.0f - f16, f16 + 180.0f);
            b(this.h, rect.left, rect.bottom, this.G, 3, f13, f14, this.H + 180.0f, this.I + 180.0f);
            Path path7 = this.h;
            int i14 = rect.left;
            int i15 = rect.bottom;
            int i16 = this.F;
            int i17 = i15 - i16;
            int i18 = rect.top + i16;
            float f17 = this.I;
            d(path7, i14, i17, i14, i18, f13, f14, f17 + 180.0f, 360.0f - f17);
            b(this.h, rect.left, rect.top, this.G, 4, f13, f14, 360.0f - this.I, 360.0f - this.H);
            d(this.h, rect.left + this.F, rect.top, rect.centerX(), rect.top, f13, f14, 360.0f - this.H, 360.0f);
            this.g.setStrokeWidth(nm.M(1.5f));
            int alpha3 = this.g.getAlpha();
            this.g.setAlpha((int) (alpha3 * f));
            canvas.drawPath(this.h, this.g);
            this.g.setAlpha(alpha3);
            this.r.invalidate();
        } else {
            f2 = 1.0f;
            z = false;
        }
        canvas.save();
        canvas.translate(nm.M(-13.0f) + rect.centerX(), nm.M(-13.0f) + rect.centerY());
        canvas.saveLayerAlpha(0.0f, 0.0f, nm.M(26.0f), nm.M(26.0f), yv7.d4, 31);
        if (this.y) {
            pa9 pa9Var = this.n;
            pa9Var.setAlpha((int) (this.m * f));
            pa9Var.draw(canvas);
        } else {
            pa9 pa9Var2 = this.p;
            pa9Var2.setAlpha((int) (this.o * f));
            pa9Var2.draw(canvas);
        }
        float e = this.j.e((!this.i || this.y || this.k) ? z : true);
        if (e > 0.0f) {
            canvas.save();
            canvas.translate(nm.M(18.0f), nm.M(12.0f));
            if (this.J == null) {
                Paint paint2 = new Paint(1);
                this.J = paint2;
                paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
            }
            RectF rectF2 = nm.P;
            rectF2.set(0.0f, -nm.M(0.4f), nm.M(6.666f), nm.M(8.733f));
            canvas.scale(e, e, rectF2.centerX(), rectF2.centerY());
            canvas.drawRoundRect(rectF2, nm.M(2.0f), nm.M(2.0f), this.J);
            Paint paint3 = this.K;
            if (paint3 == null) {
                paint3 = new Paint(1);
                this.K = paint3;
            }
            paint3.setColor(this.c);
            int i19 = (int) (e * 255.0f);
            this.K.setAlpha(i19);
            rectF2.set(0.0f, nm.M(3.33f), nm.M(6.666f), nm.M(8.33f));
            canvas.drawRoundRect(rectF2, nm.M(1.33f), nm.M(1.33f), this.K);
            if (this.N == null || Math.abs(this.M - nm.p) > 0.1f) {
                this.M = nm.p;
                Path path8 = new Path();
                this.N = path8;
                path8.moveTo(nm.M(1.66f), nm.M(3.33f));
                this.N.lineTo(nm.M(1.66f), nm.M(2.0f));
                rectF2.set(nm.M(1.66f), nm.M(0.33f), nm.M(4.99f), nm.M(3.6599998f));
                this.N.arcTo(rectF2, -180.0f, 180.0f, z);
                this.N.lineTo(nm.M(5.0f), nm.M(3.33f));
            }
            if (this.L == null) {
                Paint paint4 = new Paint(1);
                this.L = paint4;
                paint4.setStyle(Paint.Style.STROKE);
            }
            this.L.setStrokeWidth(nm.M(f2));
            this.L.setColor(this.c);
            this.L.setAlpha(i19);
            canvas.drawPath(this.N, this.L);
            canvas.restore();
        }
        canvas.restore();
        canvas.restore();
    }

    public final int j() {
        return this.u.height();
    }

    public final void t() {
        boolean z;
        TLRPC.Message message;
        od2 od2Var = this.r;
        if (od2Var != null) {
            this.w = false;
            xa7 messageObject = od2Var.getMessageObject();
            if (this.z && messageObject != null && (message = messageObject.k) != null && message.voiceTranscriptionExpanded && messageObject.R2 && messageObject.C()) {
                wu9 wu9Var = this.q;
                if (wu9Var != null) {
                    wu9Var.setState(StateSet.NOTHING);
                    od2Var.invalidate();
                }
                this.A = false;
                int i = messageObject.K1;
                messageObject.k.voiceTranscriptionExpanded = false;
                xl7.b0(i).i2(xa7.E0(messageObject.k), messageObject.j1(), messageObject.k);
                yv7 f = yv7.f(i);
                Boolean bool = Boolean.TRUE;
                f.k(yv7.C1, messageObject, null, null, bool, bool);
                return;
            }
            boolean z2 = this.z;
            boolean z3 = !z2;
            boolean z4 = this.x;
            if (z2) {
                y(false, true);
                w(false, true);
                z = true;
            } else {
                z = !this.k;
                if ((z4 || e(od2Var.getMessageObject()) || F(od2Var.getMessageObject())) && od2Var.getMessageObject().C4()) {
                    w(true, true);
                }
            }
            wu9 wu9Var2 = this.q;
            if (wu9Var2 != null) {
                wu9Var2.setState(StateSet.NOTHING);
                od2Var.invalidate();
            }
            this.A = false;
            if (z) {
                if (z4 || z2) {
                    if (!z2) {
                        this.w = true;
                    }
                    E(od2Var.getMessageObject(), z3, od2Var.getDelegate());
                } else if (e(od2Var.getMessageObject()) || F(od2Var.getMessageObject()) || !(od2Var.getMessageObject() == null || od2Var.getMessageObject().k == null || TextUtils.isEmpty(od2Var.getMessageObject().k.voiceTranscription))) {
                    E(od2Var.getMessageObject(), z3, od2Var.getDelegate());
                } else if (od2Var.getDelegate() != null) {
                    if (gj7.w1(od2Var.g6).M3 > 0) {
                        od2Var.getDelegate().X(3);
                    } else {
                        od2Var.getDelegate().X(0);
                    }
                }
            }
        }
    }

    public final void w(boolean z, boolean z2) {
        this.k = z;
        d7a d7aVar = this.s;
        if (!d7aVar.z && z && d7aVar.B.c <= 0.0f) {
            d7aVar.A = SystemClock.elapsedRealtime();
        }
        d7aVar.z = z;
        od2 od2Var = d7aVar.n;
        if (od2Var != null) {
            od2Var.invalidate();
        }
        sn snVar = this.l;
        if (!z2) {
            snVar.g(this.k, true);
        } else if (snVar.c <= 0.0f) {
            this.t = SystemClock.elapsedRealtime();
        }
        od2 od2Var2 = this.r;
        if (od2Var2 != null) {
            od2Var2.invalidate();
        }
    }

    public final void x(boolean z, boolean z2) {
        od2 od2Var;
        if (this.i != z && (od2Var = this.r) != null) {
            od2Var.invalidate();
        }
        this.i = z;
        if (z2) {
            return;
        }
        this.j.g(z, true);
    }

    public final void y(boolean z, boolean z2) {
        boolean z3 = this.z;
        if (!z3 && z && this.w) {
            this.w = false;
            ((uc2) this).Y.a.W2 = true;
        }
        this.z = z;
        pa9 pa9Var = this.p;
        pa9 pa9Var2 = this.n;
        if (!z2) {
            this.y = z;
            pa9Var2.stop();
            pa9Var.stop();
            pa9Var2.I(0);
            pa9Var.I(0);
        } else if (z) {
            if (!z3) {
                this.y = false;
                pa9Var2.I(0);
                pa9Var.I(0);
                pa9Var.start();
            }
        } else if (z3) {
            this.y = true;
            pa9Var.I(0);
            pa9Var2.I(0);
            pa9Var2.start();
        }
        od2 od2Var = this.r;
        if (od2Var != null) {
            od2Var.invalidate();
        }
    }
}
