// default package

import android.animation.AnimatorSet;
import android.content.ClipDescription;
import android.content.ContentProviderClient;
import android.content.Context;
import android.content.SharedPreferences;
import android.database.Cursor;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Log;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.TextureView;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.google.android.gms.cast.MediaInfo;
import j$.util.DesugarCollections;
import java.io.IOException;
import java.io.StringWriter;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.regex.Pattern;
import org.json.JSONObject;
import org.telegram.messenger.beta.R;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class xl4 implements lz7, pr4, u9, oe6, kha, jz4, nr6, u7a, r4a, yob, yb1, g49, xm8, v63, bi8, dpc, h31 {
    public final /* synthetic */ byte a;
    public final Object b;

    public xl4(Context context, x37 x37Var) {
        this.a = (byte) 18;
        w37 w37Var = ((n37) x37Var.b).c;
        DesugarCollections.synchronizedSet(new HashSet());
        if (Build.VERSION.SDK_INT >= 29) {
            this.b = new hv6(context, w37Var);
        } else {
            this.b = new gv6(context, w37Var);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x003b, code lost:
    
        if (r2 == 1) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0040, code lost:
    
        if (r2 == 3) goto L18;
     */
    @Override // lz7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A2(Object obj) {
        Integer num = (Integer) obj;
        bm4 bm4Var = (bm4) this.b;
        Handler handler = bm4Var.B0;
        ex3 ex3Var = bm4Var.C0;
        handler.removeCallbacks(ex3Var);
        int intValue = num.intValue();
        if (bm4Var.G0 != null) {
            int i = bm4Var.D0.w;
            Context n = bm4Var.n();
            Drawable drawable = null;
            if (n == null) {
                Log.w("FingerprintFragment", "Unable to get asset. Context is null.");
            } else {
                int i2 = R.drawable.fingerprint_dialog_fp_icon;
                if (i != 0 || intValue != 1) {
                    if (i == 1 && intValue == 2) {
                        i2 = R.drawable.fingerprint_dialog_error;
                    } else {
                        if (i == 2) {
                        }
                        if (i == 1) {
                        }
                    }
                }
                drawable = n.getDrawable(i2);
            }
            if (drawable != null) {
                bm4Var.G0.setImageDrawable(drawable);
                if ((i != 0 || intValue != 1) && ((i == 1 && intValue == 2) || (i == 2 && intValue == 1))) {
                    zl4.a(drawable);
                }
                bm4Var.D0.w = intValue;
            }
        }
        int intValue2 = num.intValue();
        TextView textView = bm4Var.H0;
        if (textView != null) {
            textView.setTextColor(intValue2 == 2 ? bm4Var.E0 : bm4Var.F0);
        }
        handler.postDelayed(ex3Var, 2000L);
    }

    @Override // jz4
    public final void B() {
        xr1 xr1Var = (xr1) this.b;
        View view = xr1Var.a;
        if (view != null) {
            view.setPressed(false);
            xr1Var.a.setSelected(false);
        }
        View view2 = xr1Var.n;
        if (view2 == null || xr1Var.d) {
            return;
        }
        view2.callOnClick();
        xr1Var.d = true;
    }

    public final void C(HashMap hashMap) {
        StringBuilder sb = new StringBuilder();
        for (Map.Entry entry : hashMap.entrySet()) {
            if (sb.length() > 0) {
                sb.append(',');
            }
            sb.append(entry.getKey());
            sb.append(':');
            sb.append(entry.getValue());
        }
        ((SharedPreferences) this.b).edit().putString("market_search_collections", sb.toString()).apply();
    }

    @Override // yb1
    public final void I(String str) {
        String c = v11.c(str);
        if (TextUtils.isEmpty(c)) {
            bm.f3(new nn6((byte) 6));
        } else {
            oj7.s1(((hs7) this.b).a).a2().a(c, null, new jn0((byte) 18));
        }
    }

    @Override // v63
    public final void O0() {
        ch8 ch8Var = ((dh8) this.b).a;
        if (ch8Var != null) {
            ((nj8) ch8Var).a.f0.invalidate();
        }
    }

    @Override // r4a
    public final wo6 S0() {
        return null;
    }

    @Override // r4a
    public final boolean T1(int i) {
        return true;
    }

    @Override // kha
    public final void c(lha lhaVar) {
        in5 in5Var = (in5) this.b;
        in5Var.H.c(in5Var);
    }

    @Override // yb1
    public final String c1() {
        return null;
    }

    @Override // pr4
    public final void close() {
        ContentProviderClient contentProviderClient = (ContentProviderClient) this.b;
        if (contentProviderClient != null) {
            contentProviderClient.release();
        }
    }

    @Override // bi8
    public final void d() {
        ki8 ki8Var = (ki8) this.b;
        ki8Var.a.d0();
        ki8Var.b.d0();
    }

    @Override // nr6
    public final Object e(Object obj, Object obj2) {
        return ((fw4) this.b).apply(obj2);
    }

    @Override // oe6
    public final void e2(int i, int i2) {
        ((lg9) this.b).n(i, i2, null);
    }

    @Override // g49
    public final void f() {
        ((xx7) this.b).a();
    }

    @Override // u9
    public final void g(Object obj) {
        t9 t9Var = (t9) obj;
        iu4 iu4Var = (iu4) this.b;
        eu4 eu4Var = (eu4) iu4Var.F.pollLast();
        if (eu4Var == null) {
            Log.w("FragmentManager", "No Activities were started for result for " + this);
            return;
        }
        String str = eu4Var.a;
        int i = eu4Var.b;
        et4 x = iu4Var.c.x(str);
        if (x != null) {
            x.x(i, t9Var.a, t9Var.b);
            return;
        }
        Log.w("FragmentManager", "Activity result delivered for unknown Fragment " + str);
    }

    @Override // v63
    public final void g2(boolean z) {
        ch8 ch8Var = ((dh8) this.b).a;
        if (ch8Var != null) {
            ((nj8) ch8Var).b(z);
        }
    }

    @Override // u7a
    public final CharSequence getContentDescription() {
        StringBuilder sb = new StringBuilder();
        i93 i93Var = (i93) this.b;
        sb.append((Object) i93Var.a.getText());
        sb.append(" ");
        sb.append((Object) i93Var.b.getText());
        return sb.toString();
    }

    @Override // xm8
    public final void h(db7 db7Var) {
        ((jmb) ((hf8) this.b).r1).f(true);
    }

    @Override // yb1
    public final boolean h0(String str, rb1 rb1Var) {
        return false;
    }

    public final m07 i() {
        m07 m07Var = (m07) this.b;
        if (m07Var.a == null) {
            ji6.j("media cannot be null.");
            return null;
        }
        if (!Double.isNaN(m07Var.d) && m07Var.d < 0.0d) {
            ji6.j("startTime cannot be negative or NaN.");
            return null;
        }
        if (Double.isNaN(m07Var.e)) {
            ji6.j("playbackDuration cannot be NaN.");
            return null;
        }
        if (!Double.isNaN(m07Var.f) && m07Var.f >= 0.0d) {
            return m07Var;
        }
        ji6.j("preloadTime cannot be negative or Nan.");
        return null;
    }

    @Override // dpc
    public final void invalidate() {
        ((PhotoViewer) this.b).f0.invalidate();
    }

    @Override // yob
    public final /* synthetic */ oob j(int i, int i2, byte[] bArr) {
        return ss9.c(this, bArr, i2);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0064  */
    @Override // u7a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void k(boolean z, float f) {
        int i;
        float B;
        int i2;
        int i3;
        i93 i93Var = (i93) this.b;
        if (f <= 0.25f) {
            B = o40.B(f, 0.25f, 536576.0f, 512000.0f);
        } else {
            float f2 = f - 0.25f;
            if (f2 < 0.25f) {
                B = o40.B(f2, 0.25f, 9437184.0f, 1048576.0f);
            } else {
                float f3 = f2 - 0.25f;
                if (f3 > 0.25f) {
                    i = (int) ((((f3 - 0.25f) / 0.25f) * 1.9922944E9f) + 1.048576E8f);
                    long j = i;
                    i93Var.b.setText(ki6.a0("AutodownloadSizeLimitUpTo", null, 2131753758, bm.j0(j, false, false)));
                    i93Var.d = j;
                    evb[] evbVarArr = i93Var.h;
                    AnimatorSet[] animatorSetArr = i93Var.n;
                    i2 = i93Var.e;
                    i3 = i93Var.r.videosRow;
                    if (i2 != i3) {
                        i93Var.f.setText(ki6.a0("AutoDownloadPreloadVideoInfo", null, 2131753796, bm.j0(j, false, false)));
                        boolean z2 = i > 2097152;
                        if (z2 != evbVarArr[0].isEnabled()) {
                            ArrayList arrayList = new ArrayList();
                            evbVarArr[0].e(arrayList, z2);
                            AnimatorSet animatorSet = animatorSetArr[0];
                            if (animatorSet != null) {
                                animatorSet.cancel();
                                animatorSetArr[0] = null;
                            }
                            AnimatorSet animatorSet2 = new AnimatorSet();
                            animatorSetArr[0] = animatorSet2;
                            animatorSet2.playTogether(arrayList);
                            animatorSetArr[0].addListener(new zi2(i93Var, (byte) 6));
                            animatorSetArr[0].setDuration(150L);
                            animatorSetArr[0].start();
                            return;
                        }
                        return;
                    }
                    return;
                }
                B = o40.B(f3, 0.25f, 9.437184E7f, 1.048576E7f);
            }
        }
        i = (int) B;
        long j2 = i;
        i93Var.b.setText(ki6.a0("AutodownloadSizeLimitUpTo", null, 2131753758, bm.j0(j2, false, false)));
        i93Var.d = j2;
        evb[] evbVarArr2 = i93Var.h;
        AnimatorSet[] animatorSetArr2 = i93Var.n;
        i2 = i93Var.e;
        i3 = i93Var.r.videosRow;
        if (i2 != i3) {
        }
    }

    @Override // h31
    public final void l(i31 i31Var, s21 s21Var, ct0 ct0Var, p62 p62Var) {
        ((tm8) this.b).g(true, s21Var, ct0Var, p62Var);
    }

    @Override // oe6
    public final void l1(int i, int i2) {
        ((lg9) this.b).q(i, i2);
    }

    @Override // r4a
    public final void l2(ArrayList arrayList) {
        z77 z77Var = (z77) this.b;
        String str = z77Var.a0;
        if (str != null) {
            z77Var.U(str, z77Var.d0, z77Var.e0, z77Var.c0, z77Var.b0);
        }
    }

    @Override // yob
    public final void m(byte[] bArr, int i, int i2, xob xobVar, ew2 ew2Var) {
        h73 a;
        v68 v68Var = (v68) this.b;
        v68Var.L(i2 + i, bArr);
        v68Var.N(i);
        ArrayList arrayList = new ArrayList();
        while (v68Var.a() > 0) {
            o7f.e("Incomplete Mp4Webvtt Top Level box header found.", v68Var.a() >= 8);
            int m = v68Var.m() - 8;
            if (v68Var.m() == 1987343459) {
                CharSequence charSequence = null;
                g73 g73Var = null;
                while (m > 0) {
                    o7f.e("Incomplete vtt cue box header found.", m >= 8);
                    int m2 = v68Var.m();
                    int m3 = v68Var.m();
                    int i3 = m2 - 8;
                    byte[] bArr2 = v68Var.a;
                    int i4 = v68Var.b;
                    String str = smc.a;
                    String str2 = new String(bArr2, i4, i3, StandardCharsets.UTF_8);
                    v68Var.O(i3);
                    m = (m - 8) - i3;
                    if (m3 == 1937011815) {
                        wad wadVar = new wad();
                        xad.e(str2, wadVar);
                        g73Var = wadVar.a();
                    } else if (m3 == 1885436268) {
                        charSequence = xad.f(null, str2.trim(), Collections.EMPTY_LIST);
                    }
                }
                if (charSequence == null) {
                    charSequence = "";
                }
                if (g73Var != null) {
                    g73Var.a = charSequence;
                    g73Var.b = null;
                    a = g73Var.a();
                } else {
                    Pattern pattern = xad.a;
                    wad wadVar2 = new wad();
                    wadVar2.c = charSequence;
                    a = wadVar2.a().a();
                }
                arrayList.add(a);
            } else {
                v68Var.O(m);
            }
        }
        ew2Var.accept(new k73(-9223372036854775807L, -9223372036854775807L, arrayList));
    }

    @Override // xm8
    public final TextureView m0() {
        return null;
    }

    @Override // bi8
    public final void n(String str) {
        ((ki8) this.b).n0(str);
    }

    @Override // h31
    public final void o(i31 i31Var, s21 s21Var, t21 t21Var, dx dxVar) {
        ((tm8) this.b).g(false, s21Var, t21Var, dxVar);
    }

    @Override // jz4
    public final boolean onDown(MotionEvent motionEvent) {
        xr1 xr1Var = (xr1) this.b;
        View view = xr1Var.a;
        if (view != null) {
            view.setPressed(true);
            xr1Var.a.setSelected(true);
            xr1Var.a.drawableHotspotChanged(motionEvent.getX(), motionEvent.getY());
        }
        return true;
    }

    @Override // jz4
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        return false;
    }

    @Override // jz4
    public final void onLongPress(MotionEvent motionEvent) {
        xr1 xr1Var = (xr1) this.b;
        gw1 gw1Var = xr1Var.x;
        if (xr1Var.a != null) {
            gw1Var.i9 = oe0.b(gw1Var, xr1Var.w, gw1Var.l6, gw1Var.c(), gw1Var.Ga);
            o8 o8Var = gw1Var.i9;
            if (o8Var != null) {
                xr1Var.b = o8Var;
                o8Var.setOnDismissListener(new z6(xr1Var, (byte) 3));
                gw1Var.A0.H0();
                gw1Var.C0.R = false;
                ImageView imageView = xr1Var.w;
                gw1Var.Lb(imageView);
                gw1Var.x6(false, imageView != gw1Var.y1, 0.3f);
                gw1Var.D7(false);
                st1 st1Var = gw1Var.O3;
                if (st1Var != null) {
                    st1Var.d(1, true);
                }
                UndoView undoView = gw1Var.N3;
                if (undoView != null) {
                    undoView.d(1, true);
                }
                ws1 ws1Var = gw1Var.a0;
                if (ws1Var == null || ws1Var.getEditField() == null) {
                    return;
                }
                gw1Var.a0.getEditField().setAllowDrawCursor(false);
            }
        }
    }

    @Override // jz4
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        return false;
    }

    @Override // jz4
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        View view;
        xr1 xr1Var = (xr1) this.b;
        if (xr1Var.e || (view = xr1Var.a) == null) {
            return false;
        }
        view.callOnClick();
        xr1Var.e = true;
        return true;
    }

    @Override // yob
    public final int p() {
        return 2;
    }

    @Override // u7a
    public final int p0() {
        return 0;
    }

    public final void q(long j) {
        HashMap r = r();
        Integer num = (Integer) r.get(Long.valueOf(j));
        r.put(Long.valueOf(j), Integer.valueOf(num != null ? 1 + num.intValue() : 1));
        C(r);
    }

    @Override // oe6
    public final void q0(int i, int i2) {
        ((lg9) this.b).p(i, i2);
    }

    @Override // v63
    public final void q1(boolean z) {
        ((dh8) this.b).c.setAspectLock(z);
    }

    public final HashMap r() {
        HashMap hashMap = new HashMap();
        String string = ((SharedPreferences) this.b).getString("market_search_collections", "");
        if (!TextUtils.isEmpty(string)) {
            for (String str : string.split(",")) {
                int indexOf = str.indexOf(58);
                if (indexOf > 0) {
                    try {
                        hashMap.put(Long.valueOf(Long.parseLong(str.substring(0, indexOf))), Integer.valueOf(Integer.parseInt(str.substring(indexOf + 1))));
                    } catch (NumberFormatException unused) {
                    }
                }
            }
        }
        return hashMap;
    }

    @Override // v63
    public final void r2() {
        ch8 ch8Var = ((dh8) this.b).a;
        if (ch8Var != null) {
            PhotoViewer photoViewer = ((nj8) ch8Var).a;
            if (photoViewer.d2 == 1) {
                photoViewer.H2 = true;
                photoViewer.B2();
            }
        }
    }

    @Override // r4a
    public final void s(int i) {
        ((z77) this.b).f();
    }

    @Override // pr4
    public final Cursor t(Uri uri, String[] strArr, String[] strArr2) {
        ContentProviderClient contentProviderClient = (ContentProviderClient) this.b;
        if (contentProviderClient == null) {
            return null;
        }
        try {
            return contentProviderClient.query(uri, strArr, "query = ?", strArr2, null, null);
        } catch (RemoteException e) {
            Log.w("FontsProvider", "Unable to query the content provider", e);
            return null;
        }
    }

    public final String u(Object obj) {
        StringWriter stringWriter = new StringWriter();
        try {
            k36 k36Var = (k36) this.b;
            q36 q36Var = new q36(stringWriter, k36Var.a, k36Var.b, k36Var.c, k36Var.d);
            q36Var.h(obj);
            q36Var.j();
            q36Var.b.flush();
        } catch (IOException unused) {
        }
        return stringWriter.toString();
    }

    @Override // r4a
    public final wo6 u1() {
        return null;
    }

    public final ClipDescription v() {
        return ((uw5) this.b).getDescription();
    }

    public final void w() {
        in5 in5Var = (in5) this.b;
        int i = in5Var.I - 1;
        in5Var.I = i;
        if (i > 0) {
            return;
        }
        int i2 = 0;
        for (ho5 ho5Var : in5Var.K) {
            ho5Var.b();
            i2 += ho5Var.Z.a;
        }
        dcc[] dccVarArr = new dcc[i2];
        int i3 = 0;
        for (ho5 ho5Var2 : in5Var.K) {
            ho5Var2.b();
            int i4 = ho5Var2.Z.a;
            int i5 = 0;
            while (i5 < i4) {
                ho5Var2.b();
                dccVarArr[i3] = ho5Var2.Z.a(i5);
                i5++;
                i3++;
            }
        }
        in5Var.J = new ecc(dccVarArr);
        in5Var.H.a(in5Var);
    }

    @Override // xm8
    public final void w0(db7 db7Var) {
        ((jmb) ((hf8) this.b).r1).f(false);
    }

    public final ArrayList x() {
        ArrayList arrayList = new ArrayList();
        String string = ((SharedPreferences) this.b).getString("market_search_recent", "");
        if (!TextUtils.isEmpty(string)) {
            for (String str : string.split("\n")) {
                if (!TextUtils.isEmpty(str)) {
                    arrayList.add(str);
                }
            }
        }
        return arrayList;
    }

    public final void y(String str) {
        ArrayList x = x();
        boolean z = false;
        for (int size = x.size() - 1; size >= 0; size--) {
            if (((String) x.get(size)).equalsIgnoreCase(str)) {
                x.remove(size);
                z = true;
            }
        }
        if (z) {
            ((SharedPreferences) this.b).edit().putString("market_search_recent", TextUtils.join("\n", x)).apply();
        }
    }

    @Override // oe6
    public final void z(int i, int i2) {
        ((lg9) this.b).j(i, i2);
    }

    @Override // u7a
    public final void A() {
    }

    @Override // yb1
    public final void onDismiss() {
    }

    @Override // yob
    public final void reset() {
    }

    @Override // yb1
    public final void P1(uo7 uo7Var) {
    }

    @Override // g49
    public final void b(fy7 fy7Var) {
    }

    public xl4(byte b) {
        this.a = b;
        switch (b) {
            case 21:
                this.b = new v68();
                break;
            default:
                this.b = new ArrayList();
                break;
        }
    }

    public xl4(MediaInfo mediaInfo) {
        this.a = (byte) 19;
        m07 m07Var = new m07(mediaInfo, 0, true, Double.NaN, Double.POSITIVE_INFINITY, 0.0d, null, null);
        if (mediaInfo != null) {
            this.b = m07Var;
        } else {
            ji6.j("media cannot be null.");
            throw null;
        }
    }

    public xl4(JSONObject jSONObject) {
        this.a = (byte) 19;
        this.b = new m07(jSONObject);
    }

    public xl4(int i) {
        this.a = (byte) 5;
        this.b = oj7.s1(i).a4;
    }

    public xl4(Context context, GestureDetector.OnGestureListener onGestureListener) {
        this.a = (byte) 4;
        this.b = new GestureDetector(context, onGestureListener, null);
    }

    public xl4(Uri uri, ClipDescription clipDescription, Uri uri2) {
        this.a = (byte) 10;
        if (Build.VERSION.SDK_INT >= 25) {
            this.b = new tw5(uri, clipDescription, uri2);
        } else {
            this.b = new lp3((Object) uri, (Object) clipDescription, (Object) uri2, (byte) 12);
        }
    }

    public xl4(Context context, Uri uri) {
        this.a = (byte) 2;
        this.b = context.getContentResolver().acquireUnstableContentProviderClient(uri);
    }

    public /* synthetic */ xl4(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
