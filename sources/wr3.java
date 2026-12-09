// default package

import android.animation.AnimatorSet;
import android.content.ClipDescription;
import android.content.ContentProviderClient;
import android.content.Context;
import android.database.Cursor;
import android.graphics.PointF;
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
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import com.google.android.gms.cast.MediaInfo;
import j$.util.DesugarCollections;
import java.io.IOException;
import java.io.StringWriter;
import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.regex.Pattern;
import org.json.JSONObject;
import org.telegram.messenger.beta.R;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class wr3 implements e59, fj4, vy7, br4, t9, hga, sy4, pq6, q6a, o3a, fnb, vb1, j39, bm8, j63, dh8, jnc {
    public final /* synthetic */ byte a;
    public final Object b;

    public wr3(Context context, i37 i37Var) {
        this.a = (byte) 19;
        h37 h37Var = ((y27) i37Var.b).c;
        DesugarCollections.synchronizedSet(new HashSet());
        if (Build.VERSION.SDK_INT >= 29) {
            this.b = new su6(context, h37Var);
        } else {
            this.b = new ru6(context, h37Var);
        }
    }

    public final void A() {
        jm5 jm5Var = (jm5) this.b;
        int i = jm5Var.I - 1;
        jm5Var.I = i;
        if (i > 0) {
            return;
        }
        int i2 = 0;
        for (in5 in5Var : jm5Var.K) {
            in5Var.f();
            i2 += in5Var.Z.a;
        }
        fac[] facVarArr = new fac[i2];
        int i3 = 0;
        for (in5 in5Var2 : jm5Var.K) {
            in5Var2.f();
            int i4 = in5Var2.Z.a;
            int i5 = 0;
            while (i5 < i4) {
                in5Var2.f();
                facVarArr[i3] = in5Var2.Z.a(i5);
                i5++;
                i3++;
            }
        }
        jm5Var.J = new gac(facVarArr);
        jm5Var.H.a(jm5Var);
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x003b, code lost:
    
        if (r2 == 1) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0040, code lost:
    
        if (r2 == 3) goto L18;
     */
    @Override // vy7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void B(Object obj) {
        Integer num = (Integer) obj;
        kl4 kl4Var = (kl4) this.b;
        Handler handler = kl4Var.B0;
        qw3 qw3Var = kl4Var.C0;
        handler.removeCallbacks(qw3Var);
        int intValue = num.intValue();
        if (kl4Var.G0 != null) {
            int i = kl4Var.D0.w;
            Context n = kl4Var.n();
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
                kl4Var.G0.setImageDrawable(drawable);
                if ((i != 0 || intValue != 1) && ((i == 1 && intValue == 2) || (i == 2 && intValue == 1))) {
                    il4.a(drawable);
                }
                kl4Var.D0.w = intValue;
            }
        }
        int intValue2 = num.intValue();
        TextView textView = kl4Var.H0;
        if (textView != null) {
            textView.setTextColor(intValue2 == 2 ? kl4Var.E0 : kl4Var.F0);
        }
        handler.postDelayed(qw3Var, 2000L);
    }

    @Override // vb1
    public final void C(String str) {
        String c = v11.c(str);
        if (TextUtils.isEmpty(c)) {
            bm.f3(new lm6((byte) 7));
        } else {
            xi7.s1(((sr7) this.b).a).a2().a(c, null, new jn0((byte) 19));
        }
    }

    @Override // o3a
    public final boolean D1(int i) {
        return true;
    }

    @Override // o3a
    public final wn6 E0() {
        return null;
    }

    @Override // j63
    public final void F0() {
        dg8 dg8Var = ((eg8) this.b).a;
        if (dg8Var != null) {
            PhotoViewer photoViewer = ((pi8) dg8Var).a;
            if (photoViewer.d2 == 1) {
                photoViewer.H2 = true;
                photoViewer.B2();
            }
        }
    }

    @Override // vb1
    public final boolean L(String str, ob1 ob1Var) {
        return false;
    }

    @Override // j63
    public final void X() {
        dg8 dg8Var = ((eg8) this.b).a;
        if (dg8Var != null) {
            ((pi8) dg8Var).a.f0.invalidate();
        }
    }

    @Override // o3a
    public final void Y1(ArrayList arrayList) {
        k77 k77Var = (k77) this.b;
        String str = k77Var.a0;
        if (str != null) {
            k77Var.U(str, k77Var.d0, k77Var.e0, k77Var.c0, k77Var.b0);
        }
    }

    @Override // o3a
    public final wn6 Z0() {
        return null;
    }

    @Override // bm8
    public final void b(pa7 pa7Var) {
        ((qkb) ((ie8) this.b).q1).f(true);
    }

    @Override // pq6
    public final Object c(Object obj, Object obj2) {
        return ((pv4) this.b).apply(obj2);
    }

    @Override // vb1
    public final String c0() {
        return null;
    }

    @Override // br4
    public final void close() {
        ContentProviderClient contentProviderClient = (ContentProviderClient) this.b;
        if (contentProviderClient != null) {
            contentProviderClient.release();
        }
    }

    @Override // fj4
    public final ByteBuffer d() {
        ju6 ju6Var = (ju6) this.b;
        ju6Var.p.c();
        return (ByteBuffer) ju6Var.p.f;
    }

    @Override // dh8
    public final void e() {
        mh8 mh8Var = (mh8) this.b;
        mh8Var.a.c0();
        mh8Var.b.c0();
    }

    @Override // fj4
    public final boolean g() {
        return false;
    }

    @Override // f59
    public final Object get() {
        return new h74((g59) ((bw5) this.b).a);
    }

    @Override // fj4
    public final float getBlurAngle() {
        return ((ju6) this.b).t;
    }

    @Override // fj4
    public final float getBlurExcludeBlurSize() {
        return ((ju6) this.b).s;
    }

    @Override // fj4
    public final PointF getBlurExcludePoint() {
        return ((ju6) this.b).r;
    }

    @Override // fj4
    public final float getBlurExcludeSize() {
        return ((ju6) this.b).q;
    }

    @Override // fj4
    public final int getBlurType() {
        return ((ju6) this.b).n;
    }

    @Override // q6a
    public final CharSequence getContentDescription() {
        StringBuilder sb = new StringBuilder();
        w83 w83Var = (w83) this.b;
        sb.append((Object) w83Var.a.getText());
        sb.append(" ");
        sb.append((Object) w83Var.b.getText());
        return sb.toString();
    }

    @Override // fj4
    public final float getContrastValue() {
        return k10.B(((ju6) this.b).d, 100.0f, 0.3f, 1.0f);
    }

    @Override // fj4
    public final float getEnhanceValue() {
        return ((ju6) this.b).a / 100.0f;
    }

    @Override // fj4
    public final float getExposureValue() {
        return ((ju6) this.b).c / 100.0f;
    }

    @Override // fj4
    public final float getFadeValue() {
        return ((ju6) this.b).g / 100.0f;
    }

    @Override // fj4
    public final float getGrainValue() {
        return (((ju6) this.b).m / 100.0f) * 0.04f;
    }

    @Override // fj4
    public final float getHighlightsValue() {
        return k10.z(((ju6) this.b).j, 0.75f, 100.0f, 100.0f);
    }

    @Override // fj4
    public final float getSaturationValue() {
        float f = ((ju6) this.b).f / 100.0f;
        if (f > 0.0f) {
            f *= 1.05f;
        }
        return f + 1.0f;
    }

    @Override // fj4
    public final float getShadowsValue() {
        return k10.z(((ju6) this.b).k, 0.55f, 100.0f, 100.0f);
    }

    @Override // fj4
    public final float getSharpenValue() {
        return k10.B(((ju6) this.b).o, 100.0f, 0.6f, 0.11f);
    }

    @Override // fj4
    public final float getSoftenSkinValue() {
        return ((ju6) this.b).b / 100.0f;
    }

    @Override // fj4
    public final int getTintHighlightsColor() {
        return ((ju6) this.b).i;
    }

    @Override // fj4
    public final float getTintHighlightsIntensityValue() {
        return ((ju6) this.b).i == 0 ? 0.0f : 0.5f;
    }

    @Override // fj4
    public final int getTintShadowsColor() {
        return ((ju6) this.b).h;
    }

    @Override // fj4
    public final float getTintShadowsIntensityValue() {
        return ((ju6) this.b).h == 0 ? 0.0f : 0.5f;
    }

    @Override // fj4
    public final float getVignetteValue() {
        return ((ju6) this.b).l / 100.0f;
    }

    @Override // fj4
    public final float getWarmthValue() {
        return ((ju6) this.b).e / 100.0f;
    }

    @Override // fnb
    public final /* synthetic */ vmb h(int i, int i2, byte[] bArr) {
        return op9.c(this, bArr, i2);
    }

    @Override // sy4
    public final void i() {
        bs1 bs1Var = (bs1) this.b;
        View view = bs1Var.a;
        if (view != null) {
            view.setPressed(false);
            bs1Var.a.setSelected(false);
        }
        View view2 = bs1Var.n;
        if (view2 == null || bs1Var.d) {
            return;
        }
        view2.callOnClick();
        bs1Var.d = true;
    }

    @Override // q6a
    public final int i0() {
        return 0;
    }

    @Override // jnc
    public final void invalidate() {
        ((PhotoViewer) this.b).f0.invalidate();
    }

    @Override // bm8
    public final TextureView j() {
        return null;
    }

    @Override // j63
    public final void j0(boolean z) {
        ((eg8) this.b).c.setAspectLock(z);
    }

    @Override // j39
    public final void k() {
        ((hx7) this.b).a();
    }

    @Override // bm8
    public final void l(pa7 pa7Var) {
        ((qkb) ((ie8) this.b).q1).f(false);
    }

    @Override // fnb
    public final void m(byte[] bArr, int i, int i2, enb enbVar, uv2 uv2Var) {
        v63 a;
        z58 z58Var = (z58) this.b;
        z58Var.L(i2 + i, bArr);
        z58Var.N(i);
        ArrayList arrayList = new ArrayList();
        while (z58Var.a() > 0) {
            p5f.e("Incomplete Mp4Webvtt Top Level box header found.", z58Var.a() >= 8);
            int m = z58Var.m() - 8;
            if (z58Var.m() == 1987343459) {
                CharSequence charSequence = null;
                u63 u63Var = null;
                while (m > 0) {
                    p5f.e("Incomplete vtt cue box header found.", m >= 8);
                    int m2 = z58Var.m();
                    int m3 = z58Var.m();
                    int i3 = m2 - 8;
                    byte[] bArr2 = z58Var.a;
                    int i4 = z58Var.b;
                    String str = wkc.a;
                    String str2 = new String(bArr2, i4, i3, StandardCharsets.UTF_8);
                    z58Var.O(i3);
                    m = (m - 8) - i3;
                    if (m3 == 1937011815) {
                        x8d x8dVar = new x8d();
                        y8d.e(str2, x8dVar);
                        u63Var = x8dVar.a();
                    } else if (m3 == 1885436268) {
                        charSequence = y8d.f(null, str2.trim(), Collections.EMPTY_LIST);
                    }
                }
                if (charSequence == null) {
                    charSequence = "";
                }
                if (u63Var != null) {
                    u63Var.a = charSequence;
                    u63Var.b = null;
                    a = u63Var.a();
                } else {
                    Pattern pattern = y8d.a;
                    x8d x8dVar2 = new x8d();
                    x8dVar2.c = charSequence;
                    a = x8dVar2.a().a();
                }
                arrayList.add(a);
            } else {
                z58Var.O(m);
            }
        }
        uv2Var.accept(new y63(-9223372036854775807L, -9223372036854775807L, arrayList));
    }

    /* JADX WARN: Removed duplicated region for block: B:19:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0064  */
    @Override // q6a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void n(boolean z, float f) {
        int i;
        float B;
        int i2;
        int i3;
        w83 w83Var = (w83) this.b;
        if (f <= 0.25f) {
            B = k10.B(f, 0.25f, 536576.0f, 512000.0f);
        } else {
            float f2 = f - 0.25f;
            if (f2 < 0.25f) {
                B = k10.B(f2, 0.25f, 9437184.0f, 1048576.0f);
            } else {
                float f3 = f2 - 0.25f;
                if (f3 > 0.25f) {
                    i = (int) ((((f3 - 0.25f) / 0.25f) * 1.9922944E9f) + 1.048576E8f);
                    long j = i;
                    w83Var.b.setText(kh6.a0("AutodownloadSizeLimitUpTo", null, 2131753757, bm.j0(j, false, false)));
                    w83Var.d = j;
                    ktb[] ktbVarArr = w83Var.h;
                    AnimatorSet[] animatorSetArr = w83Var.n;
                    i2 = w83Var.e;
                    i3 = w83Var.r.videosRow;
                    if (i2 != i3) {
                        w83Var.f.setText(kh6.a0("AutoDownloadPreloadVideoInfo", null, 2131753795, bm.j0(j, false, false)));
                        boolean z2 = i > 2097152;
                        if (z2 != ktbVarArr[0].isEnabled()) {
                            ArrayList arrayList = new ArrayList();
                            ktbVarArr[0].e(arrayList, z2);
                            AnimatorSet animatorSet = animatorSetArr[0];
                            if (animatorSet != null) {
                                animatorSet.cancel();
                                animatorSetArr[0] = null;
                            }
                            AnimatorSet animatorSet2 = new AnimatorSet();
                            animatorSetArr[0] = animatorSet2;
                            animatorSet2.playTogether(arrayList);
                            animatorSetArr[0].addListener(new ni2(w83Var, (byte) 6));
                            animatorSetArr[0].setDuration(150L);
                            animatorSetArr[0].start();
                            return;
                        }
                        return;
                    }
                    return;
                }
                B = k10.B(f3, 0.25f, 9.437184E7f, 1.048576E7f);
            }
        }
        i = (int) B;
        long j2 = i;
        w83Var.b.setText(kh6.a0("AutodownloadSizeLimitUpTo", null, 2131753757, bm.j0(j2, false, false)));
        w83Var.d = j2;
        ktb[] ktbVarArr2 = w83Var.h;
        AnimatorSet[] animatorSetArr2 = w83Var.n;
        i2 = w83Var.e;
        i3 = w83Var.r.videosRow;
        if (i2 != i3) {
        }
    }

    @Override // hga
    public final void o(iga igaVar) {
        jm5 jm5Var = (jm5) this.b;
        jm5Var.H.o(jm5Var);
    }

    @Override // sy4
    public final boolean onDown(MotionEvent motionEvent) {
        bs1 bs1Var = (bs1) this.b;
        View view = bs1Var.a;
        if (view != null) {
            view.setPressed(true);
            bs1Var.a.setSelected(true);
            bs1Var.a.drawableHotspotChanged(motionEvent.getX(), motionEvent.getY());
        }
        return true;
    }

    @Override // sy4
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        return false;
    }

    @Override // sy4
    public final void onLongPress(MotionEvent motionEvent) {
        bs1 bs1Var = (bs1) this.b;
        kw1 kw1Var = bs1Var.x;
        if (bs1Var.a != null) {
            kw1Var.i9 = ne0.b(kw1Var, bs1Var.w, kw1Var.l6, kw1Var.c(), kw1Var.Da);
            o8 o8Var = kw1Var.i9;
            if (o8Var != null) {
                bs1Var.b = o8Var;
                o8Var.setOnDismissListener(new z6(bs1Var, (byte) 3));
                kw1Var.A0.G0();
                kw1Var.C0.R = false;
                ImageView imageView = bs1Var.w;
                kw1Var.Ob(imageView);
                kw1Var.y6(false, imageView != kw1Var.y1, 0.3f);
                kw1Var.G7(false);
                vt1 vt1Var = kw1Var.O3;
                if (vt1Var != null) {
                    vt1Var.d(1, true);
                }
                UndoView undoView = kw1Var.N3;
                if (undoView != null) {
                    undoView.d(1, true);
                }
                ys1 ys1Var = kw1Var.a0;
                if (ys1Var == null || ys1Var.getEditField() == null) {
                    return;
                }
                kw1Var.a0.getEditField().setAllowDrawCursor(false);
            }
        }
    }

    @Override // sy4
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        return false;
    }

    @Override // sy4
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        View view;
        bs1 bs1Var = (bs1) this.b;
        if (bs1Var.e || (view = bs1Var.a) == null) {
            return false;
        }
        view.callOnClick();
        bs1Var.e = true;
        return true;
    }

    @Override // o3a
    public final void p(int i) {
        ((k77) this.b).f();
    }

    @Override // t9
    public final void q(Object obj) {
        s9 s9Var = (s9) obj;
        ut4 ut4Var = (ut4) this.b;
        qt4 qt4Var = (qt4) ut4Var.F.pollLast();
        if (qt4Var == null) {
            Log.w("FragmentManager", "No Activities were started for result for " + this);
            return;
        }
        String str = qt4Var.a;
        int i = qt4Var.b;
        qs4 x = ut4Var.c.x(str);
        if (x != null) {
            x.x(i, s9Var.a, s9Var.b);
            return;
        }
        Log.w("FragmentManager", "Activity result delivered for unknown Fragment " + str);
    }

    @Override // fnb
    public final int r() {
        return 2;
    }

    @Override // fj4
    public final boolean s() {
        return !((ju6) this.b).p.r();
    }

    public final xz6 t() {
        xz6 xz6Var = (xz6) this.b;
        if (xz6Var.a == null) {
            jh6.j("media cannot be null.");
            return null;
        }
        if (!Double.isNaN(xz6Var.d) && xz6Var.d < 0.0d) {
            jh6.j("startTime cannot be negative or NaN.");
            return null;
        }
        if (Double.isNaN(xz6Var.e)) {
            jh6.j("playbackDuration cannot be NaN.");
            return null;
        }
        if (!Double.isNaN(xz6Var.f) && xz6Var.f >= 0.0d) {
            return xz6Var;
        }
        jh6.j("preloadTime cannot be negative or Nan.");
        return null;
    }

    @Override // dh8
    public final void u(String str) {
        ((mh8) this.b).m0(str);
    }

    public final String v(Object obj) {
        StringWriter stringWriter = new StringWriter();
        try {
            l26 l26Var = (l26) this.b;
            r26 r26Var = new r26(stringWriter, l26Var.a, l26Var.b, l26Var.c, l26Var.d);
            r26Var.h(obj);
            r26Var.j();
            r26Var.b.flush();
        } catch (IOException unused) {
        }
        return stringWriter.toString();
    }

    @Override // br4
    public final Cursor x(Uri uri, String[] strArr, String[] strArr2) {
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

    public final ClipDescription y() {
        return ((vv5) this.b).getDescription();
    }

    public final StringBuilder z() {
        y1 y1Var = (y1) this.b;
        if (!(y1Var instanceof w58)) {
            return null;
        }
        StringBuilder sb = ((w58) y1Var).b.b;
        if (sb.length() != 0) {
            return sb;
        }
        return null;
    }

    @Override // j63
    public final void z0(boolean z) {
        dg8 dg8Var = ((eg8) this.b).a;
        if (dg8Var != null) {
            ((pi8) dg8Var).b(z);
        }
    }

    @Override // vb1
    public final void onDismiss() {
    }

    @Override // fnb
    public final void reset() {
    }

    @Override // q6a
    public final void w() {
    }

    @Override // j39
    public final void f(px7 px7Var) {
    }

    @Override // vb1
    public final void w0(eo7 eo7Var) {
    }

    public wr3(MediaInfo mediaInfo) {
        this.a = (byte) 20;
        xz6 xz6Var = new xz6(mediaInfo, 0, true, Double.NaN, Double.POSITIVE_INFINITY, 0.0d, null, null);
        if (mediaInfo != null) {
            this.b = xz6Var;
        } else {
            jh6.j("media cannot be null.");
            throw null;
        }
    }

    public wr3(JSONObject jSONObject) {
        this.a = (byte) 20;
        this.b = new xz6(jSONObject);
    }

    public wr3() {
        this.a = (byte) 22;
        this.b = new z58();
    }

    public wr3(Context context, GestureDetector.OnGestureListener onGestureListener) {
        this.a = (byte) 7;
        this.b = new GestureDetector(context, onGestureListener, null);
    }

    public wr3(EditText editText) {
        this.a = (byte) 1;
        this.b = new i37(editText, (byte) 23);
    }

    public wr3(Uri uri, ClipDescription clipDescription, Uri uri2) {
        this.a = (byte) 11;
        if (Build.VERSION.SDK_INT >= 25) {
            this.b = new uv5(uri, clipDescription, uri2);
        } else {
            this.b = new xo3((Object) uri, (Object) clipDescription, (Object) uri2, (byte) 12);
        }
    }

    public wr3(Context context, Uri uri) {
        this.a = (byte) 5;
        this.b = context.getContentResolver().acquireUnstableContentProviderClient(uri);
    }

    public /* synthetic */ wr3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
