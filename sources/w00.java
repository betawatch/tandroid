// default package

import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.media.AudioDeviceInfo;
import android.media.AudioManager;
import android.os.Build;
import android.provider.Settings;
import android.util.Pair;
import android.util.SparseArray;
import j$.util.Objects;
import java.util.HashSet;
import java.util.List;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class w00 {
    public static final ig9 e;
    public static final w00 f;
    public static final ig9 g;
    public static final ct5 h;
    public final SparseArray a = new SparseArray();
    public final int b;
    public final ys5 c;
    public final ys5 d;

    static {
        ig9 u = ys5.u(12);
        e = u;
        f = new w00(ys5.u(v00.d), u, ig9.e);
        Object[] objArr = {2, 5, 6};
        i3f.a(3, objArr);
        g = ys5.o(3, objArr);
        cq cqVar = new cq(4);
        cqVar.x(5, 6);
        cqVar.x(17, 6);
        cqVar.x(7, 6);
        cqVar.x(30, 10);
        cqVar.x(18, 6);
        cqVar.x(6, 8);
        cqVar.x(8, 8);
        cqVar.x(14, 8);
        h = cqVar.e(true);
    }

    public w00(ig9 ig9Var, ys5 ys5Var, List list) {
        for (int i = 0; i < ig9Var.d; i++) {
            v00 v00Var = (v00) ig9Var.get(i);
            this.a.put(v00Var.a, v00Var);
        }
        int i2 = 0;
        for (int i3 = 0; i3 < this.a.size(); i3++) {
            i2 = Math.max(i2, ((v00) this.a.valueAt(i3)).b);
        }
        this.b = i2;
        this.c = ys5.q(ys5Var);
        this.d = ys5.q(list);
    }

    public static ig9 a(int[] iArr, int i) {
        vs5 p = ys5.p();
        if (iArr == null) {
            iArr = new int[0];
        }
        for (int i2 : iArr) {
            p.c(new v00(i2, i));
        }
        return p.f();
    }

    /* JADX WARN: Code restructure failed: missing block: B:45:0x00c6, code lost:
    
        if (r0.equals("Xiaomi") == false) goto L50;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static w00 b(Context context, Intent intent, t00 t00Var, AudioDeviceInfo audioDeviceInfo, List list) {
        AudioManager e2 = m10.e(context);
        if (audioDeviceInfo == null) {
            audioDeviceInfo = Build.VERSION.SDK_INT >= 33 ? t4.f(e2, t00Var) : null;
        }
        ys5 b = audioDeviceInfo != null ? bwa.b(audioDeviceInfo) : e;
        if (Build.VERSION.SDK_INT >= 33 && (dkc.Q(context) || context.getPackageManager().hasSystemFeature("android.hardware.type.automotive"))) {
            return t4.e(e2, t00Var, b, list);
        }
        for (AudioDeviceInfo audioDeviceInfo2 : audioDeviceInfo == null ? e2.getDevices(2) : new AudioDeviceInfo[]{audioDeviceInfo}) {
            if (are.a(audioDeviceInfo2.getType())) {
                return new w00(ys5.u(v00.d), b, list);
            }
        }
        jt5 jt5Var = new jt5(4);
        jt5Var.c(2);
        if (Build.VERSION.SDK_INT >= 29 && (dkc.Q(context) || context.getPackageManager().hasSystemFeature("android.hardware.type.automotive"))) {
            ig9 f2 = js.f(t00Var);
            f2.getClass();
            jt5Var.d(f2);
            return new w00(a(oye.e(jt5Var.g()), 10), b, list);
        }
        ContentResolver contentResolver = context.getContentResolver();
        boolean z = Settings.Global.getInt(contentResolver, "use_external_surround_sound_flag", 0) == 1;
        if (!z) {
            String str = Build.MANUFACTURER;
            if (!str.equals("Amazon")) {
            }
        }
        if (Settings.Global.getInt(contentResolver, "external_surround_sound_enabled", 0) == 1) {
            ig9 ig9Var = g;
            ig9Var.getClass();
            jt5Var.d(ig9Var);
        }
        if (intent == null || z || intent.getIntExtra("android.media.extra.AUDIO_PLUG_STATE", 0) != 1) {
            return new w00(a(oye.e(jt5Var.g()), 10), b, list);
        }
        int[] intArrayExtra = intent.getIntArrayExtra("android.media.extra.ENCODINGS");
        if (intArrayExtra != null) {
            List a = oye.a(intArrayExtra);
            a.getClass();
            jt5Var.d(a);
        }
        return new w00(a(oye.e(jt5Var.g()), intent.getIntExtra("android.media.extra.MAX_CHANNEL_COUNT", 10)), b, list);
    }

    /* JADX WARN: Code restructure failed: missing block: B:43:0x00ca, code lost:
    
        if (r8 != 5) goto L62;
     */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:36:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Pair c(t00 t00Var, or4 or4Var) {
        String str = or4Var.t;
        int i = or4Var.O;
        int i2 = or4Var.N;
        str.getClass();
        int c = al7.c(str, or4Var.l);
        Integer valueOf = Integer.valueOf(c);
        ct5 ct5Var = h;
        if (!ct5Var.containsKey(valueOf)) {
            return null;
        }
        int i3 = 6;
        SparseArray sparseArray = this.a;
        if (c == 18 && !dkc.k(sparseArray, 18)) {
            c = 6;
        } else if ((c == 8 && !dkc.k(sparseArray, 8)) || (c == 30 && !dkc.k(sparseArray, 30))) {
            c = 7;
        }
        if (!dkc.k(sparseArray, c)) {
            return null;
        }
        v00 v00Var = (v00) sparseArray.get(c);
        v00Var.getClass();
        int i4 = v00Var.b;
        kt5 kt5Var = v00Var.c;
        boolean z = false;
        if (i2 == -1 || c == 18) {
            int i5 = or4Var.P;
            if (i5 == -1) {
                i5 = 48000;
            }
            int i6 = v00Var.a;
            if (kt5Var == null) {
                if (Build.VERSION.SDK_INT >= 29) {
                    i4 = js.h(i6, i5, t00Var);
                } else {
                    Object obj = ct5Var.get(Integer.valueOf(i6));
                    i4 = ((Integer) (obj != null ? obj : 0)).intValue();
                }
            }
        } else {
            if (!or4Var.t.equals("audio/vnd.dts.uhd;profile=p2") || Build.VERSION.SDK_INT >= 33) {
                v00 v00Var2 = v00.d;
                if (kt5Var != null) {
                    int t = i != -1 ? i : dkc.t(i2);
                    if (t != 0) {
                        z = kt5Var.contains(Integer.valueOf(t));
                    }
                } else if (i2 <= i4) {
                    z = true;
                }
                if (!z) {
                    return null;
                }
            } else if (i2 > 10) {
                return null;
            }
            i4 = i2;
        }
        int i7 = Build.VERSION.SDK_INT;
        if (i7 <= 28) {
            if (i4 == 7) {
                i3 = 8;
            } else if (i4 != 3) {
                if (i4 != 4) {
                }
            }
            HashSet hashSet = ux6.a;
            if (i7 <= 26 && "fugu".equals(Build.DEVICE) && i3 == 1) {
                i3 = 2;
            }
            if (i != -1 || i2 != i3) {
                i = dkc.t(i3);
            }
            if (i != 0) {
                return null;
            }
            return Pair.create(Integer.valueOf(c), Integer.valueOf(i));
        }
        i3 = i4;
        HashSet hashSet2 = ux6.a;
        if (i7 <= 26) {
            i3 = 2;
        }
        if (i != -1) {
        }
        i = dkc.t(i3);
        if (i != 0) {
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof w00)) {
            return false;
        }
        w00 w00Var = (w00) obj;
        return dkc.m(this.a, w00Var.a) && this.b == w00Var.b && Objects.equals(this.c, w00Var.c) && Objects.equals(this.d, w00Var.d);
    }

    public final int hashCode() {
        return Objects.hashCode(this.d) + ((Objects.hashCode(this.c) + ((dkc.n(this.a) + (this.b * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "AudioCapabilities[maxChannelCount=" + this.b + ", audioProfiles=" + this.a + ", speakerLayoutChannelMasks=" + this.c + ", spatializerChannelMasks=" + this.d + "]";
    }
}
