// default package

import android.app.Dialog;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import android.util.Pair;
import android.view.View;
import android.view.ViewGroup;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStreamReader;
import java.net.URI;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.Executor;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.zip.Inflater;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.c;
import org.telegram.ui.Dictation.DictationAsr;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class zia implements d79, bx7, fpb, jl9, me9, e79 {
    public static zia f;
    public static final String[] h = {"Connection", "Upgrade"};
    public static final String[] n = {"Upgrade", "websocket"};
    public static final String[] r = {"Sec-WebSocket-Version", "13"};
    public final /* synthetic */ byte a;
    public Object b;
    public Object c;
    public Object d;
    public Object e;

    public zia(File file) {
        this.a = (byte) 9;
        HashMap hashMap = new HashMap();
        ArrayList arrayList = new ArrayList();
        this.c = arrayList;
        HashMap hashMap2 = new HashMap();
        this.d = hashMap2;
        long[] jArr = new long[1];
        this.e = jArr;
        this.b = file;
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream(file)));
        hashMap.putAll(K(bufferedReader));
        hq6 hq6Var = (hq6) hashMap.get("content-type");
        String str = hq6Var == null ? null : (String) hq6Var.b.get("boundary");
        if (str != null) {
            int length = str.length() + 2;
            gq6 gq6Var = null;
            while (true) {
                String readLine = bufferedReader.readLine();
                if (readLine == null) {
                    break;
                }
                jArr[0] = jArr[0] + readLine.getBytes().length + 2;
                if (readLine.length() == length && readLine.substring(2).equals(str)) {
                    if (gq6Var != null) {
                        gq6Var.d = (jArr[0] - length) - 2;
                        arrayList.add(gq6Var);
                        hq6 hq6Var2 = (hq6) gq6Var.a.get("content-location");
                        hashMap2.put(hq6Var2 == null ? null : hq6Var2.a, gq6Var);
                    }
                    gq6Var = new gq6();
                    gq6Var.b = (File) this.b;
                    gq6Var.a.putAll(K(bufferedReader));
                    gq6Var.c = jArr[0];
                }
            }
            if (gq6Var != null && gq6Var.c != 0 && gq6Var.d != 0) {
                arrayList.add(gq6Var);
                hq6 hq6Var3 = (hq6) gq6Var.a.get("content-location");
                hashMap2.put(hq6Var3 != null ? hq6Var3.a : null, gq6Var);
            }
        }
        bufferedReader.close();
    }

    public static boolean D() {
        return mk7.g1().getBoolean("voice_field_save_text", true);
    }

    public static void M(long j, HashMap hashMap) {
        ArrayList arrayList = new ArrayList();
        for (Map.Entry entry : hashMap.entrySet()) {
            if (((Long) entry.getValue()).longValue() <= j) {
                arrayList.add(entry.getKey());
            }
        }
        for (int i = 0; i < arrayList.size(); i++) {
            hashMap.remove(arrayList.get(i));
        }
    }

    public static void e(String str, String str2, HashMap hashMap) {
        hq6 hq6Var = new hq6();
        String[] split = str2.split(";(?=(?:[^\"]*\"[^\"]*\")*[^\"]*$)");
        for (int i = 0; i < split.length; i++) {
            String trim = split[i].trim();
            if (!trim.isEmpty()) {
                int indexOf = trim.indexOf(61);
                if (i == 0 || indexOf < 0) {
                    hq6Var.a = trim;
                } else {
                    String trim2 = trim.substring(0, indexOf).trim();
                    String trim3 = trim.substring(indexOf + 1).trim();
                    if (trim3.length() >= 2 && trim3.charAt(0) == '\"' && trim3.charAt(trim3.length() - 1) == '\"') {
                        trim3 = eu2.n(1, 1, trim3);
                    }
                    hq6Var.b.put(trim2, trim3);
                }
            }
        }
        hashMap.put(str.trim().toLowerCase(), hq6Var);
    }

    public static synchronized zia r() {
        zia ziaVar;
        synchronized (zia.class) {
            ziaVar = f;
            if (ziaVar == null) {
                ziaVar = new zia((byte) 0);
                f = ziaVar;
            }
        }
        return ziaVar;
    }

    public final boolean A() {
        yv1 yv1Var = ((sof) this.e).b.a.H3;
        if (yv1Var == null) {
            return false;
        }
        if (yv1Var.p9 != null) {
            return true;
        }
        Dialog visibleDialog = yv1Var.getVisibleDialog();
        return visibleDialog != null && visibleDialog.isShowing();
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
                ((pre) this.e).b(false);
            }
            f6 = bf9Var2.b + k2.w + (k2.z / 2.0f);
            f4 = bf9Var2.c + k2.x;
            i = k2.A;
        } else {
            if (!(U6 instanceof pm1) || (k = (bf9Var = ((pm1) U6).d0).k(af9Var)) == null) {
                f2 = 0.0f;
                f3 = 0.0f;
                yv1Var.Hb(U6, (dc7) this.c, (ne9) this.d, view, f2, f3, af9Var, false, (af9Var == null && af9Var.a) ? true : z, z2, false);
                ((pre) this.e).b(false);
            }
            f6 = bf9Var.b + k.w + (k.z / 2.0f);
            f4 = bf9Var.c + k.x;
            i = k.A;
        }
        f5 = f4 + (i / 2.0f);
        f3 = f5;
        f2 = f6;
        yv1Var.Hb(U6, (dc7) this.c, (ne9) this.d, view, f2, f3, af9Var, false, (af9Var == null && af9Var.a) ? true : z, z2, false);
        ((pre) this.e).b(false);
    }

    public final boolean C() {
        return ((ArrayList) this.d).isEmpty();
    }

    public final void E(float f2) {
        ChatActivityEnterView chatActivityEnterView = ((sof) this.e).b.a;
        if (Math.abs(chatActivityEnterView.h6 - f2) >= 0.002f) {
            chatActivityEnterView.h6 = f2;
            if (chatActivityEnterView.G2 == null || Float.isNaN(f2)) {
                return;
            }
            chatActivityEnterView.G2.setAlpha(chatActivityEnterView.j6 * chatActivityEnterView.h6);
        }
    }

    public final void F(float f2, float f3) {
        iof iofVar;
        int[] iArr = (int[]) this.c;
        int[] iArr2 = (int[]) this.b;
        sof sofVar = (sof) this.e;
        c cVar = sofVar.b;
        iof iofVar2 = sofVar.R;
        boolean z = (iofVar2 == null || iofVar2.T) ? false : true;
        if (Float.isNaN(f2) || (iofVar = sofVar.R) == null || (sofVar.c == 0 && !z)) {
            cVar.g(Float.NaN, 0.0f);
            return;
        }
        iofVar.getLocationInWindow(iArr2);
        ((ViewGroup) this.d).getLocationInWindow(iArr);
        cVar.g((f2 + iArr2[1]) - iArr[1], f3);
    }

    public final void G(float f2) {
        sof sofVar = (sof) this.e;
        l7 l7Var = sofVar.e0;
        if (l7Var == null || Math.abs(l7Var.getAlpha() - f2) <= 0.002f) {
            return;
        }
        sofVar.e0.setAlpha(f2);
    }

    public final void H(float f2, float f3, float f4, float f5) {
        sof sofVar = (sof) this.e;
        int[] iArr = sofVar.l0;
        int[] iArr2 = sofVar.k0;
        l7 l7Var = sofVar.e0;
        if (l7Var == null || sofVar.R == null) {
            return;
        }
        int max = Math.max(1, Math.round(f4 - f2));
        int max2 = Math.max(1, Math.round(f5 - f3));
        ViewGroup.LayoutParams layoutParams = l7Var.getLayoutParams();
        if (layoutParams != null && (layoutParams.width != max || layoutParams.height != max2)) {
            layoutParams.width = max;
            layoutParams.height = max2;
            l7Var.setLayoutParams(layoutParams);
        }
        Rect clipBounds = l7Var.getClipBounds();
        if (clipBounds == null || clipBounds.width() != max || clipBounds.height() != max2 || clipBounds.left != 0 || clipBounds.top != 0) {
            l7Var.setClipBounds(new Rect(0, 0, max, max2));
        }
        sofVar.R.getLocationInWindow(iArr2);
        l7Var.getLocationInWindow(iArr);
        float translationX = iArr[0] - l7Var.getTranslationX();
        float translationY = iArr[1] - l7Var.getTranslationY();
        l7Var.setTranslationX((iArr2[0] + f2) - translationX);
        l7Var.setTranslationY((iArr2[1] + f3) - translationY);
    }

    public final ys3 I(String str) {
        if (str == null) {
            i3g.j("input must not be null");
            return null;
        }
        ct3 ct3Var = new ct3((ArrayList) this.b, (mw5) this.d, (ArrayList) this.c);
        int i = 0;
        while (true) {
            int length = str.length();
            int i2 = i;
            while (true) {
                if (i2 >= length) {
                    i2 = -1;
                    break;
                }
                char charAt = str.charAt(i2);
                if (charAt == '\n' || charAt == '\r') {
                    break;
                }
                i2++;
            }
            if (i2 == -1) {
                break;
            }
            ct3Var.i(str.substring(i, i2));
            i = i2 + 1;
            if (i < str.length() && str.charAt(i2) == '\r' && str.charAt(i) == '\n') {
                i = i2 + 2;
            }
        }
        if (str.length() > 0 && (i == 0 || i < str.length())) {
            ct3Var.i(str.substring(i));
        }
        ct3Var.f(ct3Var.n);
        lw5 h2 = ct3Var.j.h(new ey3((Object) ct3Var.k, (Object) ct3Var.m, (byte) 12));
        Iterator it = ct3Var.o.iterator();
        while (it.hasNext()) {
            ((x1) it.next()).g(h2);
        }
        ys3 ys3Var = (ys3) ct3Var.l.b;
        Iterator it2 = ((ArrayList) this.e).iterator();
        if (it2.hasNext()) {
            throw zt6.l(it2);
        }
        return ys3Var;
    }

    @Override // me9
    public final boolean J() {
        return true;
    }

    public final HashMap K(BufferedReader bufferedReader) {
        String str;
        StringBuilder sb;
        HashMap hashMap = new HashMap();
        loop0: while (true) {
            str = null;
            sb = null;
            while (true) {
                String readLine = bufferedReader.readLine();
                if (readLine == null) {
                    break loop0;
                }
                long[] jArr = (long[]) this.e;
                jArr[0] = jArr[0] + readLine.getBytes().length + 2;
                String trim = readLine.trim();
                if (trim.isEmpty()) {
                    break loop0;
                }
                if (str == null || sb == null) {
                    int indexOf = trim.indexOf(58);
                    if (indexOf >= 0) {
                        String trim2 = trim.substring(0, indexOf).trim();
                        String trim3 = trim.substring(indexOf + 1).trim();
                        if (trim3.endsWith(";")) {
                            sb = sh4.s(trim3);
                            str = trim2;
                        } else {
                            e(trim2, trim3, hashMap);
                        }
                    }
                } else {
                    sb.append(trim);
                    if (!trim.endsWith(";")) {
                        break;
                    }
                }
            }
            e(str, sb.toString(), hashMap);
        }
        if (str != null && sb != null) {
            e(str, sb.toString(), hashMap);
        }
        return hashMap;
    }

    @Override // me9
    public final boolean L() {
        return false;
    }

    public final wi0 N(List list) {
        wi0 wi0Var;
        HashMap hashMap = (HashMap) this.d;
        ArrayList f2 = f(list);
        if (f2.size() < 2) {
            return (wi0) gth.b(f2, null);
        }
        Collections.sort(f2, new ua((byte) 8));
        ArrayList arrayList = new ArrayList();
        int i = 0;
        int i2 = ((wi0) f2.get(0)).c;
        int i3 = 0;
        while (true) {
            if (i3 >= f2.size()) {
                break;
            }
            wi0 wi0Var2 = (wi0) f2.get(i3);
            if (i2 == wi0Var2.c) {
                arrayList.add(new Pair(wi0Var2.b, Integer.valueOf(wi0Var2.d)));
                i3++;
            } else if (arrayList.size() == 1) {
                return (wi0) f2.get(0);
            }
        }
        wi0 wi0Var3 = (wi0) hashMap.get(arrayList);
        if (wi0Var3 != null) {
            return wi0Var3;
        }
        List subList = f2.subList(0, arrayList.size());
        int i4 = 0;
        for (int i5 = 0; i5 < subList.size(); i5++) {
            i4 += ((wi0) subList.get(i5)).d;
        }
        int nextInt = ((Random) this.e).nextInt(i4);
        int i6 = 0;
        while (true) {
            if (i >= subList.size()) {
                wi0Var = (wi0) gth.c(subList);
                break;
            }
            wi0Var = (wi0) subList.get(i);
            i6 += wi0Var.d;
            if (nextInt < i6) {
                break;
            }
            i++;
        }
        hashMap.put(arrayList, wi0Var);
        return wi0Var;
    }

    @Override // bx7
    public final void a() {
        lr7 lr7Var = (lr7) this.d;
        if (((ax7) this.c) == null) {
            return;
        }
        zia ziaVar = (zia) this.e;
        if (ziaVar != null) {
            ziaVar.a();
            this.e = null;
        }
        int i = lr7Var.b;
        for (int i2 = 0; i2 < i; i2++) {
            ex7 ex7Var = (ex7) this.b;
            ax7 ax7Var = (ax7) this.c;
            if (i2 < 0 || i2 >= lr7Var.b) {
                ej6.h(lr7Var.b - 1, mob.m(i2, "Index ", " must be in 0.."));
                return;
            }
            ex7Var.n(ax7Var, lr7Var.a[i2]);
        }
        lr7Var.b = 0;
        this.b = null;
        this.c = null;
    }

    public final zia b(int i) {
        if (((ax7) this.c) == null) {
            return this;
        }
        lr7 lr7Var = (lr7) this.d;
        int i2 = lr7Var.b + 1;
        int[] iArr = lr7Var.a;
        if (iArr.length < i2) {
            iArr = Arrays.copyOf(iArr, Math.max(i2, (iArr.length * 3) / 2));
            lr7Var.a = iArr;
        }
        int i3 = lr7Var.b;
        iArr[i3] = i;
        lr7Var.b = i3 + 1;
        ((ex7) this.b).a((ax7) this.c, i);
        return this;
    }

    @Override // jl9
    public final void c() {
        nm.i3(new fl9((e) this.b, (Context) this.c, (ule) this.d, (po9) this.e, (byte) 2), 200L);
    }

    public final zia d(int i) {
        if (((ax7) this.c) == null) {
            return this;
        }
        zia ziaVar = (zia) this.e;
        if (ziaVar == null) {
            ziaVar = new zia(ex7.e(), (ax7) this.c);
            this.e = ziaVar;
        }
        ziaVar.b(i);
        return this;
    }

    public final ArrayList f(List list) {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        HashMap hashMap = (HashMap) this.b;
        M(elapsedRealtime, hashMap);
        HashMap hashMap2 = (HashMap) this.c;
        M(elapsedRealtime, hashMap2);
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < list.size(); i++) {
            wi0 wi0Var = (wi0) list.get(i);
            if (!hashMap.containsKey(wi0Var.b) && !hashMap2.containsKey(Integer.valueOf(wi0Var.c))) {
                arrayList.add(wi0Var);
            }
        }
        return arrayList;
    }

    public final u50 g() {
        h77 h77Var;
        if (!((dqe) this.d).p() && (h77Var = (h77) this.e) != null) {
            wyh.f(((dqe) this.d).b(h77Var.a) != -1);
        }
        return new u50(this);
    }

    @Override // e79
    public final Object get() {
        switch (this.a) {
            case 6:
                return new bo4((en4) ((zd3) this.b).b, (cla) ((d79) this.c).get(), (jz2) ((zd3) this.d).b, (ala) ((d79) this.e).get());
            default:
                return new zzf((Executor) ((e79) this.b).get(), (a2a) ((e79) this.c).get(), (cl2) ((cc7) this.d).get(), (a2a) ((e79) this.e).get(), false, (byte) 22);
        }
    }

    public final void h(String str, String[] strArr) {
        HashMap hashMap = new HashMap();
        for (String str2 : strArr) {
            hashMap.put(str2, "");
        }
        boolean[] zArr = new boolean[1];
        for (String str3 : str.split(";")) {
            z(str3, hashMap, zArr, 100);
            if (zArr[0]) {
                return;
            }
        }
    }

    public final boolean i() {
        ChatActivityEnterView chatActivityEnterView = ((sof) this.e).b.a;
        return (chatActivityEnterView.S || gj3.B(chatActivityEnterView.I3)) ? false : true;
    }

    @Override // jl9
    public final void j() {
        nm.i3(new n99((e) this.b, (po9) this.e, (byte) 22), 200L);
    }

    @Override // jl9
    public final void k() {
        e eVar = (e) this.b;
        eVar.showDialog(new dv8(eVar, 3, true));
    }

    @Override // fpb
    public final void k0(byte[] bArr, int i, int i2, epb epbVar, ov2 ov2Var) {
        k63 k63Var;
        int i3;
        int i4;
        int i5;
        int D;
        jh8 jh8Var = (jh8) this.d;
        int[] iArr = jh8Var.b;
        r88 r88Var = jh8Var.a;
        r88 r88Var2 = (r88) this.c;
        r88 r88Var3 = (r88) this.b;
        r88Var3.L(i + i2, bArr);
        r88Var3.N(i);
        Inflater inflater = (Inflater) this.e;
        if (inflater == null) {
            inflater = new Inflater();
            this.e = inflater;
        }
        if (lbf.V(r88Var3, r88Var2, inflater)) {
            r88Var3.L(r88Var2.c, r88Var2.a);
        }
        int i6 = 0;
        jh8Var.d = 0;
        jh8Var.e = 0;
        jh8Var.f = 0;
        jh8Var.g = 0;
        jh8Var.h = 0;
        jh8Var.i = 0;
        r88Var.K(0);
        jh8Var.c = false;
        ArrayList arrayList = new ArrayList();
        while (r88Var3.a() >= 3) {
            int i7 = r88Var3.c;
            int A = r88Var3.A();
            int H = r88Var3.H();
            int i8 = r88Var3.b + H;
            if (i8 > i7) {
                r88Var3.N(i7);
                i3 = i6;
                k63Var = null;
            } else {
                char c = 128;
                if (A != 128) {
                    switch (A) {
                        case 20:
                            if (H % 5 == 2) {
                                r88Var3.O(2);
                                Arrays.fill(iArr, i6);
                                int i9 = H / 5;
                                int i10 = i6;
                                while (i10 < i9) {
                                    int A2 = r88Var3.A();
                                    char c2 = c;
                                    double A3 = r88Var3.A();
                                    double A4 = r88Var3.A() - 128;
                                    double A5 = r88Var3.A() - 128;
                                    iArr[A2] = (r88Var3.A() << 24) | (lbf.j((int) ((1.402d * A4) + A3), 0, ex7.d4) << 16) | (lbf.j((int) ((A3 - (0.34414d * A5)) - (A4 * 0.71414d)), 0, ex7.d4) << 8) | lbf.j((int) ((A5 * 1.772d) + A3), 0, ex7.d4);
                                    i10++;
                                    c = c2;
                                    jh8Var = jh8Var;
                                }
                                jh8Var.c = true;
                                break;
                            }
                            break;
                        case 21:
                            if (H >= 4) {
                                r88Var3.O(3);
                                int i11 = H - 4;
                                if (((r88Var3.A() & 128) != 0 ? 1 : i6) != 0) {
                                    if (i11 >= 7 && (D = r88Var3.D()) >= 4) {
                                        jh8Var.h = r88Var3.H();
                                        jh8Var.i = r88Var3.H();
                                        r88Var.K(D - 4);
                                        i11 = H - 11;
                                    }
                                }
                                int i12 = r88Var.b;
                                int i13 = r88Var.c;
                                if (i12 < i13 && i11 > 0) {
                                    int min = Math.min(i11, i13 - i12);
                                    r88Var3.k(i12, min, r88Var.a);
                                    r88Var.N(i12 + min);
                                    break;
                                }
                            }
                            break;
                        case 22:
                            if (H >= 19) {
                                jh8Var.d = r88Var3.H();
                                jh8Var.e = r88Var3.H();
                                r88Var3.O(11);
                                jh8Var.f = r88Var3.H();
                                jh8Var.g = r88Var3.H();
                                break;
                            }
                            break;
                    }
                    k63Var = null;
                    i3 = 0;
                } else {
                    if (jh8Var.d == 0 || jh8Var.e == 0 || jh8Var.h == 0 || jh8Var.i == 0 || (i4 = r88Var.c) == 0 || r88Var.b != i4 || !jh8Var.c) {
                        k63Var = null;
                    } else {
                        r88Var.N(0);
                        int i14 = jh8Var.h * jh8Var.i;
                        int[] iArr2 = new int[i14];
                        int i15 = 0;
                        while (i15 < i14) {
                            int A6 = r88Var.A();
                            if (A6 != 0) {
                                i5 = i15 + 1;
                                iArr2[i15] = iArr[A6];
                            } else {
                                int A7 = r88Var.A();
                                if (A7 != 0) {
                                    i5 = ((A7 & 64) == 0 ? A7 & 63 : ((A7 & 63) << 8) | r88Var.A()) + i15;
                                    Arrays.fill(iArr2, i15, i5, (A7 & 128) == 0 ? iArr[0] : iArr[r88Var.A()]);
                                }
                            }
                            i15 = i5;
                        }
                        Bitmap createBitmap = Bitmap.createBitmap(iArr2, jh8Var.h, jh8Var.i, Bitmap.Config.ARGB_8888);
                        float f2 = jh8Var.f;
                        float f3 = jh8Var.d;
                        float f4 = f2 / f3;
                        float f5 = jh8Var.g;
                        float f6 = jh8Var.e;
                        k63Var = new k63(null, null, null, createBitmap, f5 / f6, 0, 0, f4, 0, TLObject.FLAG_31, -3.4028235E38f, jh8Var.h / f3, jh8Var.i / f6, false, -16777216, TLObject.FLAG_31, 0.0f, 0);
                    }
                    i3 = 0;
                    jh8Var.d = 0;
                    jh8Var.e = 0;
                    jh8Var.f = 0;
                    jh8Var.g = 0;
                    jh8Var.h = 0;
                    jh8Var.i = 0;
                    r88Var.K(0);
                    jh8Var.c = false;
                }
                r88Var3.N(i8);
            }
            if (k63Var != null) {
                arrayList.add(k63Var);
            }
            i6 = i3;
        }
        ov2Var.accept(new n63(-9223372036854775807L, -9223372036854775807L, arrayList));
    }

    public final in0 l(iof iofVar) {
        in0 in0Var;
        an0 an0Var;
        ChatActivityEnterView chatActivityEnterView = ((sof) this.e).b.a;
        float f2 = ChatActivityEnterView.s9;
        ub2 I0 = chatActivityEnterView.I0();
        kn0 kn0Var = chatActivityEnterView.N1;
        if (kn0Var == null || I0 == null || (in0Var = I0.r) == null || (an0Var = in0Var.w) == null) {
            return null;
        }
        return kn0Var.c(iofVar, an0Var, false);
    }

    public final void m(Canvas canvas, int i) {
        ArrayList arrayList = (ArrayList) this.d;
        canvas.clipRect(0, 0, i, nm.M(14.66f));
        RectF rectF = nm.P;
        float f2 = i;
        rectF.set(0.0f, 0.0f, f2, nm.M(14.66f));
        canvas.saveLayerAlpha(rectF, ex7.d4, 31);
        if (fj6.a0) {
            canvas.translate(f2, 0.0f);
        }
        int M = i - nm.M(25.0f);
        int i2 = 0;
        while (i2 < arrayList.size()) {
            zi3 zi3Var = (zi3) arrayList.get(i2);
            M = nu8.C(4.0f, zi3Var.g, M);
            if (M < 0) {
                break;
            }
            if (fj6.a0) {
                canvas.translate(-zi3Var.g, 0.0f);
                zi3Var.a(canvas);
                canvas.translate(-nm.M(4.0f), 0.0f);
            } else {
                zi3Var.a(canvas);
                canvas.translate(nm.M(4.0f) + zi3Var.g, 0.0f);
            }
            i2++;
        }
        if (i2 < arrayList.size()) {
            int size = arrayList.size() - i2;
            zi3 zi3Var2 = (zi3) this.e;
            if (zi3Var2 == null || zi3Var2.a != size) {
                yi3 yi3Var = (yi3) this.b;
                zi3 zi3Var3 = new zi3();
                zi3Var3.a = size;
                mie mieVar = new mie(mob.j(size, "+"), 10.0f, nm.o());
                mieVar.q(yi3Var);
                zi3Var3.c = mieVar;
                int M2 = nm.M(9.32f);
                mie mieVar2 = zi3Var3.c;
                zi3Var3.g = M2 + ((int) mieVar2.c);
                mieVar2.h();
                int i3 = yle.h8;
                zi3Var3.f = i3;
                zi3Var3.e = true;
                zi3Var3.d = yle.v0(null, i3, false);
                this.e = zi3Var3;
                zi3Var2 = zi3Var3;
            }
            if (fj6.a0) {
                canvas.translate(-zi3Var2.g, 0.0f);
                ((zi3) this.e).a(canvas);
                canvas.translate(-nm.M(4.0f), 0.0f);
            } else {
                zi3Var2.a(canvas);
                canvas.translate(nm.M(4.0f) + ((zi3) this.e).g, 0.0f);
            }
        }
        canvas.restore();
    }

    @Override // fpb
    public final int m0() {
        return 2;
    }

    public final String n(String str) {
        ArrayList arrayList = (ArrayList) this.c;
        try {
            String quote = Pattern.quote(str);
            Locale locale = Locale.US;
            Matcher matcher = Pattern.compile("(?x)(?:function\\s+" + quote + "|[{;,]\\s*" + quote + "\\s*=\\s*function|var\\s+" + quote + "\\s*=\\s*function)\\s*\\(([^)]*)\\)\\s*\\{([^}]+)\\}").matcher((String) this.b);
            if (matcher.find()) {
                String group = matcher.group();
                if (!arrayList.contains(group)) {
                    arrayList.add(group + ";");
                }
                h(matcher.group(2), matcher.group(1).split(","));
            }
        } catch (Exception e) {
            arrayList.clear();
            ug4.g(e, true);
        }
        return TextUtils.join("", arrayList);
    }

    @Override // me9
    public final boolean n0() {
        return false;
    }

    public final float o() {
        l7 l7Var = ((sof) this.e).e0;
        if (l7Var == null) {
            return -1.0f;
        }
        if (l7Var.getLayout() != null) {
            return l7Var.getLayout().getHeight();
        }
        return 0.0f;
    }

    public final boolean p(RectF rectF, boolean z) {
        char c;
        int[] iArr = (int[]) this.c;
        int[] iArr2 = (int[]) this.b;
        sof sofVar = (sof) this.e;
        if (sofVar.R != null) {
            ChatActivityEnterView chatActivityEnterView = sofVar.b.a;
            uwa uwaVar = chatActivityEnterView.e2;
            RectF rectF2 = chatActivityEnterView.J4;
            if (uwaVar != null && chatActivityEnterView.getWidth() > 0) {
                int[] iArr3 = new int[2];
                int[] iArr4 = new int[2];
                chatActivityEnterView.getLocationInWindow(iArr3);
                uwaVar.getLocationInWindow(iArr4);
                float f2 = iArr3[0] - iArr4[0];
                float f3 = iArr3[1] - iArr4[1];
                if (z) {
                    rectF.set(f2 + 0.0f, 0.0f, (f2 + chatActivityEnterView.getWidth()) - 0.0f, f3);
                    if (rectF.width() > nm.M(80.0f)) {
                        c = 0;
                    }
                } else {
                    c = 0;
                    float width = (chatActivityEnterView.getWidth() + f2) - nm.M(64.0f);
                    if (chatActivityEnterView.G2 != null && !rectF2.isEmpty() && chatActivityEnterView.G2.getVisibility() == 0) {
                        chatActivityEnterView.G2.getLocationInWindow(new int[2]);
                        width = ((r6[0] - iArr4[0]) + rectF2.left) - nm.M(8.0f);
                    }
                    rectF.set(f2, 0.0f, width, f3);
                    if (rectF.width() <= nm.M(80.0f)) {
                        return false;
                    }
                }
                sofVar.R.getLocationInWindow(iArr2);
                ((ViewGroup) this.d).getLocationInWindow(iArr);
                rectF.offset(iArr[c] - iArr2[c], iArr[1] - iArr2[1]);
                return true;
            }
        }
        return false;
    }

    @Override // fpb
    public final /* synthetic */ vob q(int i, int i2, byte[] bArr) {
        return mob.e(this, bArr, i2);
    }

    public final float s() {
        yv1 yv1Var = ((sof) this.e).b.a.H3;
        if (yv1Var == null) {
            return 0.0f;
        }
        if (yv1Var.a9 != null) {
            return yv1Var.k9 * 0.2f;
        }
        return yv1Var.g9 * (yv1Var.i9 != null ? yv1Var.j9 : 1.0f);
    }

    public final float t() {
        vy1 vy1Var = ((sof) this.e).b.a.I0;
        return vy1Var != null ? vy1Var.getTextSize() : nm.M(18.0f);
    }

    public final String toString() {
        switch (this.a) {
            case 8:
                return ((be3) this.e).toString();
            default:
                return super.toString();
        }
    }

    public final boolean u(Context context) {
        if (((Boolean) this.d) == null) {
            this.d = Boolean.valueOf(context.checkCallingOrSelfPermission("android.permission.ACCESS_NETWORK_STATE") == 0);
        }
        if (!((Boolean) this.c).booleanValue() && Log.isLoggable("FirebaseMessaging", 3)) {
            Log.d("FirebaseMessaging", "Missing Permission: android.permission.ACCESS_NETWORK_STATE this should normally be included by the manifest merger, but may needed to be manually added to your manifest");
        }
        return ((Boolean) this.d).booleanValue();
    }

    public final boolean v() {
        yv1 yv1Var = ((sof) this.e).b.a.H3;
        return yv1Var == null || !yv1Var.C();
    }

    public final boolean w() {
        return DictationAsr.a0() && DictationAsr.c0().length > 0;
    }

    public final boolean x(Context context) {
        Boolean bool = (Boolean) this.c;
        if (bool == null) {
            bool = Boolean.valueOf(context.checkCallingOrSelfPermission("android.permission.WAKE_LOCK") == 0);
            this.c = bool;
        }
        if (!bool.booleanValue() && Log.isLoggable("FirebaseMessaging", 3)) {
            Log.d("FirebaseMessaging", "Missing Permission: android.permission.WAKE_LOCK this should normally be included by the manifest merger, but may needed to be manually added to your manifest");
        }
        return ((Boolean) this.c).booleanValue();
    }

    public final void y(int i, String str, HashMap hashMap) {
        String trim = str.trim();
        if (TextUtils.isEmpty(trim)) {
            return;
        }
        if (trim.charAt(0) == '(') {
            Matcher matcher = vzf.D0.matcher(trim);
            int i2 = 0;
            while (true) {
                if (!matcher.find()) {
                    break;
                }
                if (matcher.group(0).indexOf(48) == 40) {
                    i2++;
                } else {
                    i2--;
                    if (i2 == 0) {
                        y(i, trim.substring(1, matcher.start()), hashMap);
                        trim = trim.substring(matcher.end()).trim();
                        if (TextUtils.isEmpty(trim)) {
                            return;
                        }
                    }
                }
            }
            if (i2 != 0) {
                throw new Exception(h50.i("Premature end of parens in ", trim));
            }
        }
        int i3 = 0;
        while (true) {
            String[] strArr = (String[]) this.e;
            if (i3 < strArr.length) {
                String str2 = strArr[i3];
                Locale locale = Locale.US;
                Matcher matcher2 = Pattern.compile("(?x)([a-zA-Z_$][a-zA-Z_$0-9]*)(?:\\[([^\\]]+?)\\])?\\s*" + Pattern.quote(str2) + "(.*)$").matcher(trim);
                if (matcher2.find()) {
                    y(i - 1, matcher2.group(3), hashMap);
                    String group = matcher2.group(2);
                    if (TextUtils.isEmpty(group)) {
                        hashMap.put(matcher2.group(1), "");
                        return;
                    } else {
                        y(i, group, hashMap);
                        return;
                    }
                }
                i3++;
            } else {
                try {
                    Integer.parseInt(trim);
                    return;
                } catch (Exception unused) {
                    Locale locale2 = Locale.US;
                    if (Pattern.compile("(?!if|return|true|false)([a-zA-Z_$][a-zA-Z_$0-9]*)$").matcher(trim).find()) {
                        return;
                    }
                    if (trim.charAt(0) == '\"' && trim.charAt(trim.length() - 1) == '\"') {
                        return;
                    }
                    try {
                        j0i.c(trim).toString();
                        return;
                    } catch (Exception unused2) {
                        Locale locale3 = Locale.US;
                        Matcher matcher3 = Pattern.compile("([a-zA-Z_$][a-zA-Z_$0-9]*)\\[(.+)\\]$").matcher(trim);
                        if (matcher3.find()) {
                            matcher3.group(1);
                            y(i - 1, matcher3.group(2), hashMap);
                            return;
                        }
                        Matcher matcher4 = Pattern.compile("([a-zA-Z_$][a-zA-Z_$0-9]*)(?:\\.([^(]+)|\\[([^]]+)\\])\\s*(?:\\(+([^()]*)\\))?$").matcher(trim);
                        if (matcher4.find()) {
                            String group2 = matcher4.group(1);
                            String group3 = matcher4.group(2);
                            String group4 = matcher4.group(3);
                            if (TextUtils.isEmpty(group3)) {
                                group3 = group4;
                            }
                            group3.replace("\"", "");
                            String group5 = matcher4.group(4);
                            if (hashMap.get(group2) == null) {
                                ArrayList arrayList = (ArrayList) this.c;
                                Matcher matcher5 = Pattern.compile("(?:var\\s+)?" + Pattern.quote(group2) + "\\s*=\\s*\\{\\s*(((?:[a-zA-Z$0-9]+|\"[a-zA-Z$0-9]+\"|'[a-zA-Z$0-9]+')\\s*:\\s*function\\(.*?\\)\\s*\\{.*?\\}(?:,\\s*)?)*)\\}\\s*;").matcher((String) this.b);
                                String str3 = null;
                                while (true) {
                                    if (!matcher5.find()) {
                                        break;
                                    }
                                    String group6 = matcher5.group();
                                    String group7 = matcher5.group(2);
                                    if (TextUtils.isEmpty(group7)) {
                                        str3 = group7;
                                    } else {
                                        if (!arrayList.contains(group6)) {
                                            arrayList.add(matcher5.group());
                                        }
                                        str3 = group7;
                                    }
                                }
                                Matcher matcher6 = Pattern.compile("((?:[a-zA-Z$0-9]+|\"[a-zA-Z$0-9]+\"|'[a-zA-Z$0-9]+'))\\s*:\\s*function\\(([a-z,]+)\\)\\{([^}]+)\\}").matcher(str3);
                                while (matcher6.find()) {
                                    h(matcher6.group(3), matcher6.group(2).split(","));
                                }
                            }
                            if (group5 != null) {
                                if (trim.charAt(trim.length() - 1) != ')') {
                                    throw new Exception("last char not ')'");
                                }
                                if (group5.length() != 0) {
                                    for (String str4 : group5.split(",")) {
                                        y(i, str4, hashMap);
                                    }
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        Matcher matcher7 = Pattern.compile("([a-zA-Z_$][a-zA-Z_$0-9]*)\\[(.+)\\]$").matcher(trim);
                        if (matcher7.find()) {
                            hashMap.get(matcher7.group(1));
                            y(i - 1, matcher7.group(2), hashMap);
                            return;
                        }
                        int i4 = 0;
                        while (true) {
                            String[] strArr2 = (String[]) this.d;
                            if (i4 >= strArr2.length) {
                                Locale locale4 = Locale.US;
                                Matcher matcher8 = Pattern.compile("^([a-zA-Z_$][a-zA-Z_$0-9]*)\\(([a-zA-Z0-9_$,]*)\\)$").matcher(trim);
                                if (matcher8.find()) {
                                    n(matcher8.group(1));
                                }
                                throw new Exception("Unsupported JS expression ".concat(trim));
                            }
                            String str5 = strArr2[i4];
                            Locale locale5 = Locale.US;
                            Matcher matcher9 = Pattern.compile("(.+?)" + Pattern.quote(str5) + "(.+)").matcher(trim);
                            if (matcher9.find()) {
                                boolean[] zArr = new boolean[1];
                                int i5 = i - 1;
                                z(matcher9.group(1), hashMap, zArr, i5);
                                if (zArr[0]) {
                                    throw new Exception(zt6.p("Premature left-side return of ", str5, " in ", trim));
                                }
                                z(matcher9.group(2), hashMap, zArr, i5);
                                if (zArr[0]) {
                                    throw new Exception(zt6.p("Premature right-side return of ", str5, " in ", trim));
                                }
                            }
                            i4++;
                        }
                    }
                }
            }
        }
    }

    public final void z(String str, HashMap hashMap, boolean[] zArr, int i) {
        if (i < 0) {
            throw new Exception("recursion limit reached");
        }
        zArr[0] = false;
        String trim = str.trim();
        Matcher matcher = vzf.B0.matcher(trim);
        if (matcher.find()) {
            trim = trim.substring(matcher.group(0).length());
        } else {
            Matcher matcher2 = vzf.C0.matcher(trim);
            if (matcher2.find()) {
                trim = trim.substring(matcher2.group(0).length());
                zArr[0] = true;
            }
        }
        y(i, trim, hashMap);
    }

    @Override // me9
    public final void b0() {
    }

    @Override // fpb
    public final void reset() {
    }

    public /* synthetic */ zia(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }

    public /* synthetic */ zia(Object obj, Object obj2, Object obj3, Object obj4, boolean z, byte b) {
        this.a = b;
        this.e = obj;
        this.b = obj2;
        this.c = obj3;
        this.d = obj4;
    }

    public zia(rz2 rz2Var, ma3 ma3Var, xj1 xj1Var) {
        this.a = (byte) 17;
        this.b = rz2Var;
        this.c = xj1Var;
        this.d = yyg.a(ConnectionsManager.DEFAULT_DATACENTER_ID, null, 6);
        this.e = new sw9((byte) 7);
        i26 i26Var = (i26) rz2Var.c().get(lo7.b);
        if (i26Var != null) {
            i26Var.invokeOnCompletion(new uq7(ma3Var, this, (byte) 1));
        }
    }

    public /* synthetic */ zia(byte b, boolean z) {
        this.a = b;
    }

    public zia(vn2 vn2Var) {
        this.a = (byte) 13;
        ArrayList arrayList = (ArrayList) vn2Var.d;
        LinkedHashSet linkedHashSet = (LinkedHashSet) vn2Var.e;
        LinkedHashSet linkedHashSet2 = ct3.p;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.addAll(arrayList);
        Iterator it = linkedHashSet.iterator();
        while (it.hasNext()) {
            arrayList2.add(ct3.q.get((Class) it.next()));
        }
        this.b = arrayList2;
        mw5 mw5Var = (ey3) vn2Var.f;
        mw5Var = mw5Var == null ? new lo7() : mw5Var;
        this.d = mw5Var;
        this.e = (ArrayList) vn2Var.c;
        ArrayList arrayList3 = (ArrayList) vn2Var.b;
        this.c = arrayList3;
        mw5Var.h(new ey3((Object) arrayList3, (Object) Collections.EMPTY_MAP, (byte) 12));
    }

    public zia(yi3 yi3Var) {
        this.a = (byte) 5;
        this.c = new ArrayList();
        this.d = new ArrayList();
        this.e = null;
        this.b = yi3Var;
    }

    public zia(String str, String str2, String str3, boolean z) {
        this.a = (byte) 1;
        this.b = str;
        this.c = str2;
        this.d = str3;
        URI.create((z ? "wss" : "ws") + "://" + str2 + str3);
    }

    public zia(Typeface typeface, sn7 sn7Var) {
        int i;
        int i2;
        int i3;
        int i4;
        this.a = (byte) 11;
        this.e = typeface;
        this.b = sn7Var;
        this.d = new un7(1024);
        int a = sn7Var.a(6);
        if (a != 0) {
            int i5 = a + sn7Var.a;
            i = sn7Var.b.getInt(sn7Var.b.getInt(i5) + i5);
        } else {
            i = 0;
        }
        this.c = new char[i << 1];
        int a2 = sn7Var.a(6);
        if (a2 != 0) {
            int i6 = a2 + sn7Var.a;
            i2 = sn7Var.b.getInt(sn7Var.b.getInt(i6) + i6);
        } else {
            i2 = 0;
        }
        for (int i7 = 0; i7 < i2; i7++) {
            m14 m14Var = new m14(this, i7);
            rn7 b = m14Var.b();
            int a3 = b.a(4);
            Character.toChars(a3 != 0 ? b.b.getInt(a3 + b.a) : 0, (char[]) this.c, i7 << 1);
            rn7 b2 = m14Var.b();
            int a4 = b2.a(16);
            if (a4 != 0) {
                int i8 = a4 + b2.a;
                i3 = b2.b.getInt(b2.b.getInt(i8) + i8);
            } else {
                i3 = 0;
            }
            if (i3 > 0) {
                un7 un7Var = (un7) this.d;
                rn7 b3 = m14Var.b();
                int a5 = b3.a(16);
                if (a5 != 0) {
                    int i9 = a5 + b3.a;
                    i4 = b3.b.getInt(b3.b.getInt(i9) + i9);
                } else {
                    i4 = 0;
                }
                un7Var.a(m14Var, 0, i4 - 1);
            } else {
                ej6.j("invalid metadata codepoint length");
                throw null;
            }
        }
    }

    public zia(byte b) {
        this.a = b;
        switch (b) {
            case 3:
                Random random = new Random();
                this.d = new HashMap();
                this.e = random;
                this.b = new HashMap();
                this.c = new HashMap();
                break;
            case 10:
                this.b = new ArrayList();
                this.c = new ArrayList();
                this.d = new ArrayList();
                this.e = new ArrayList();
                break;
            case 14:
                this.b = new r88();
                this.c = new r88();
                this.d = new jh8();
                break;
            default:
                this.b = null;
                this.c = null;
                this.d = null;
                this.e = new ArrayDeque();
                break;
        }
    }

    public zia(String str) {
        this.a = (byte) 22;
        this.c = new ArrayList();
        this.d = new String[]{"|", "^", "&", ">>", "<<", "-", "+", "%", "/", "*"};
        this.e = new String[]{"|=", "^=", "&=", ">>=", "<<=", "-=", "+=", "%=", "/=", "*=", "="};
        this.b = str;
    }

    public zia(et4 et4Var) {
        this.a = (byte) 2;
        this.b = et4Var;
        this.c = null;
        this.d = dqe.a;
        this.e = null;
    }

    public zia(sof sofVar, ViewGroup viewGroup) {
        this.a = (byte) 21;
        this.e = sofVar;
        this.d = viewGroup;
        this.b = new int[2];
        this.c = new int[2];
    }

    public zia(ex7 ex7Var, ax7 ax7Var) {
        this.a = (byte) 12;
        lr7 lr7Var = new lr7();
        lr7Var.a = new int[16];
        this.d = lr7Var;
        this.b = ex7Var;
        this.c = ax7Var;
    }

    public zia(b0f b0fVar, boolean[] zArr) {
        this.a = (byte) 15;
        this.b = b0fVar;
        this.c = zArr;
        int i = b0fVar.a;
        this.d = new boolean[i];
        this.e = new boolean[i];
    }

    @Override // me9
    public final void a0(Canvas canvas, RectF rectF, float f2, float f3, float f4, int i, boolean z) {
    }
}
