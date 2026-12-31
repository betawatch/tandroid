// default package

import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.util.LongSparseArray;
import android.util.SparseArray;
import java.io.File;
import java.util.ArrayList;
import org.json.JSONObject;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.SerializedData;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class zue implements ss7 {
    public int H;
    public int I;
    public c1d J;
    public boolean K;
    public String L;
    public String M;
    public k1c N;
    public k1c O;
    public int P;
    public int Q;
    public int R;
    public int S;
    public int T;
    public int U;
    public int V;
    public boolean W;
    public boolean X;
    public boolean Y;
    public byte Z;
    public String a;
    public int a0;
    public String b;
    public int b0;
    public String c;
    public int c0;
    public String d;
    public int d0;
    public String e;
    public SparseArray e0;
    public boolean f;
    public ArrayList f0;
    public LongSparseArray g0;
    public boolean h;
    public final LongSparseArray h0;
    public int i0;
    public int j0;
    public String k0;
    public String l0;
    public vue m0;
    public boolean n;
    public int n0;
    public int r;
    public int s;
    public int w;
    public int x;
    public int y;

    public zue(zue zueVar) {
        this.y = 45;
        this.K = true;
        this.Y = true;
        this.d0 = -1;
        this.h0 = new LongSparseArray();
        this.i0 = 0;
        this.j0 = 100;
        this.n0 = -1;
        this.a = zueVar.a;
        this.b = zueVar.b;
        this.c = zueVar.c;
        this.d = zueVar.d;
        this.e = zueVar.e;
        this.f = zueVar.f;
        this.h = zueVar.h;
        this.n = zueVar.n;
        this.r = zueVar.r;
        this.s = zueVar.s;
        this.w = zueVar.w;
        this.x = zueVar.x;
        this.y = zueVar.y;
        this.H = zueVar.H;
        this.I = zueVar.I;
        this.J = zueVar.J;
        this.K = zueVar.K;
        this.L = zueVar.L;
        this.M = zueVar.M;
        this.N = zueVar.N;
        this.O = zueVar.O;
        this.P = zueVar.P;
        this.Q = zueVar.Q;
        this.R = zueVar.R;
        this.S = zueVar.S;
        this.T = zueVar.T;
        this.U = zueVar.U;
        this.V = zueVar.V;
        this.W = zueVar.W;
        this.X = zueVar.X;
        this.Y = zueVar.Y;
        this.Z = zueVar.Z;
        this.a0 = zueVar.a0;
        this.b0 = zueVar.b0;
        this.c0 = zueVar.c0;
        this.d0 = zueVar.d0;
        this.e0 = zueVar.e0;
        this.f0 = zueVar.f0;
        this.g0 = zueVar.g0;
        this.j0 = zueVar.j0;
        this.k0 = zueVar.k0;
        this.l0 = zueVar.l0;
        this.m0 = zueVar.m0;
    }

    public static boolean a(yue yueVar, d1d d1dVar) {
        boolean z;
        boolean z2;
        long j;
        long j2;
        long j3;
        int i;
        int i2;
        String str;
        float f;
        jbd jbdVar;
        int intValue = d1dVar.message_colors.size() > 0 ? d1dVar.message_colors.get(0).intValue() | (-16777216) : 0;
        int intValue2 = d1dVar.message_colors.size() > 1 ? d1dVar.message_colors.get(1).intValue() | (-16777216) : 0;
        if (intValue == intValue2) {
            intValue2 = 0;
        }
        int intValue3 = d1dVar.message_colors.size() > 2 ? d1dVar.message_colors.get(2).intValue() | (-16777216) : 0;
        int intValue4 = d1dVar.message_colors.size() > 3 ? d1dVar.message_colors.get(3).intValue() | (-16777216) : 0;
        ibd ibdVar = d1dVar.wallpaper;
        if (ibdVar == null || (jbdVar = ibdVar.settings) == null) {
            z = false;
            z2 = true;
            j = 0;
            j2 = 0;
            j3 = 0;
            i = 0;
            i2 = 0;
        } else {
            i = ave.a1(jbdVar.background_color);
            j = d1dVar.wallpaper.settings.second_background_color == 0 ? 4294967296L : ave.a1(r11);
            j2 = d1dVar.wallpaper.settings.third_background_color == 0 ? 4294967296L : ave.a1(r11);
            j3 = d1dVar.wallpaper.settings.fourth_background_color != 0 ? ave.a1(r11) : 4294967296L;
            i2 = pm.u1(d1dVar.wallpaper.settings.rotation, false);
            z = false;
            ibd ibdVar2 = d1dVar.wallpaper;
            z2 = true;
            if (!(ibdVar2 instanceof nbd) && ibdVar2.pattern) {
                str = ibdVar2.slug;
                f = ibdVar2.settings.intensity / 100.0f;
                return (d1dVar.accent_color != yueVar.c && d1dVar.outbox_accent_color == yueVar.d && intValue == yueVar.e && intValue2 == yueVar.f && intValue3 == yueVar.g && intValue4 == yueVar.h && d1dVar.message_colors_animated == yueVar.i && ((long) i) == yueVar.j && j == yueVar.k && j2 == yueVar.l && j3 == yueVar.m && i2 == yueVar.n && TextUtils.equals(str, yueVar.o) && ((double) Math.abs(f - yueVar.p)) < 0.001d) ? z2 : z;
            }
        }
        str = null;
        f = 0.0f;
        if (d1dVar.accent_color != yueVar.c) {
        }
    }

    public static zue e(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        try {
            zue zueVar = new zue();
            zueVar.a = jSONObject.getString("name");
            zueVar.b = jSONObject.getString("path");
            if (jSONObject.has("account")) {
                zueVar.I = jSONObject.getInt("account");
            }
            if (jSONObject.has("info")) {
                try {
                    SerializedData serializedData = new SerializedData(Utilities.w(jSONObject.getString("info")));
                    zueVar.J = c1d.a(serializedData, serializedData.readInt32(true), true);
                } catch (Throwable th) {
                    qe4.g(th, true);
                }
            }
            if (jSONObject.has("loaded")) {
                zueVar.K = jSONObject.getBoolean("loaded");
            }
            return zueVar;
        } catch (Exception e) {
            qe4.g(e, true);
            return null;
        }
    }

    public static zue f(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        String[] split = str.split("\\|");
        if (split.length != 2) {
            return null;
        }
        zue zueVar = new zue();
        zueVar.a = split[0];
        zueVar.b = split[1];
        return zueVar;
    }

    public static void g(yue yueVar, d1d d1dVar) {
        jbd jbdVar;
        yueVar.c = d1dVar.accent_color;
        yueVar.d = d1dVar.outbox_accent_color;
        yueVar.e = d1dVar.message_colors.size() > 0 ? d1dVar.message_colors.get(0).intValue() | (-16777216) : 0;
        int intValue = d1dVar.message_colors.size() > 1 ? d1dVar.message_colors.get(1).intValue() | (-16777216) : 0;
        yueVar.f = intValue;
        if (yueVar.e == intValue) {
            yueVar.f = 0;
        }
        yueVar.g = d1dVar.message_colors.size() > 2 ? d1dVar.message_colors.get(2).intValue() | (-16777216) : 0;
        yueVar.h = d1dVar.message_colors.size() > 3 ? d1dVar.message_colors.get(3).intValue() | (-16777216) : 0;
        yueVar.i = d1dVar.message_colors_animated;
        ibd ibdVar = d1dVar.wallpaper;
        if (ibdVar == null || (jbdVar = ibdVar.settings) == null) {
            return;
        }
        if (jbdVar.background_color == 0) {
            yueVar.j = 4294967296L;
        } else {
            yueVar.j = ave.a1(r0);
        }
        jbd jbdVar2 = d1dVar.wallpaper.settings;
        if ((jbdVar2.flags & 16) == 0 || jbdVar2.second_background_color != 0) {
            yueVar.k = ave.a1(jbdVar2.second_background_color);
        } else {
            yueVar.k = 4294967296L;
        }
        jbd jbdVar3 = d1dVar.wallpaper.settings;
        if ((jbdVar3.flags & 32) == 0 || jbdVar3.third_background_color != 0) {
            yueVar.l = ave.a1(jbdVar3.third_background_color);
        } else {
            yueVar.l = 4294967296L;
        }
        jbd jbdVar4 = d1dVar.wallpaper.settings;
        if ((jbdVar4.flags & 64) == 0 || jbdVar4.fourth_background_color != 0) {
            yueVar.m = ave.a1(jbdVar4.fourth_background_color);
        } else {
            yueVar.m = 4294967296L;
        }
        yueVar.n = pm.u1(d1dVar.wallpaper.settings.rotation, false);
        ibd ibdVar2 = d1dVar.wallpaper;
        if ((ibdVar2 instanceof nbd) || !ibdVar2.pattern) {
            return;
        }
        yueVar.o = ibdVar2.slug;
        jbd jbdVar5 = ibdVar2.settings;
        yueVar.p = jbdVar5.intensity / 100.0f;
        yueVar.q = jbdVar5.motion;
    }

    public final boolean b(File file, String str) {
        int X0;
        try {
            Bitmap h1 = pm.h1(pm.M(640.0f), pm.M(360.0f), file.getAbsolutePath(), null, 0);
            if (h1 != null && this.r != 0) {
                Bitmap createBitmap = Bitmap.createBitmap(h1.getWidth(), h1.getHeight(), h1.getConfig());
                Canvas canvas = new Canvas(createBitmap);
                int i = this.w;
                if (i != 0) {
                    X0 = vk7.g(this.r, this.s, i, this.x);
                } else {
                    int i2 = this.s;
                    int i3 = this.r;
                    if (i2 != 0) {
                        X0 = pm.y0(i3, i2);
                        GradientDrawable gradientDrawable = new GradientDrawable(qf0.c(this.y), new int[]{this.r, this.s});
                        gradientDrawable.setBounds(0, 0, createBitmap.getWidth(), createBitmap.getHeight());
                        gradientDrawable.draw(canvas);
                    } else {
                        X0 = pm.X0(i3, false);
                        canvas.drawColor(this.r);
                    }
                }
                Paint paint = new Paint(2);
                paint.setColorFilter(new PorterDuffColorFilter(X0, PorterDuff.Mode.SRC_IN));
                paint.setAlpha((int) ((this.H / 100.0f) * 255.0f));
                canvas.drawBitmap(h1, 0.0f, 0.0f, paint);
                canvas.setBitmap(null);
                h1 = createBitmap;
            }
            if (this.h) {
                h1 = Utilities.e(h1);
            }
            return k4g.c(h1, this.w != 0 ? Bitmap.CompressFormat.PNG : Bitmap.CompressFormat.JPEG, new File(str));
        } catch (Throwable th) {
            qe4.g(th, true);
            return false;
        }
    }

    public final yue c(long j, d1d d1dVar, c1d c1dVar, int i, boolean z) {
        if (z) {
            LongSparseArray longSparseArray = this.h0;
            yue yueVar = (yue) longSparseArray.get(j);
            if (yueVar != null) {
                return yueVar;
            }
            int i2 = this.i0 + 1;
            this.i0 = i2;
            yue yueVar2 = new yue();
            g(yueVar2, d1dVar);
            yueVar2.b = this;
            yueVar2.a = i2;
            yueVar2.r = c1dVar;
            yueVar2.t = i;
            longSparseArray.put(i2, yueVar2);
            return yueVar2;
        }
        yue yueVar3 = (yue) this.g0.get(j);
        if (yueVar3 != null) {
            return yueVar3;
        }
        int i3 = this.j0 + 1;
        this.j0 = i3;
        yue yueVar4 = new yue();
        g(yueVar4, d1dVar);
        yueVar4.b = this;
        yueVar4.a = i3;
        yueVar4.r = c1dVar;
        yueVar4.t = i;
        this.e0.put(i3, yueVar4);
        this.f0.add(0, yueVar4);
        ave.J1(this);
        this.g0.put(j, yueVar4);
        return yueVar4;
    }

    public final yue d(c1d c1dVar, int i, int i2) {
        if (c1dVar == null) {
            return null;
        }
        return c(c1dVar.id, i2 < c1dVar.settings.size() ? c1dVar.settings.get(i2) : null, c1dVar, i, false);
    }

    @Override // ss7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = ws7.a2;
        if (i == i3 || i == ws7.b2) {
            String str = (String) objArr[0];
            c1d c1dVar = this.J;
            if (c1dVar == null || c1dVar.document == null) {
                return;
            }
            if (str.equals(this.k0)) {
                this.k0 = null;
                Utilities.e.b(new q8b(this, (File) objArr[1], (byte) 27));
                return;
            }
            if (str.equals(le4.t(null, this.J.document))) {
                s();
                if (i == i3) {
                    File file = new File(this.b);
                    c1d c1dVar2 = this.J;
                    zue j0 = ave.j0(file, c1dVar2.title, c1dVar2);
                    if (j0 == null || j0.c == null || new File(j0.c).exists()) {
                        r();
                        return;
                    }
                    this.r = j0.r;
                    this.s = j0.s;
                    this.w = j0.w;
                    this.x = j0.x;
                    this.y = j0.y;
                    this.h = j0.h;
                    this.H = j0.H;
                    this.l0 = j0.c;
                    dxd dxdVar = new dxd();
                    g8c g8cVar = new g8c();
                    g8cVar.slug = j0.e;
                    dxdVar.wallpaper = g8cVar;
                    ConnectionsManager.getInstance(j0.I).sendRequest(dxdVar, new boa(this, j0, (byte) 17));
                }
            }
        }
    }

    public final String h(yue yueVar, boolean z) {
        String l;
        if (yueVar == null) {
            yueVar = i(false);
        }
        if (yueVar == null) {
            String str = this.a;
            return (z ? of4.r(str, "_wp_o") : of4.r(str, "_wp")) + Utilities.b.nextInt() + ".jpg";
        }
        String str2 = this.a;
        if (z) {
            StringBuilder sb = new StringBuilder();
            sb.append(str2);
            sb.append("_");
            l = loa.l(sb, yueVar.a, "_wp_o");
        } else {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(str2);
            sb2.append("_");
            l = loa.l(sb2, yueVar.a, "_wp");
        }
        return l + Utilities.b.nextInt() + ".jpg";
    }

    public final yue i(boolean z) {
        yue yueVar;
        if (this.f0 == null || (yueVar = (yue) this.e0.get(this.c0)) == null) {
            return null;
        }
        if (!z) {
            return yueVar;
        }
        int i = this.j0 + 1;
        this.j0 = i;
        yue yueVar2 = new yue();
        yueVar2.c = yueVar.c;
        yueVar2.d = yueVar.d;
        yueVar2.e = yueVar.e;
        yueVar2.f = yueVar.f;
        yueVar2.g = yueVar.g;
        yueVar2.h = yueVar.h;
        yueVar2.i = yueVar.i;
        yueVar2.j = yueVar.j;
        yueVar2.k = yueVar.k;
        yueVar2.l = yueVar.l;
        yueVar2.m = yueVar.m;
        yueVar2.n = yueVar.n;
        yueVar2.o = yueVar.o;
        yueVar2.p = yueVar.p;
        yueVar2.q = yueVar.q;
        yueVar2.b = this;
        vue vueVar = this.m0;
        if (vueVar != null) {
            vue vueVar2 = new vue();
            vueVar2.a = "";
            vueVar2.b = "";
            vueVar2.c = "";
            vueVar2.c = vueVar.c;
            vueVar2.d = vueVar.d;
            vueVar2.e = vueVar.e;
            vueVar2.f = vueVar.f;
            vueVar2.g = vueVar.g;
            vueVar2.h = vueVar.h;
            vueVar2.i = vueVar.i;
            vueVar2.j = vueVar.j;
            vueVar2.k = vueVar.k;
            vueVar2.p = this;
            vueVar2.q = yueVar2;
            if (TextUtils.isEmpty(vueVar.a)) {
                vueVar2.a = "";
            } else {
                try {
                    File e = k4g.e(vueVar.a);
                    String h = vueVar2.p.h(vueVar2.q, false);
                    vueVar2.a = h;
                    k4g.a(e, k4g.e(h));
                } catch (Exception e2) {
                    vueVar2.a = "";
                    qe4.g(e2, true);
                }
            }
            if (TextUtils.isEmpty(vueVar.b)) {
                vueVar2.b = "";
            } else if (vueVar.b.equals(vueVar.a)) {
                vueVar2.b = vueVar2.a;
            } else {
                try {
                    File e3 = k4g.e(vueVar.b);
                    String h2 = vueVar2.p.h(vueVar2.q, true);
                    vueVar2.b = h2;
                    k4g.a(e3, k4g.e(h2));
                } catch (Exception e4) {
                    vueVar2.b = "";
                    qe4.g(e4, true);
                }
            }
            yueVar2.y = vueVar2;
        }
        this.d0 = this.c0;
        yueVar2.a = i;
        this.c0 = i;
        this.m0 = yueVar2.y;
        this.e0.put(i, yueVar2);
        this.f0.add(0, yueVar2);
        ave.J1(this);
        return yueVar2;
    }

    public final int j(int i) {
        yue yueVar = (yue) this.e0.get(i);
        if (yueVar != null) {
            return yueVar.c;
        }
        return 0;
    }

    public final String k() {
        if (this.J == null) {
            return this.a;
        }
        return "remote" + this.J.id;
    }

    public final String l() {
        if ("Blue".equals(this.a)) {
            return rf6.M0(2131743599, null);
        }
        if ("Dark Blue".equals(this.a)) {
            return rf6.M0(2131743596, null);
        }
        if ("Arctic Blue".equals(this.a)) {
            return rf6.M0(2131743600, null);
        }
        if ("Day".equals(this.a)) {
            return rf6.M0(2131743595, null);
        }
        if ("Night".equals(this.a)) {
            return rf6.M0(2131743588, null);
        }
        c1d c1dVar = this.J;
        return c1dVar != null ? c1dVar.title : this.a;
    }

    public final int m() {
        if (this.W && this.c0 == ave.n) {
            return -3155485;
        }
        return this.P;
    }

    public final int n() {
        if (this.W && this.c0 == ave.n) {
            return -983328;
        }
        return this.V;
    }

    public final boolean o() {
        int i = this.n0;
        if (i != -1) {
            return i == 1;
        }
        if ("Dark Blue".equals(this.a) || "Night".equals(this.a)) {
            this.n0 = 1;
        } else if ("Blue".equals(this.a) || "Arctic Blue".equals(this.a) || "Day".equals(this.a)) {
            this.n0 = 0;
        }
        if (this.n0 == -1) {
            ave.D(ave.T0(new File(this.b), null, new String[1]), this);
        }
        return this.n0 == 1;
    }

    public final void p(SharedPreferences sharedPreferences, yue yueVar, String str) {
        try {
            String string = sharedPreferences.getString(str, null);
            if (TextUtils.isEmpty(string)) {
                return;
            }
            JSONObject jSONObject = new JSONObject(string);
            vue vueVar = new vue();
            vueVar.a = jSONObject.getString("wall");
            vueVar.b = jSONObject.getString("owall");
            vueVar.d = jSONObject.getInt("pColor");
            vueVar.e = jSONObject.getInt("pGrColor");
            vueVar.f = jSONObject.optInt("pGrColor2");
            vueVar.g = jSONObject.optInt("pGrColor3");
            vueVar.h = jSONObject.getInt("pGrAngle");
            vueVar.c = jSONObject.getString("wallSlug");
            vueVar.i = jSONObject.getBoolean("wBlur");
            vueVar.j = jSONObject.getBoolean("wMotion");
            vueVar.k = (float) jSONObject.getDouble("pIntensity");
            vueVar.p = this;
            vueVar.q = yueVar;
            if (yueVar != null) {
                yueVar.y = vueVar;
            } else {
                this.m0 = vueVar;
            }
            if (jSONObject.has("wallId") && jSONObject.getLong("wallId") == 1000001) {
                vueVar.c = "d";
            }
        } catch (Throwable th) {
            qe4.g(th, true);
        }
    }

    public final void q(SharedPreferences sharedPreferences) {
        ArrayList arrayList = this.f0;
        if (arrayList == null || arrayList.isEmpty()) {
            p(sharedPreferences, null, c50.k(new StringBuilder(), this.a, "_owp"));
            return;
        }
        int size = this.f0.size();
        for (int i = 0; i < size; i++) {
            yue yueVar = (yue) this.f0.get(i);
            StringBuilder sb = new StringBuilder();
            sb.append(this.a);
            sb.append("_");
            p(sharedPreferences, yueVar, loa.l(sb, yueVar.a, "_owp"));
        }
    }

    public final void r() {
        this.K = true;
        this.X = false;
        ave.x1(true, false);
        if (this == ave.I && ave.M == null) {
            ave.K1(this, this == ave.J, -1, null);
        }
    }

    public final void s() {
        ws7.f(this.I).n(this, ws7.a2);
        ws7.f(this.I).n(this, ws7.b2);
    }

    public final void t(int[] iArr, int[] iArr2, int[] iArr3, int[] iArr4, int[] iArr5, int[] iArr6, int[] iArr7, int[] iArr8, String[] strArr, int[] iArr9, int[] iArr10) {
        this.a0 = iArr.length;
        this.f0 = new ArrayList();
        this.e0 = new SparseArray();
        this.g0 = new LongSparseArray();
        for (int i = 0; i < iArr.length; i++) {
            yue yueVar = new yue();
            yueVar.a = iArr8[i];
            if (ave.k1(yueVar)) {
                yueVar.z = true;
            }
            yueVar.c = iArr[i];
            yueVar.b = this;
            yueVar.e = iArr2[i];
            yueVar.f = iArr3[i];
            long j = iArr4[i];
            yueVar.j = j;
            boolean z = this.W;
            if (z && yueVar.a == ave.n) {
                yueVar.j = 4294967296L;
            } else {
                yueVar.j = j;
            }
            if (z && yueVar.a == ave.n) {
                yueVar.k = 4294967296L;
            } else {
                yueVar.k = iArr5[i];
            }
            if (iArr6 != null) {
                if (z && yueVar.a == ave.n) {
                    yueVar.l = 4294967296L;
                } else {
                    yueVar.l = iArr6[i];
                }
            }
            if (iArr7 != null) {
                if (z && yueVar.a == ave.n) {
                    yueVar.m = 4294967296L;
                } else {
                    yueVar.m = iArr7[i];
                }
            }
            yueVar.p = iArr10[i] / 100.0f;
            yueVar.n = iArr9[i];
            yueVar.o = strArr[i];
            if ((ave.k1(yueVar) && this.a.equals("Dark Blue")) || this.a.equals("Night")) {
                yueVar.e = -14316059;
                yueVar.f = -12422433;
                yueVar.g = -8304937;
                yueVar.h = -6340950;
                if (this.a.equals("Night")) {
                    yueVar.p = -0.57f;
                    yueVar.j = -9666650L;
                    yueVar.k = -13749173L;
                    yueVar.l = -8883033L;
                    yueVar.m = -13421992L;
                }
            }
            this.e0.put(yueVar.a, yueVar);
            this.f0.add(yueVar);
        }
        this.b0 = ((yue) this.e0.get(0)).c;
    }

    public final void u(int i) {
        this.c0 = i;
        yue i2 = i(false);
        if (i2 != null) {
            this.m0 = i2.y;
        }
    }

    public final void v(vue vueVar) {
        if (this.m0 != vueVar) {
            yue i = i(false);
            vue vueVar2 = this.m0;
            if (vueVar2 != null) {
                vueVar2.a();
            }
            if (vueVar != null) {
                vueVar.q = i;
                vueVar.p = this;
                vueVar.c();
            }
            this.m0 = vueVar;
            if (i != null) {
                i.y = vueVar;
            }
        }
    }

    public zue() {
        this.y = 45;
        this.K = true;
        this.Y = true;
        this.d0 = -1;
        this.h0 = new LongSparseArray();
        this.i0 = 0;
        this.j0 = 100;
        this.n0 = -1;
    }
}
