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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class xl4 implements jz7, pr4, u9, me6, iha, hz4, lr6, s7a, p4a, wob, yb1, e49, vm8, v63, zh8, bpc, h31 {
    public final /* synthetic */ byte a;
    public final Object b;

    public xl4(Context context, v37 v37Var) {
        this.a = (byte) 18;
        u37 u37Var = ((l37) v37Var.b).c;
        DesugarCollections.synchronizedSet(new HashSet());
        if (Build.VERSION.SDK_INT >= 29) {
            this.b = new fv6(context, u37Var);
        } else {
            this.b = new ev6(context, u37Var);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x003b, code lost:
    
        if (r2 == 1) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0040, code lost:
    
        if (r2 == 3) goto L18;
     */
    @Override // jz7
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

    @Override // hz4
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
            bm.f3(new ln6((byte) 6));
        } else {
            mj7.s1(((fs7) this.b).a).a2().a(c, null, new jn0((byte) 18));
        }
    }

    @Override // v63
    public final void O0() {
        ah8 ah8Var = ((bh8) this.b).a;
        if (ah8Var != null) {
            ((lj8) ah8Var).a.f0.invalidate();
        }
    }

    @Override // p4a
    public final uo6 S0() {
        return null;
    }

    @Override // p4a
    public final boolean T1(int i) {
        return true;
    }

    @Override // iha
    public final void c(jha jhaVar) {
        gn5 gn5Var = (gn5) this.b;
        gn5Var.H.c(gn5Var);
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

    @Override // zh8
    public final void d() {
        ii8 ii8Var = (ii8) this.b;
        ii8Var.a.d0();
        ii8Var.b.d0();
    }

    @Override // lr6
    public final Object e(Object obj, Object obj2) {
        return ((dw4) this.b).apply(obj2);
    }

    @Override // me6
    public final void e2(int i, int i2) {
        ((jg9) this.b).n(i, i2, null);
    }

    @Override // e49
    public final void f() {
        ((vx7) this.b).a();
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
        ah8 ah8Var = ((bh8) this.b).a;
        if (ah8Var != null) {
            ((lj8) ah8Var).b(z);
        }
    }

    @Override // s7a
    public final CharSequence getContentDescription() {
        StringBuilder sb = new StringBuilder();
        i93 i93Var = (i93) this.b;
        sb.append((Object) i93Var.a.getText());
        sb.append(" ");
        sb.append((Object) i93Var.b.getText());
        return sb.toString();
    }

    @Override // vm8
    public final void h(bb7 bb7Var) {
        ((hmb) ((ff8) this.b).r1).f(true);
    }

    @Override // yb1
    public final boolean h0(String str, rb1 rb1Var) {
        return false;
    }

    public final k07 i() {
        k07 k07Var = (k07) this.b;
        if (k07Var.a == null) {
            hi6.j("media cannot be null.");
            return null;
        }
        if (!Double.isNaN(k07Var.d) && k07Var.d < 0.0d) {
            hi6.j("startTime cannot be negative or NaN.");
            return null;
        }
        if (Double.isNaN(k07Var.e)) {
            hi6.j("playbackDuration cannot be NaN.");
            return null;
        }
        if (!Double.isNaN(k07Var.f) && k07Var.f >= 0.0d) {
            return k07Var;
        }
        hi6.j("preloadTime cannot be negative or Nan.");
        return null;
    }

    @Override // bpc
    public final void invalidate() {
        ((PhotoViewer) this.b).f0.invalidate();
    }

    @Override // wob
    public final /* synthetic */ mob j(int i, int i2, byte[] bArr) {
        return qs9.c(this, bArr, i2);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0064  */
    @Override // s7a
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
                    i93Var.b.setText(ii6.a0("AutodownloadSizeLimitUpTo", null, 2131753758, bm.j0(j, false, false)));
                    i93Var.d = j;
                    cvb[] cvbVarArr = i93Var.h;
                    AnimatorSet[] animatorSetArr = i93Var.n;
                    i2 = i93Var.e;
                    i3 = i93Var.r.videosRow;
                    if (i2 != i3) {
                        i93Var.f.setText(ii6.a0("AutoDownloadPreloadVideoInfo", null, 2131753796, bm.j0(j, false, false)));
                        boolean z2 = i > 2097152;
                        if (z2 != cvbVarArr[0].isEnabled()) {
                            ArrayList arrayList = new ArrayList();
                            cvbVarArr[0].e(arrayList, z2);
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
        i93Var.b.setText(ii6.a0("AutodownloadSizeLimitUpTo", null, 2131753758, bm.j0(j2, false, false)));
        i93Var.d = j2;
        cvb[] cvbVarArr2 = i93Var.h;
        AnimatorSet[] animatorSetArr2 = i93Var.n;
        i2 = i93Var.e;
        i3 = i93Var.r.videosRow;
        if (i2 != i3) {
        }
    }

    @Override // h31
    public final void l(i31 i31Var, s21 s21Var, ct0 ct0Var, p62 p62Var) {
        ((rm8) this.b).g(true, s21Var, ct0Var, p62Var);
    }

    @Override // me6
    public final void l1(int i, int i2) {
        ((jg9) this.b).q(i, i2);
    }

    @Override // p4a
    public final void l2(ArrayList arrayList) {
        x77 x77Var = (x77) this.b;
        String str = x77Var.a0;
        if (str != null) {
            x77Var.U(str, x77Var.d0, x77Var.e0, x77Var.c0, x77Var.b0);
        }
    }

    @Override // wob
    public final void m(byte[] bArr, int i, int i2, vob vobVar, ew2 ew2Var) {
        h73 a;
        t68 t68Var = (t68) this.b;
        t68Var.L(i2 + i, bArr);
        t68Var.N(i);
        ArrayList arrayList = new ArrayList();
        while (t68Var.a() > 0) {
            m7f.e("Incomplete Mp4Webvtt Top Level box header found.", t68Var.a() >= 8);
            int m = t68Var.m() - 8;
            if (t68Var.m() == 1987343459) {
                CharSequence charSequence = null;
                g73 g73Var = null;
                while (m > 0) {
                    m7f.e("Incomplete vtt cue box header found.", m >= 8);
                    int m2 = t68Var.m();
                    int m3 = t68Var.m();
                    int i3 = m2 - 8;
                    byte[] bArr2 = t68Var.a;
                    int i4 = t68Var.b;
                    String str = pmc.a;
                    String str2 = new String(bArr2, i4, i3, StandardCharsets.UTF_8);
                    t68Var.O(i3);
                    m = (m - 8) - i3;
                    if (m3 == 1937011815) {
                        uad uadVar = new uad();
                        vad.e(str2, uadVar);
                        g73Var = uadVar.a();
                    } else if (m3 == 1885436268) {
                        charSequence = vad.f(null, str2.trim(), Collections.EMPTY_LIST);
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
                    Pattern pattern = vad.a;
                    uad uadVar2 = new uad();
                    uadVar2.c = charSequence;
                    a = uadVar2.a().a();
                }
                arrayList.add(a);
            } else {
                t68Var.O(m);
            }
        }
        ew2Var.accept(new k73(-9223372036854775807L, -9223372036854775807L, arrayList));
    }

    @Override // vm8
    public final TextureView m0() {
        return null;
    }

    @Override // zh8
    public final void n(String str) {
        ((ii8) this.b).n0(str);
    }

    @Override // h31
    public final void o(i31 i31Var, s21 s21Var, t21 t21Var, dx dxVar) {
        ((rm8) this.b).g(false, s21Var, t21Var, dxVar);
    }

    @Override // hz4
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

    @Override // hz4
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        return false;
    }

    @Override // hz4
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

    @Override // hz4
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        return false;
    }

    @Override // hz4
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

    @Override // wob
    public final int p() {
        return 2;
    }

    @Override // s7a
    public final int p0() {
        return 0;
    }

    public final void q(long j) {
        HashMap r = r();
        Integer num = (Integer) r.get(Long.valueOf(j));
        r.put(Long.valueOf(j), Integer.valueOf(num != null ? 1 + num.intValue() : 1));
        C(r);
    }

    @Override // me6
    public final void q0(int i, int i2) {
        ((jg9) this.b).p(i, i2);
    }

    @Override // v63
    public final void q1(boolean z) {
        ((bh8) this.b).c.setAspectLock(z);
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
        ah8 ah8Var = ((bh8) this.b).a;
        if (ah8Var != null) {
            PhotoViewer photoViewer = ((lj8) ah8Var).a;
            if (photoViewer.d2 == 1) {
                photoViewer.H2 = true;
                photoViewer.B2();
            }
        }
    }

    @Override // p4a
    public final void s(int i) {
        ((x77) this.b).f();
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
            i36 i36Var = (i36) this.b;
            o36 o36Var = new o36(stringWriter, i36Var.a, i36Var.b, i36Var.c, i36Var.d);
            o36Var.h(obj);
            o36Var.j();
            o36Var.b.flush();
        } catch (IOException unused) {
        }
        return stringWriter.toString();
    }

    @Override // p4a
    public final uo6 u1() {
        return null;
    }

    public final ClipDescription v() {
        return ((sw5) this.b).getDescription();
    }

    public final void w() {
        gn5 gn5Var = (gn5) this.b;
        int i = gn5Var.I - 1;
        gn5Var.I = i;
        if (i > 0) {
            return;
        }
        int i2 = 0;
        for (fo5 fo5Var : gn5Var.K) {
            fo5Var.b();
            i2 += fo5Var.Z.a;
        }
        bcc[] bccVarArr = new bcc[i2];
        int i3 = 0;
        for (fo5 fo5Var2 : gn5Var.K) {
            fo5Var2.b();
            int i4 = fo5Var2.Z.a;
            int i5 = 0;
            while (i5 < i4) {
                fo5Var2.b();
                bccVarArr[i3] = fo5Var2.Z.a(i5);
                i5++;
                i3++;
            }
        }
        gn5Var.J = new ccc(bccVarArr);
        gn5Var.H.a(gn5Var);
    }

    @Override // vm8
    public final void w0(bb7 bb7Var) {
        ((hmb) ((ff8) this.b).r1).f(false);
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

    @Override // me6
    public final void z(int i, int i2) {
        ((jg9) this.b).j(i, i2);
    }

    @Override // s7a
    public final void A() {
    }

    @Override // yb1
    public final void onDismiss() {
    }

    @Override // wob
    public final void reset() {
    }

    @Override // yb1
    public final void P1(so7 so7Var) {
    }

    @Override // e49
    public final void b(dy7 dy7Var) {
    }

    public xl4(byte b) {
        this.a = b;
        switch (b) {
            case 21:
                this.b = new t68();
                break;
            default:
                this.b = new ArrayList();
                break;
        }
    }

    public xl4(MediaInfo mediaInfo) {
        this.a = (byte) 19;
        k07 k07Var = new k07(mediaInfo, 0, true, Double.NaN, Double.POSITIVE_INFINITY, 0.0d, null, null);
        if (mediaInfo != null) {
            this.b = k07Var;
        } else {
            hi6.j("media cannot be null.");
            throw null;
        }
    }

    public xl4(JSONObject jSONObject) {
        this.a = (byte) 19;
        this.b = new k07(jSONObject);
    }

    public xl4(int i) {
        this.a = (byte) 5;
        this.b = mj7.s1(i).a4;
    }

    public xl4(Context context, GestureDetector.OnGestureListener onGestureListener) {
        this.a = (byte) 4;
        this.b = new GestureDetector(context, onGestureListener, null);
    }

    public xl4(Uri uri, ClipDescription clipDescription, Uri uri2) {
        this.a = (byte) 10;
        if (Build.VERSION.SDK_INT >= 25) {
            this.b = new rw5(uri, clipDescription, uri2);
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
