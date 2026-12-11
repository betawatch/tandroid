// default package

import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.hardware.Sensor;
import android.hardware.SensorManager;
import android.net.Uri;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.URLSpan;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.io.File;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.regex.Pattern;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_stats;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.RadioButton;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.m;
import org.telegram.ui.o;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class y0 implements xkc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ y0(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    /* JADX WARN: Removed duplicated region for block: B:190:0x048f  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x04e8  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x04f3  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x055b  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x0548  */
    /* JADX WARN: Removed duplicated region for block: B:226:0x04eb  */
    @Override // xkc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj) {
        TLRPC.Document document;
        n6d n6dVar;
        String str;
        String str2;
        File file;
        String str3;
        FrameLayout frameLayout;
        String str4;
        Uri uri;
        int i;
        float f;
        jq jqVar;
        uw0 uw0Var;
        hw1 hw1Var;
        ws1 ws1Var;
        int i2;
        byte b = this.a;
        byte b2 = 8;
        byte b3 = 2;
        boolean z = true;
        boolean z2 = true;
        boolean z3 = true;
        int i3 = 0;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                z0 z0Var = (z0) obj3;
                String str5 = (String) obj2;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) obj;
                if (tL_messages_stickerSet != null && tL_messages_stickerSet.set != null) {
                    String replace = str5.replace("️", "");
                    int i4 = 0;
                    while (true) {
                        if (i4 < tL_messages_stickerSet.packs.size()) {
                            if (tL_messages_stickerSet.packs.get(i4).documents.isEmpty() || !TextUtils.equals(tL_messages_stickerSet.packs.get(i4).emoticon.replace("️", ""), replace)) {
                                i4++;
                            } else {
                                long longValue = tL_messages_stickerSet.packs.get(i4).documents.get(0).longValue();
                                for (int i5 = 0; i5 < tL_messages_stickerSet.documents.size(); i5++) {
                                    if (tL_messages_stickerSet.documents.get(i5).id == longValue) {
                                        document = tL_messages_stickerSet.documents.get(i5);
                                    }
                                }
                            }
                        }
                    }
                    document = null;
                    if (document != null) {
                        z0Var.h.k(vs5.b(document), "24_24", vs5.c(gf4.x(document.thumbs, 24, false, null, false), document), "24_24", ay3.g(str5), null);
                        break;
                    }
                }
                break;
            case 1:
                xd xdVar = (xd) obj3;
                Float f2 = (Float) obj;
                if (xdVar.n == ((ValueAnimator[]) obj2)[0]) {
                    vd vdVar = xdVar.k;
                    float floatValue = f2.floatValue();
                    if (vdVar.b != floatValue) {
                        vdVar.b = floatValue;
                        vdVar.invalidate();
                    }
                    ce ceVar = xdVar.o;
                    rm0 rm0Var = ceVar.E0;
                    if (rm0Var != null) {
                        rm0Var.updateColors();
                        ceVar.Y0.invalidate();
                        break;
                    }
                }
                break;
            case 2:
                o oVar = (o) obj3;
                Activity activity = (Activity) obj2;
                Integer num = (Integer) obj;
                ox oxVar = oVar.L;
                jd[] jdVarArr = oVar.U0;
                if ((!oVar.v0[0].b() || oVar.v0[0].c.F != null) && oVar.M != null) {
                    if (num.intValue() == 1) {
                        su suVar = oVar.i0;
                        int M = am.M(56.0f);
                        oVar.K0 = M;
                        suVar.setHeight(M);
                        oVar.i0.h(true);
                        break;
                    } else if (num.intValue() == 2) {
                        boolean e = oVar.v0[0].e();
                        m[] mVarArr = oVar.v0;
                        if (!e) {
                            TLRPC.WebPage webPage = mVarArr[0].c.F;
                            if (webPage != null) {
                                str4 = webPage.url;
                            }
                        } else if (mVarArr[0].getWebView() != null) {
                            str4 = oVar.v0[0].getWebView().getUrl();
                        }
                        String r = zw0.r(str4);
                        oVar.Y(new gma(oVar.M, null, r, false, r, false, am.B(oVar.i0.getBackgroundColor()) < 0.721f ? new e83() : null));
                        break;
                    } else if (num.intValue() == 6) {
                        boolean e2 = oVar.v0[0].e();
                        m[] mVarArr2 = oVar.v0;
                        if (!e2) {
                            m mVar = mVarArr2[0];
                            TLRPC.WebPage webPage2 = mVar.c.F;
                            if (webPage2 != null) {
                                str3 = webPage2.url;
                                frameLayout = mVar;
                            }
                        } else if (mVarArr2[0].getWebView() != null) {
                            str3 = oVar.v0[0].getWebView().getUrl();
                            frameLayout = oVar.v0[0].f;
                        }
                        o.c(str3, oVar.Y, frameLayout, oxVar, null);
                        break;
                    } else if (num.intValue() == 7) {
                        kh0 kh0Var = new kh0();
                        kh0Var.a = true;
                        e S = LaunchActivity.S();
                        if (S != null) {
                            S.showAsSheet(new mn0(oxVar != null ? new wt(oVar, b3) : null, new tt(oVar, b3)), kh0Var);
                            break;
                        }
                    } else {
                        byte b4 = 3;
                        if (num.intValue() == 8) {
                            kh0 kh0Var2 = new kh0();
                            kh0Var2.a = true;
                            e S2 = LaunchActivity.S();
                            if (S2 != null) {
                                S2.showAsSheet(new am5(oxVar != null ? new wt(oVar, b4) : null, new tt(oVar, b4)), kh0Var2);
                                break;
                            }
                        } else if (num.intValue() == 9) {
                            if (oVar.v0[0].getWebView() != null) {
                                oVar.v0[0].getWebView().goForward();
                                break;
                            }
                        } else if (num.intValue() != 3) {
                            byte b5 = 4;
                            if (num.intValue() == 4) {
                                if (oVar.v0[0].e()) {
                                    e S3 = LaunchActivity.S();
                                    if (S3 != null) {
                                        kh0 kh0Var3 = new kh0();
                                        kh0Var3.a = true;
                                        S3.showAsSheet(new f6d(new tt(oVar, b4)), kh0Var3);
                                        break;
                                    }
                                } else {
                                    vy0 i6 = zr8.i(oVar.M, false, 1, null);
                                    i6.t0 = false;
                                    LinearLayout linearLayout = new LinearLayout(oVar.M);
                                    linearLayout.setPadding(0, 0, 0, am.M(4.0f));
                                    linearLayout.setOrientation(1);
                                    yk5 yk5Var = new yk5(oVar.M, (ewb) null);
                                    yk5Var.setText(jh6.M0(2131750563, null));
                                    linearLayout.addView(yk5Var, b1f.t(-2, -2, 51, 3, 1, 3, 0));
                                    linearLayout.addView(new xx(oVar, oVar.M), b1f.t(-1, -2, 51, 3, 0, 3, 0));
                                    yk5 yk5Var2 = new yk5(oVar.M, (ewb) null);
                                    yk5Var2.setText(jh6.M0(2131750558, null));
                                    linearLayout.addView(yk5Var2, b1f.t(-2, -2, 51, 3, 4, 3, 2));
                                    int i7 = 0;
                                    while (i7 < b3) {
                                        Activity activity2 = oVar.M;
                                        jd jdVar = new jd((Context) activity2, (byte) (z ? 1 : 0));
                                        int i8 = jwb.i6;
                                        pg0 f0 = jwb.f0(jwb.x0(null, i8, false), b3, -1);
                                        dxb M2 = hxb.M(i8);
                                        jdVar.setBackground(f0);
                                        hxb.j(jdVar, f0, null, M2, null);
                                        RadioButton radioButton = new RadioButton(activity2);
                                        jdVar.b = radioButton;
                                        radioButton.setSize(am.M(20.0f));
                                        hxb.O(radioButton, jwb.D5, jwb.E5, null);
                                        boolean z4 = jh6.a0;
                                        jdVar.addView(radioButton, b1f.d(22, 22.0f, (z4 ? 5 : 3) | 48, z4 ? 0 : 22, 13.0f, z4 ? 22 : 0, 0.0f));
                                        TextView textView = new TextView(activity2);
                                        hxb.X(textView, jwb.G6, null);
                                        zr8.w(textView, 1, 16.0f, 1, 1);
                                        textView.setSingleLine(true);
                                        textView.setGravity((jh6.a0 ? 5 : 3) | 16);
                                        boolean z5 = jh6.a0;
                                        jdVar.addView(textView, b1f.d(-1, -1.0f, (z5 ? 5 : 3) | 48, z5 ? 17 : 62, 0.0f, z5 ? 62 : 17, 0.0f));
                                        jdVarArr[i7] = jdVar;
                                        if (i7 == 0) {
                                            String M0 = jh6.M0(2131751559, null);
                                            Typeface typeface = Typeface.DEFAULT;
                                            textView.setText(M0);
                                            textView.setTypeface(typeface);
                                            jdVar.setContentDescription(M0);
                                            jdVar.invalidate();
                                        } else if (i7 == 1) {
                                            Typeface typeface2 = Typeface.SERIF;
                                            textView.setText("Serif");
                                            textView.setTypeface(typeface2);
                                            jdVar.setContentDescription("Serif");
                                            jdVar.invalidate();
                                        }
                                        ((RadioButton) jdVarArr[i7].b).a(i7 == oVar.a, false);
                                        jdVarArr[i7].setTag(Integer.valueOf(i7));
                                        jdVarArr[i7].setOnClickListener(new ut(oVar, b5));
                                        linearLayout.addView(jdVarArr[i7], b1f.o(-1, 50));
                                        i7++;
                                        b3 = 2;
                                    }
                                    i6.N = linearLayout;
                                    oVar.J = i6;
                                    oVar.Y(i6);
                                    break;
                                }
                            } else if (num.intValue() != 5) {
                                if (num.intValue() == 10 && (n6dVar = oVar.v0[0].F) != null && n6dVar.b() != null) {
                                    oVar.e(n6dVar.b(), null, 1);
                                    break;
                                }
                            } else if (oVar.v0[0].e() && oVar.v0[0].getWebView() != null) {
                                oVar.v0[0].getWebView().reload();
                                break;
                            }
                        } else {
                            boolean e3 = oVar.v0[0].e();
                            m[] mVarArr3 = oVar.v0;
                            if (!e3) {
                                TLRPC.WebPage webPage3 = mVarArr3[0].c.F;
                                if (webPage3 != null) {
                                    String str6 = webPage3.url;
                                    TL_iv.Page page = webPage3.cached_page;
                                    if (page != null) {
                                        file = page.local;
                                        str = str6;
                                        str2 = null;
                                    } else {
                                        str = str6;
                                        str2 = null;
                                        file = null;
                                    }
                                }
                            } else if (mVarArr3[0].getWebView() != null) {
                                str = oVar.v0[0].getWebView().getUrl();
                                str2 = oVar.v0[0].getWebView().getOpenURL();
                                file = null;
                            }
                            Activity activity3 = oVar.M;
                            if (activity3 != null && !activity3.isFinishing()) {
                                if (file != null) {
                                    String E = gf4.E(file);
                                    Pattern pattern = yq6.a;
                                    am.v2(file, null, ("diff".equalsIgnoreCase(E) || "patch".equalsIgnoreCase(E)) ? "text/x-diff" : "text/markdown", oVar.M, null, true);
                                    break;
                                } else if (str != null) {
                                    String K0 = am.K0(str2, true);
                                    String K02 = am.K0(str, true);
                                    du duVar = new du(oVar, str, z3 ? 1 : 0);
                                    qd qdVar = new qd(oVar, K02, K0, b3);
                                    if (!oVar.v0[0].e() || !li7.s1(oVar.Y).T2(K02) || li7.s1(oVar.Y).R2(true)) {
                                        duVar.run();
                                        break;
                                    } else {
                                        ck.l0(activity, null, str, true, new og2((Object) qdVar, (Object) duVar, (byte) (z2 ? 1 : 0)));
                                        break;
                                    }
                                }
                            }
                        }
                    }
                }
                break;
            case 3:
                m mVar2 = (m) obj3;
                Activity activity4 = (Activity) obj2;
                String str7 = (String) obj;
                if (!TextUtils.isEmpty(str7) && mVar2.getWebView() != null) {
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str7.trim());
                    am.c(spannableStringBuilder, 1, false, true);
                    URLSpan[] uRLSpanArr = (URLSpan[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), URLSpan.class);
                    int length = spannableStringBuilder.length();
                    int i9 = 0;
                    while (i3 < uRLSpanArr.length) {
                        length = Math.min(spannableStringBuilder.getSpanStart(uRLSpanArr[i3]), length);
                        i9 = Math.max(spannableStringBuilder.getSpanEnd(uRLSpanArr[i3]), i9);
                        i3++;
                    }
                    Pattern pattern2 = Utilities.a;
                    try {
                        uri = Uri.parse(str7);
                    } catch (Exception unused) {
                        uri = null;
                    }
                    if (uri == null || !TextUtils.equals(uri.getScheme(), "javascript")) {
                        if ((uRLSpanArr.length <= 0 || length != 0 || i9 <= 0) && (uri == null || uri.getScheme() == null)) {
                            hb.b(activity4, str7);
                            uw0 webView = mVar2.getWebView();
                            String str8 = q3a.a().b;
                            webView.loadUrl(str8 != null ? str8 + URLEncoder.encode(str7) : null);
                            break;
                        } else {
                            if (uri != null && uri.getScheme() == null && uri.getHost() == null && uri.getPath() != null) {
                                str7 = v11.x(uri, "https", null, uri.getEncodedPath(), "/");
                            }
                            mVar2.getWebView().loadUrl(str7);
                            break;
                        }
                    }
                }
                break;
            case 4:
                am.f3(new kx6(obj3, obj, obj2, (byte) 15));
                break;
            case 5:
                cs0 cs0Var = (cs0) obj3;
                hv0 hv0Var = (hv0) obj2;
                int[] iArr = (int[]) obj;
                cs0Var.getClass();
                boolean z6 = false;
                while (i3 < iArr.length) {
                    if (iArr[i3] == 0) {
                        z6 = true;
                    }
                    i3++;
                }
                cs0Var.d = true;
                cs0Var.e = true;
                cs0Var.j();
                Iterator it = cs0Var.f.iterator();
                while (it.hasNext()) {
                    ((Runnable) it.next()).run();
                }
                hv0Var.a(Boolean.TRUE, Boolean.valueOf(z6));
                break;
            case 6:
                cs0 cs0Var2 = (cs0) obj3;
                bk8 bk8Var = (bk8) obj2;
                int[] iArr2 = (int[]) obj;
                boolean z7 = false;
                while (i3 < iArr2.length) {
                    if (iArr2[i3] == 0) {
                        z7 = true;
                    }
                    i3++;
                }
                cs0Var2.d = z7;
                cs0Var2.e = z7;
                cs0Var2.j();
                Iterator it2 = cs0Var2.f.iterator();
                while (it2.hasNext()) {
                    ((Runnable) it2.next()).run();
                }
                if (bk8Var != null) {
                    bk8Var.run();
                    break;
                }
                break;
            case 7:
                ((File[]) obj3)[0] = (File) obj;
                ((mt0) obj2).run();
                break;
            case 8:
                ((ay0) obj3).d.E.D((String) obj2, (String) obj, false);
                break;
            case 9:
                hz0 hz0Var = (hz0) obj3;
                gz0 gz0Var = (gz0) obj2;
                e eVar = (e) obj;
                if (eVar != null) {
                    if ((eVar instanceof hw1) && (ws1Var = (hw1Var = (hw1) eVar).a0) != null) {
                        ws1Var.V();
                        hw1Var.a0.N0(true, false, true);
                    }
                    if (eVar.getContext() != null && eVar.getParentActivity() != null) {
                        fy0 fy0Var = new fy0(eVar.getContext(), eVar.getResourceProvider());
                        fy0Var.m0 = eVar.getParentActivity();
                        if (gz0Var != null && gz0Var.a != null) {
                            fy0Var.G0 = true;
                            boolean z8 = gz0Var.o;
                            fy0Var.X = z8;
                            if (z8) {
                                fy0Var.A(gz0Var.r, false);
                            }
                            if (gz0Var.n) {
                                i = gz0Var.q;
                            } else {
                                int i10 = gz0Var.p;
                                if (i10 < 0) {
                                    i10 = jwb.d6;
                                }
                                i = jwb.w0(i10, fy0Var.G);
                            }
                            fy0Var.y(i, gz0Var.n, false);
                            fy0Var.D(gz0Var.s, false);
                            fy0Var.H0 = gz0Var.j;
                            fy0Var.I0 = gz0Var.k;
                            boolean z9 = gz0Var.u;
                            fy0Var.y0 = z9;
                            xx0 xx0Var = fy0Var.E;
                            xx0Var.setIsBackButtonVisible(z9);
                            fy0Var.x.setAllowSwipes(gz0Var.l);
                            am.O3(fy0Var.Y.getBackButton(), fy0Var.y0 ? R.drawable.ic_ab_back : R.drawable.ic_close_white);
                            hr0 hr0Var = fy0Var.o0;
                            if (hr0Var != null) {
                                boolean z10 = fy0Var.y0;
                                hr0Var.L = z10;
                                hr0Var.M.d(z10);
                                hr0Var.invalidate();
                            }
                            fy0Var.t0 = gz0Var.y;
                            fy0Var.B0 = Boolean.valueOf(gz0Var.B);
                            fy0Var.C0 = gz0Var.C;
                            ft0 ft0Var = gz0Var.K;
                            fy0Var.D0 = ft0Var;
                            if (ft0Var != null) {
                                dt0 dt0Var = ft0Var.r;
                                SensorManager sensorManager = ft0Var.a;
                                if (ft0Var.l) {
                                    ft0Var.l = false;
                                    if (sensorManager != null) {
                                        Sensor sensor = ft0Var.b;
                                        if (sensor != null) {
                                            f = 0.721f;
                                            sensorManager.registerListener(ft0Var.n, sensor, ft0.a(ft0Var.c));
                                        } else {
                                            f = 0.721f;
                                        }
                                        Sensor sensor2 = ft0Var.d;
                                        if (sensor2 != null) {
                                            sensorManager.registerListener(ft0Var.p, sensor2, ft0.a(ft0Var.e));
                                        }
                                        Sensor sensor3 = ft0Var.g;
                                        if (sensor3 != null) {
                                            sensorManager.registerListener(dt0Var, sensor3, ft0.a(ft0Var.h));
                                        }
                                        Sensor sensor4 = ft0Var.f;
                                        if (sensor4 != null) {
                                            sensorManager.registerListener(dt0Var, sensor4, ft0.a(ft0Var.h));
                                        }
                                        Sensor sensor5 = ft0Var.i;
                                        if (sensor5 != null) {
                                            sensorManager.registerListener(ft0Var.t, sensor5, ft0.a(ft0Var.j));
                                        }
                                        jqVar = gz0Var.w;
                                        if (jqVar != null) {
                                            by0 by0Var = fy0Var.n0;
                                            int totalHeight = by0Var.getTotalHeight();
                                            by0Var.e = jqVar;
                                            gq0[] gq0VarArr = by0Var.f;
                                            iq0.b(gq0VarArr[0].l, (hq0) jqVar.c, false);
                                            iq0.b(gq0VarArr[1].l, (hq0) jqVar.d, false);
                                            by0Var.invalidate();
                                            if (totalHeight != by0Var.getTotalHeight() && by0Var.r != null) {
                                                int totalHeight2 = by0Var.getTotalHeight();
                                                Runnable runnable = by0Var.r;
                                                if (totalHeight < totalHeight2) {
                                                    am.g3(runnable, 200L);
                                                } else {
                                                    runnable.run();
                                                }
                                            }
                                            int i11 = jqVar.b;
                                            Paint paint = by0Var.a;
                                            by0Var.e.b = i11;
                                            paint.setColor(i11);
                                            by0Var.d.a(i11, true);
                                        }
                                        fy0Var.C(gz0Var.z, false, gz0Var.A);
                                        e8d e8dVar = gz0Var.a;
                                        fy0Var.I = e8dVar == null ? e8dVar.a : djc.t0;
                                        uw0Var = gz0Var.b;
                                        if (uw0Var == null) {
                                            uw0Var.onResume();
                                            xx0Var.L(fy0Var.I, gz0Var.b, gz0Var.d, gz0Var.f, gz0Var.e);
                                            boolean z11 = gz0Var.t || gz0Var.b.b;
                                            String str9 = gz0Var.x;
                                            xx0Var.e("setState(" + z11 + ", " + str9 + ")");
                                            xx0Var.O = z11;
                                            xx0Var.b = str9;
                                            if (jwb.I.o() != gz0Var.D) {
                                                xx0Var.w();
                                            }
                                        } else {
                                            e8dVar.q = null;
                                            e8dVar.r = 0L;
                                        }
                                        fy0Var.x(eVar, gz0Var.a);
                                        fy0Var.d0 = gz0Var.v;
                                        if (gz0Var.G) {
                                            fy0Var.X0 = true;
                                            fy0Var.j();
                                            yw ywVar = fy0Var.Z0;
                                            String r2 = fy0Var.o() ? fy0Var.x0.e : rjc.r(li7.s1(fy0Var.I).X1(Long.valueOf(fy0Var.J)));
                                            String str10 = gz0Var.H;
                                            fy0Var.Y0 = str10;
                                            ywVar.a(r2, str10);
                                            yw ywVar2 = fy0Var.Z0;
                                            Paint paint2 = fy0Var.R;
                                            ywVar2.b(am.B(paint2.getColor()) <= f, false);
                                            fy0Var.Z0.setBackgroundColor(paint2.getColor());
                                            fy0Var.Z0.setVisibility(0);
                                            fy0Var.Z0.setAlpha(1.0f);
                                        }
                                        fy0Var.t(gz0Var.L);
                                        hz0Var.h(hz0Var.x, gz0Var, false);
                                        fy0Var.show();
                                        break;
                                    }
                                }
                            }
                            f = 0.721f;
                            jqVar = gz0Var.w;
                            if (jqVar != null) {
                            }
                            fy0Var.C(gz0Var.z, false, gz0Var.A);
                            e8d e8dVar2 = gz0Var.a;
                            fy0Var.I = e8dVar2 == null ? e8dVar2.a : djc.t0;
                            uw0Var = gz0Var.b;
                            if (uw0Var == null) {
                            }
                            fy0Var.x(eVar, gz0Var.a);
                            fy0Var.d0 = gz0Var.v;
                            if (gz0Var.G) {
                            }
                            fy0Var.t(gz0Var.L);
                            hz0Var.h(hz0Var.x, gz0Var, false);
                            fy0Var.show();
                        }
                    }
                }
                break;
            case 10:
                mz0 mz0Var = (mz0) obj2;
                ((gz0) obj3).m = (Bitmap) obj;
                mz0Var.d().setDrawingFromOverlay(false);
                mz0Var.release();
                break;
            case 11:
                oz0 oz0Var = (oz0) obj2;
                pz0 pz0Var = (pz0) ((lz0) obj3).q;
                if (((Boolean) obj).booleanValue()) {
                    oz0Var.a(1.0f);
                    if (pz0Var.a.getTabs().isEmpty()) {
                        pz0Var.a(false);
                        break;
                    }
                } else {
                    oz0Var.a(0.0f);
                    break;
                }
                break;
            case 12:
                View view = (View) obj3;
                t51 t51Var = (t51) obj2;
                Runnable runnable2 = (Runnable) obj;
                if (view != null) {
                    view.requestFocus();
                }
                am.w1(t51Var);
                am.g3(runnable2, 80L);
                break;
            case 13:
                qd1 qd1Var = (qd1) obj3;
                vd1 vd1Var = (vd1) obj2;
                Boolean bool = (Boolean) obj;
                qd1Var.a.k(bool.booleanValue());
                qd1Var.f(bool.booleanValue() ? vd1Var : null);
                break;
            case 14:
                fi1 fi1Var = (fi1) obj3;
                xkc xkcVar = (xkc) obj2;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj;
                boolean startsWith = tL_error.text.startsWith("FLOOD_WAIT");
                String str11 = tL_error.text;
                if (startsWith) {
                    fi1Var.f = Utilities.z(str11).intValue();
                } else if (str11.startsWith("BOOSTS_EMPTY")) {
                    fi1Var.b = true;
                }
                fi1Var.a = false;
                xkcVar.a(fi1Var);
                break;
            case 15:
                fj1 fj1Var = (fj1) obj3;
                TLRPC.Chat chat = (TLRPC.Chat) obj2;
                TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = (TL_stories.TL_premium_boostsStatus) obj;
                fj1Var.c = tL_premium_boostsStatus;
                if (tL_premium_boostsStatus != null) {
                    int i12 = tL_premium_boostsStatus.level;
                    fj1Var.b = i12;
                    if (chat != null) {
                        chat.flags |= 1024;
                        chat.level = i12;
                    }
                }
                fj1Var.f1(true);
                l61 l61Var = fj1Var.Q;
                if (l61Var != null) {
                    l61Var.setLoading(false);
                    break;
                }
                break;
            case 16:
                wi1 wi1Var = (wi1) obj3;
                bi7 bi7Var = (bi7) obj2;
                View view2 = (View) obj;
                if (view2 instanceof vi1) {
                    vi1 vi1Var = (vi1) view2;
                    vi1Var.setBackgroundColor(jwb.w0(jwb.d6, wi1Var.a));
                    wi1Var.b.getClass();
                    int S4 = RecyclerView.S(view2);
                    if (bi7Var != null) {
                        ArrayList arrayList = bi7Var.c;
                        if (S4 >= 0 && S4 < arrayList.size()) {
                            vi1Var.a((ai7) arrayList.get(S4));
                        }
                    }
                    view2.invalidate();
                    break;
                }
                break;
            case 17:
                da6 da6Var = (da6) obj2;
                da6Var.m1((fi1) obj);
                ((sk1) obj3).m0.showDialog(da6Var);
                break;
            case 18:
                ((hw1) obj3).Q9((jj5[]) obj2, (uz5) obj);
                break;
            case 19:
                hw1 hw1Var2 = (hw1) obj3;
                hw1Var2.getClass();
                TLRPC.TL_messages_sendQuickReplyMessages tL_messages_sendQuickReplyMessages = new TLRPC.TL_messages_sendQuickReplyMessages();
                tL_messages_sendQuickReplyMessages.peer = hw1Var2.getMessagesController().j1(hw1Var2.l6);
                tL_messages_sendQuickReplyMessages.shortcut_id = ((y89) obj2).a;
                hw1Var2.getConnectionsManager().sendRequest(tL_messages_sendQuickReplyMessages, null);
                ws1 ws1Var2 = hw1Var2.a0;
                if (ws1Var2 != null) {
                    ws1Var2.setFieldText(null);
                    break;
                }
                break;
            case 20:
                hw1 hw1Var3 = (hw1) obj3;
                hw1Var3.getClass();
                gfa b6 = gfa.b((String) obj2, hw1Var3.l6, hw1Var3.F5, hw1Var3.m4, null, false, null, null, null, true, 0, 0, null, false);
                b6.K = hw1Var3.Y6();
                b6.Q = ((Long) obj).longValue();
                b6.R = hw1Var3.k7();
                b6.T = hw1Var3.y5;
                hw1Var3.getSendMessagesHelper().q0(b6);
                hw1Var3.a0.setFieldText("");
                hw1Var3.E7(false);
                break;
            case 21:
                hw1 hw1Var4 = (hw1) obj3;
                TLRPC.BotInlineResult botInlineResult = (TLRPC.BotInlineResult) obj2;
                Long l = (Long) obj;
                if (hw1Var4.g4 == 1) {
                    ck.I(hw1Var4.getParentActivity(), hw1Var4.l6, new bf((Object) hw1Var4, (Object) botInlineResult, (Object) l, (byte) 12), hw1Var4.Ha);
                    break;
                } else {
                    hw1Var4.Ab(botInlineResult, true, 0, l.longValue());
                    break;
                }
            case 22:
                hw1 hw1Var5 = (hw1) obj3;
                ce[] ceVarArr = (ce[]) obj2;
                TL_stats.TL_statsPollStats tL_statsPollStats = (TL_stats.TL_statsPollStats) obj;
                try {
                    ceVarArr[0].dismiss();
                } catch (Throwable unused2) {
                }
                ceVarArr[0] = null;
                if (tL_statsPollStats != null) {
                    if (tL_statsPollStats.votes_graph instanceof TL_stats.TL_statsGraphError) {
                        ku2.u(null, 2131746815, m41.b0(hw1Var5), R.raw.timer_toast, 24);
                        break;
                    } else {
                        new dq8(hw1Var5.getParentActivity(), hw1Var5.Ha, tL_statsPollStats).show();
                        break;
                    }
                }
                break;
            case 23:
                hw1 hw1Var6 = (hw1) obj3;
                ca7 ca7Var = (ca7) obj2;
                TLRPC.SuggestedPost c = ((pc7) obj).c();
                if (ca7Var != null && ca7Var.k != null) {
                    hw1Var6.getMessagesController().e(ca7Var, c);
                    break;
                }
                break;
            case 24:
                ((hw1) obj3).hc = true;
                ((ek1) obj2).run();
                break;
            case 25:
                y89 y89Var = (y89) obj2;
                String str12 = (String) obj;
                hw1 hw1Var7 = ((yr1) obj3).b;
                if (y89Var != null) {
                    i2 = ((e) hw1Var7).currentAccount;
                    z89.f(i2).k(y89Var.a, str12);
                }
                hw1Var7.f4 = str12;
                hw1Var7.p1.setTitle(str12);
                break;
            case 26:
                ca7 ca7Var2 = (ca7) obj2;
                Long l2 = (Long) obj;
                hw1 hw1Var8 = ((rv1) obj3).a;
                if (hw1Var8.s5()) {
                    gfa b7 = gfa.b(ca7Var2.C0(), hw1Var8.l6, hw1Var8.F5, hw1Var8.m4, null, false, null, null, null, true, 0, 0, null, false);
                    b7.K = hw1Var8.Y6();
                    b7.W = l2.longValue();
                    hw1Var8.getSendMessagesHelper().q0(b7);
                    break;
                }
                break;
            case 27:
                td2 td2Var = (td2) obj2;
                hw1 hw1Var9 = ((rv1) obj3).a;
                if (((Boolean) obj).booleanValue()) {
                    while (i3 < hw1Var9.A0.getChildCount()) {
                        View childAt = hw1Var9.A0.getChildAt(i3);
                        if (childAt instanceof td2) {
                            td2 td2Var2 = (td2) childAt;
                            if (td2Var2.getMessageObject() != null && td2Var2.getMessageObject().p4()) {
                                td2Var2.M3();
                            }
                        }
                        i3++;
                    }
                    break;
                } else {
                    if (td2Var.getMessageObject() != null) {
                        td2Var.getMessageObject().t2 = Boolean.FALSE;
                    }
                    td2Var.M3();
                    break;
                }
                break;
            case 28:
                rv1 rv1Var = (rv1) obj3;
                y0 y0Var = (y0) obj2;
                boolean booleanValue = ((Boolean) obj).booleanValue();
                hw1 hw1Var10 = rv1Var.a;
                if (booleanValue) {
                    hw1Var10.getMessagesController().T4(true);
                    m41.b0(hw1Var10).P(R.raw.chats_infotip, am.G2(am.Q2(jh6.M0(2131745224, null), -1, 2, new av1(rv1Var, b2), null), true)).k(true);
                    y0Var.a(Boolean.TRUE);
                    break;
                } else {
                    m41.b0(hw1Var10).I(R.raw.error, jh6.M0(2131754296, null), jh6.M0(2131754297, null)).j();
                    break;
                }
            default:
                TLRPC.Message message = (TLRPC.Message) obj2;
                ((rv1) obj3).a.getMessagesController().t(message.id, -1, fi3.n(message.peer_id), (String) obj, true);
                break;
        }
    }
}
