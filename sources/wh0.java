// default package

import android.content.Context;
import android.content.Intent;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.webkit.WebView;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.Serializable;
import java.net.ConnectException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;
import org.json.JSONException;
import org.json.JSONObject;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.messenger.camera.CameraView;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.BubbleActivity;
import org.telegram.ui.Components.Switch;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class wh0 implements td, wa4, f86, kkc, gkc, sd9, by7, l7d, t58, bm0, rd9, fsa, esa, mua, yjb, fd9, CameraView.CameraViewDelegate, nd1 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ wh0(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // fsa
    public final void a(Canvas canvas, RectF rectF, RecyclerView recyclerView) {
        ce9 ce9Var = (ce9) recyclerView;
        yl0.a(ce9Var, canvas, rectF, ce9Var, (gsa) this.b);
    }

    @Override // esa
    public final float b(RecyclerView recyclerView) {
        return gsa.j(recyclerView);
    }

    @Override // rd9
    public final void c(float f, float f2, int i, View view) {
        h71 h71Var = (h71) this.b;
        ArrayList arrayList = h71Var.c;
        byte b = 1;
        if (((g71) arrayList.get(i)).a != 1) {
            if (((g71) arrayList.get(i)).a == 2) {
                y61 y61Var = ((g71) arrayList.get(i)).c;
                z16 z16Var = new z16(h71Var, view.getContext());
                z16Var.h(false);
                z16Var.setParentWindow(xj.N(h71Var, z16Var, view, f, f2));
                z16Var.setCallback(new e71(h71Var, y61Var, b));
                return;
            }
            if (((g71) arrayList.get(i)).a == 4) {
                wd wdVar = xj.L(h71Var.getParentActivity(), fg6.M0(2131747588, null), fg6.M0(2131747589, null), fg6.M0(2131751556, null), new ys0(h71Var, (byte) 13), null).a;
                wdVar.show();
                wdVar.k();
                return;
            }
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putBoolean("onlySelect", true);
        bundle.putBoolean("checkCanWrite", false);
        int i2 = h71Var.e;
        if (i2 == 1) {
            bundle.putInt("dialogsType", 6);
        } else if (i2 == 2) {
            bundle.putInt("dialogsType", 5);
        } else {
            bundle.putInt("dialogsType", 4);
        }
        bundle.putBoolean("allowGlobalSearch", false);
        xl3 xl3Var = new xl3(bundle);
        xl3Var.E2 = new l11((Object) h71Var, (Object) xl3Var, (byte) 3);
        h71Var.presentFragment(xl3Var);
    }

    @Override // sd9
    public final boolean d(int i, View view) {
        lna lnaVar = ((js0) this.b).a0;
        if (lnaVar.H.F1 || !(view instanceof sqa)) {
            return false;
        }
        k97 messageObject = ((sqa) view).getMessageObject();
        if (lnaVar.c(messageObject)) {
            lnaVar.g(messageObject);
            return true;
        }
        lnaVar.e(messageObject);
        return true;
    }

    @Override // fd9
    public final void e() {
        ((t25) this.b).g();
    }

    @Override // gkc
    public final Object f(Integer num, Object obj) {
        lna lnaVar = (lna) this.b;
        if (num.intValue() != -1) {
            return Boolean.FALSE;
        }
        new ms0(lnaVar.a, fg6.M0(2131746368, null), new og2(lnaVar, (byte) 8)).show();
        return Boolean.TRUE;
    }

    @Override // esa
    public final RecyclerView g(View view) {
        return ((p71) this.b).a(view);
    }

    @Override // t58
    public final void h(v58 v58Var) {
        BubbleActivity bubbleActivity = (BubbleActivity) this.b;
        BubbleActivity bubbleActivity2 = BubbleActivity.b0;
        fma.B = false;
        Intent intent = bubbleActivity.V;
        if (intent != null) {
            bubbleActivity.z(intent, bubbleActivity.W, bubbleActivity.Y, true, bubbleActivity.X);
            bubbleActivity.V = null;
        }
        bubbleActivity.T.e0();
        yt7.e().k(yt7.q0, v58Var);
    }

    @Override // l7d
    public final void i(WebView webView, jy jyVar, Uri uri, boolean z, pz5 pz5Var) {
        qw0 qw0Var = (qw0) this.b;
        uw0 uw0Var = qw0Var.R;
        if (webView != qw0Var || uw0Var == null) {
            return;
        }
        if (webView != uw0Var.a || jyVar.b) {
            uw0Var.e("onBotWebMessage ignored: invalid source or payload");
            return;
        }
        String i = uw0.i(uri == null ? null : uri.toString());
        if (uw0Var.u0 && (TextUtils.isEmpty(uw0Var.H0) || !TextUtils.equals(uw0Var.H0, i) || !TextUtils.equals(uw0Var.H0, uw0Var.getOriginHost()))) {
            uw0Var.e("onBotWebMessage ignored: untrusted origin");
            return;
        }
        sw0 d = uw0Var.d();
        try {
            jyVar.b(0);
            String str = (String) jyVar.c;
            if (str == null || str.length() > 1048576) {
                uw0Var.e("onBotWebMessage ignored: invalid payload length");
                return;
            }
            JSONObject jSONObject = new JSONObject(str);
            String string = jSONObject.getString("eventType");
            if (string.isEmpty() || string.length() > 128) {
                uw0Var.e("onBotWebMessage ignored: invalid event type");
            } else {
                ul.e3(new cf7((Object) uw0Var, (Object) webView, (Object) d, (Object) string, (Object) jSONObject.optString("eventData", null), (byte) 7));
            }
        } catch (JSONException e) {
            if4.g(e, true);
        }
    }

    @Override // mua
    public final void j(int i) {
        fma.q().edit().putInt("cache_limit", ((Integer) ((ArrayList) this.b).get(i)).intValue()).apply();
    }

    @Override // kkc
    public final void k(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        int i;
        nvb nvbVar;
        byte b = this.a;
        Object obj3 = this.b;
        switch (b) {
            case 8:
                ((yp0) obj3).a0((yfc) obj);
                break;
            default:
                du0 du0Var = (du0) obj3;
                yfc yfcVar = (yfc) obj;
                eu0 eu0Var = du0Var.r;
                if (!(yfcVar.H instanceof TL_stars.StarsTransaction)) {
                    if (du0Var.h) {
                        du0Var.h = false;
                        du0Var.a();
                        break;
                    }
                } else {
                    Context context = du0Var.getContext();
                    long j = eu0Var.b;
                    i = ((e) eu0Var).currentAccount;
                    TL_stars.StarsTransaction starsTransaction = (TL_stars.StarsTransaction) yfcVar.H;
                    nvbVar = ((e) eu0Var).resourceProvider;
                    c7b.l1(context, true, j, i, starsTransaction, nvbVar);
                    break;
                }
                break;
        }
    }

    @Override // yjb
    public final void l(Canvas canvas, RectF rectF, float f) {
        p91 p91Var = (p91) ((in6) this.b).a;
        Paint paint = p91Var.x;
        TextPaint textPaint = p91Var.e;
        paint.setAlpha((int) (80.0f * f));
        float T1 = ul.T1(0.0f, Math.min(rectF.width(), rectF.height()) / 2.0f, f);
        canvas.drawRoundRect(rectF, T1, T1, paint);
        float i = Utilities.i((f - 0.5f) / 0.5f, 1.0f, 0.0f);
        if (i > 0.0f) {
            int alpha = textPaint.getAlpha();
            textPaint.setAlpha((int) (alpha * i));
            canvas.save();
            float min = Math.min(2.0f, Math.min(rectF.height(), rectF.width()) / ul.M(44.0f));
            canvas.scale(min, min, rectF.centerX(), rectF.centerY());
            canvas.drawText(Integer.toString(p91Var.i0 + 1), rectF.centerX(), rectF.centerY() + ul.M(5.0f), textPaint);
            canvas.restore();
            textPaint.setAlpha(alpha);
        }
    }

    @Override // bm0
    public final void m(Canvas canvas, int i) {
        ((d31) this.b).dispatchDrawImplBlur(canvas, i);
    }

    @Override // esa
    public final /* synthetic */ void o(RecyclerView recyclerView) {
        to9.d(recyclerView);
    }

    @Override // rd9
    public final boolean o0(View view) {
        return false;
    }

    @Override // org.telegram.messenger.camera.CameraView.CameraViewDelegate
    public final void onCameraInit() {
        rb1 rb1Var = (rb1) this.b;
        HandlerThread handlerThread = rb1Var.e;
        handlerThread.start();
        rb1Var.f = new Handler(handlerThread.getLooper());
        ul.f3(rb1Var.f0, 0L);
        if (rb1Var.f0()) {
            jxa jxaVar = rb1Var.F;
            if (jxaVar != null) {
                jxaVar.d();
                rb1Var.F = null;
            }
            jxa jxaVar2 = new jxa(new ao4(0.0f));
            rb1Var.F = jxaVar2;
            jxaVar2.b(new lb1(rb1Var, (byte) 1));
            rb1Var.F.a(new lx0(rb1Var, (byte) 3));
            rb1Var.F.m = new kxa(500.0f);
            rb1Var.F.m.a(0.8f);
            rb1Var.F.m.b(250.0f);
            rb1Var.F.h();
        }
    }

    public final xe1 p(f27 f27Var) {
        ye1 ye1Var = (ye1) this.b;
        URL url = (URL) f27Var.b;
        String c = f1f.c("CctTransportBackend");
        if (Log.isLoggable(c, 4)) {
            Log.i(c, String.format("Making request to: %s", url));
        }
        HttpURLConnection httpURLConnection = (HttpURLConnection) url.openConnection();
        httpURLConnection.setConnectTimeout(30000);
        httpURLConnection.setReadTimeout(130000);
        httpURLConnection.setDoOutput(true);
        httpURLConnection.setInstanceFollowRedirects(false);
        httpURLConnection.setRequestMethod("POST");
        httpURLConnection.setRequestProperty("User-Agent", "datatransport/3.3.0 android/");
        httpURLConnection.setRequestProperty("Content-Encoding", "gzip");
        httpURLConnection.setRequestProperty("Content-Type", "application/json");
        httpURLConnection.setRequestProperty("Accept-Encoding", "gzip");
        String str = (String) f27Var.d;
        if (str != null) {
            httpURLConnection.setRequestProperty("X-Goog-Api-Key", str);
        }
        try {
            OutputStream outputStream = httpURLConnection.getOutputStream();
            try {
                GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(outputStream);
                try {
                    kt4 kt4Var = ye1Var.a;
                    b90 b90Var = (b90) f27Var.c;
                    BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(gZIPOutputStream));
                    g16 g16Var = (g16) kt4Var.b;
                    m16 m16Var = new m16(bufferedWriter, g16Var.a, g16Var.b, g16Var.c, g16Var.d);
                    m16Var.h(b90Var);
                    m16Var.j();
                    m16Var.b.flush();
                    gZIPOutputStream.close();
                    if (outputStream != null) {
                        outputStream.close();
                    }
                    int responseCode = httpURLConnection.getResponseCode();
                    Integer valueOf = Integer.valueOf(responseCode);
                    String c2 = f1f.c("CctTransportBackend");
                    if (Log.isLoggable(c2, 4)) {
                        Log.i(c2, String.format("Status Code: %d", valueOf));
                    }
                    f1f.a(httpURLConnection.getHeaderField("Content-Type"), "CctTransportBackend", "Content-Type: %s");
                    f1f.a(httpURLConnection.getHeaderField("Content-Encoding"), "CctTransportBackend", "Content-Encoding: %s");
                    if (responseCode == 302 || responseCode == 301 || responseCode == 307) {
                        return new xe1(responseCode, new URL(httpURLConnection.getHeaderField("Location")), 0L);
                    }
                    if (responseCode != 200) {
                        return new xe1(responseCode, null, 0L);
                    }
                    InputStream inputStream = httpURLConnection.getInputStream();
                    try {
                        InputStream gZIPInputStream = "gzip".equals(httpURLConnection.getHeaderField("Content-Encoding")) ? new GZIPInputStream(inputStream) : inputStream;
                        try {
                            xe1 xe1Var = new xe1(responseCode, null, hb0.a(new BufferedReader(new InputStreamReader(gZIPInputStream))).a);
                            if (gZIPInputStream != null) {
                                gZIPInputStream.close();
                            }
                            if (inputStream != null) {
                                inputStream.close();
                            }
                            return xe1Var;
                        } finally {
                        }
                    } finally {
                    }
                } finally {
                }
            } finally {
            }
        } catch (ConnectException e) {
            e = e;
            f1f.b("CctTransportBackend", "Couldn't open connection, returning with 500", e);
            return new xe1(500, null, 0L);
        } catch (UnknownHostException e2) {
            e = e2;
            f1f.b("CctTransportBackend", "Couldn't open connection, returning with 500", e);
            return new xe1(500, null, 0L);
        } catch (IOException e3) {
            e = e3;
            f1f.b("CctTransportBackend", "Couldn't encode request, returning with 400", e);
            return new xe1(400, null, 0L);
        } catch (w54 e4) {
            e = e4;
            f1f.b("CctTransportBackend", "Couldn't encode request, returning with 400", e);
            return new xe1(400, null, 0L);
        }
    }

    @Override // wa4
    public final void q(int i, float f, float f2, xa4 xa4Var) {
        ((Switch) this.b).invalidate();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // td
    public final void r(wd wdVar, int i) {
        byte b = this.a;
        byte b2 = 0;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        Object obj = this.b;
        switch (b) {
            case 0:
                xh0 xh0Var = (xh0) obj;
                try {
                    Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                    intent.setData(Uri.parse("package:" + a.b.getPackageName()));
                    xh0Var.startActivity(intent);
                    break;
                } catch (Exception e) {
                    if4.g(e, true);
                    return;
                }
            case 3:
                ((r9a) obj).run();
                break;
            case 4:
                ((r9a) obj).run();
                break;
            case 5:
                ((fz4) obj).run();
                break;
            case 6:
                TLRPC.TL_payments_giveawayInfoResults tL_payments_giveawayInfoResults = (TLRPC.TL_payments_giveawayInfoResults) obj;
                e Q = LaunchActivity.Q();
                if (Q != null) {
                    rz4.U0(Q, tL_payments_giveawayInfoResults.gift_code_slug, null);
                    break;
                }
                break;
            case 14:
                ((cf7) obj).run();
                break;
            case 22:
                v71 v71Var = (v71) obj;
                u71 u71Var = new u71(b2, v71Var.getContext(), objArr2 == true ? 1 : 0);
                u71Var.F();
                u71Var.b0 = false;
                u71Var.setCancelable(false);
                Context context = v71Var.getContext();
                ku kuVar = new ku(context, (byte) 4);
                g99 g99Var = new g99(context);
                g99Var.setAutoRepeat(true);
                g99Var.f(R.raw.utyan_cache, yt7.f2, yt7.f2, null);
                kuVar.addView(g99Var, n0f.d(yt7.f2, 150.0f, 49, 0.0f, 16.0f, 0.0f, 0.0f));
                g99Var.d();
                ao aoVar = new ao(context, false, true, true);
                kuVar.b = aoVar;
                n63 n63Var = n63.g;
                aoVar.b(0.35f, 120L, n63Var);
                aoVar.setGravity(1);
                int i2 = svb.j5;
                qwb.U(aoVar, i2, null);
                aoVar.setTextSize(ul.M(24.0f));
                aoVar.setTypeface(ul.o());
                kuVar.addView(aoVar, n0f.d(-1, 32.0f, 49, 0.0f, 176.0f, 0.0f, 0.0f));
                w71 w71Var = new w71(context);
                Paint paint = new Paint(1);
                w71Var.a = paint;
                Paint paint2 = new Paint(1);
                w71Var.b = paint2;
                w71Var.d = new zm(350L, w71Var, n63Var);
                int i3 = svb.N6;
                paint.setColor(svb.x0(null, i3, false));
                paint2.setColor(svb.r1(0.2f, svb.x0(null, i3, false)));
                kuVar.c = w71Var;
                kuVar.addView(w71Var, n0f.d(yt7.O3, 5.0f, 49, 0.0f, 226.0f, 0.0f, 0.0f));
                TextView textView = new TextView(context);
                textView.setGravity(1);
                xg4.w(textView, i2, null, 1, 16.0f);
                textView.setText(fg6.M0(2131752004, null));
                kuVar.addView(textView, n0f.d(-1, -2.0f, 49, 0.0f, 261.0f, 0.0f, 0.0f));
                TextView textView2 = new TextView(context);
                textView2.setGravity(1);
                qwb.X(textView2, i2, null);
                gu2.q(14.0f, 1, 2131752003, textView2, null);
                kuVar.addView(textView2, n0f.d(yt7.O3, -2.0f, 49, 0.0f, 289.0f, 0.0f, 0.0f));
                kuVar.f(0.0f);
                u71Var.N = kuVar;
                boolean[] zArr = {false};
                float[] fArr = {0.0f};
                boolean[] zArr2 = {false};
                ie7 ie7Var = new ie7(v71Var, kuVar, fArr, zArr2, (byte) 17);
                long[] jArr = {-1};
                ul.f3(new ie7(v71Var, zArr, jArr, u71Var, (byte) 18), 150L);
                d81 d81Var = v71Var.d;
                p pVar = new p((Object) fArr, (Object) zArr2, (Object) ie7Var, (byte) 5);
                t71 t71Var = new t71(zArr, kuVar, jArr, u71Var, (byte) 0);
                h81 h81Var = d81Var.e0;
                if (h81Var != null) {
                    h81Var.d();
                }
                p71 p71Var = d81Var.N;
                if (p71Var != null) {
                    p71Var.e();
                    d81Var.N.f(false);
                }
                d81Var.getFileLoader().c();
                d81Var.getFileLoader().getClass();
                df4.K.b(new l71(d81Var, pVar, t71Var, objArr == true ? 1 : 0));
                d81Var.e0 = null;
                p71 p71Var2 = d81Var.N;
                if (p71Var2 != null) {
                    p71Var2.setCacheModel(null);
                    break;
                }
                break;
            default:
                kjb kjbVar = ((ajb) ((ed1) obj)).S1;
                zib zibVar = kjbVar.Y0;
                if (zibVar != null) {
                    zibVar.s(null, null, true);
                }
                oib oibVar = kjbVar.w1;
                if (oibVar != null) {
                    oibVar.h0();
                }
                ajb ajbVar = kjbVar.d1;
                if (ajbVar != null) {
                    ajbVar.setHasRoundVideo(false);
                }
                ufb ufbVar = kjbVar.L1;
                if (ufbVar != null) {
                    File file = ufbVar.o0;
                    if (file != null) {
                        try {
                            file.delete();
                        } catch (Exception unused) {
                        }
                        ufbVar = kjbVar.L1;
                        ufbVar.o0 = null;
                    }
                    if (ufbVar.p0 != null) {
                        try {
                            new File(kjbVar.L1.p0).delete();
                        } catch (Exception unused2) {
                        }
                        kjbVar.L1.p0 = null;
                        break;
                    }
                }
                break;
        }
    }

    @Override // by7
    public final zad w0(View view, zad zadVar) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 11:
                uu5 I0 = ul.I0(zadVar, false);
                vs0 vs0Var = ((us0) obj).d;
                int i = I0.a;
                int i2 = I0.b;
                int i3 = I0.c;
                int i4 = I0.d;
                Rect rect = vs0Var.x;
                if (rect.left != i || rect.top != i2 || rect.right != i3 || rect.bottom != i4) {
                    rect.set(i, i2, i3, i4);
                    FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) vs0Var.n.getLayoutParams();
                    layoutParams.bottomMargin = rect.bottom;
                    layoutParams.leftMargin = rect.left;
                    layoutParams.rightMargin = rect.right;
                    vs0Var.requestLayout();
                    vs0Var.h();
                }
                break;
            case 15:
                kz0 kz0Var = (kz0) obj;
                kz0Var.s = zadVar.a.f(2).d;
                kz0Var.invalidate();
                break;
            default:
                uu5 I02 = ul.I0(zadVar, false);
                r21 r21Var = ((s21) obj).a;
                if (r21Var != null) {
                    r21Var.setPadding(I02.a, I02.b, I02.c, I02.d);
                }
                view.requestLayout();
                break;
        }
        return zad.b;
    }

    @Override // mua
    public final void n() {
    }

    @Override // wa4
    public final void J(float f, int i) {
    }

    @Override // rd9
    public final void Q(View view, float f, float f2) {
    }
}
