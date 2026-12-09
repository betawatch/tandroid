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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class y0 implements glc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ y0(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    /* JADX WARN: Removed duplicated region for block: B:190:0x0493  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x04ec  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x04f7  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x0561  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x054e  */
    /* JADX WARN: Removed duplicated region for block: B:226:0x04ef  */
    @Override // glc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj) {
        TLRPC.Document document;
        x6d x6dVar;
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
        vw0 vw0Var;
        kw1 kw1Var;
        ys1 ys1Var;
        int i2;
        byte b = this.a;
        byte b2 = 16;
        byte b3 = 8;
        byte b4 = 2;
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
                        z0Var.h.k(ws5.b(document), "24_24", ws5.c(hf4.x(document.thumbs, 24, false, null, false), document), "24_24", dy3.g(str5), null);
                        break;
                    }
                }
                break;
            case 1:
                yd ydVar = (yd) obj3;
                Float f2 = (Float) obj;
                if (ydVar.n == ((ValueAnimator[]) obj2)[0]) {
                    wd wdVar = ydVar.k;
                    float floatValue = f2.floatValue();
                    if (wdVar.b != floatValue) {
                        wdVar.b = floatValue;
                        wdVar.invalidate();
                    }
                    de deVar = ydVar.o;
                    qm0 qm0Var = deVar.E0;
                    if (qm0Var != null) {
                        qm0Var.updateColors();
                        deVar.Y0.invalidate();
                        break;
                    }
                }
                break;
            case 2:
                o oVar = (o) obj3;
                Activity activity = (Activity) obj2;
                Integer num = (Integer) obj;
                px pxVar = oVar.L;
                kd[] kdVarArr = oVar.U0;
                if ((!oVar.v0[0].b() || oVar.v0[0].c.F != null) && oVar.M != null) {
                    if (num.intValue() == 1) {
                        tu tuVar = oVar.i0;
                        int M = bm.M(56.0f);
                        oVar.K0 = M;
                        tuVar.setHeight(M);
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
                        oVar.Y(new nma(oVar.M, null, r, false, r, false, bm.B(oVar.i0.getBackgroundColor()) < 0.721f ? new g83() : null));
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
                        o.c(str3, oVar.Y, frameLayout, pxVar, null);
                        break;
                    } else if (num.intValue() == 7) {
                        jh0 jh0Var = new jh0();
                        jh0Var.a = true;
                        e S = LaunchActivity.S();
                        if (S != null) {
                            S.showAsSheet(new ln0(pxVar != null ? new wt(oVar, b4) : null, new tt(oVar, b4)), jh0Var);
                            break;
                        }
                    } else {
                        byte b5 = 3;
                        if (num.intValue() == 8) {
                            jh0 jh0Var2 = new jh0();
                            jh0Var2.a = true;
                            e S2 = LaunchActivity.S();
                            if (S2 != null) {
                                S2.showAsSheet(new bm5(pxVar != null ? new wt(oVar, b5) : null, new tt(oVar, b5)), jh0Var2);
                                break;
                            }
                        } else if (num.intValue() == 9) {
                            if (oVar.v0[0].getWebView() != null) {
                                oVar.v0[0].getWebView().goForward();
                                break;
                            }
                        } else if (num.intValue() != 3) {
                            byte b6 = 4;
                            if (num.intValue() == 4) {
                                if (oVar.v0[0].e()) {
                                    e S3 = LaunchActivity.S();
                                    if (S3 != null) {
                                        jh0 jh0Var3 = new jh0();
                                        jh0Var3.a = true;
                                        S3.showAsSheet(new p6d(new tt(oVar, b5)), jh0Var3);
                                        break;
                                    }
                                } else {
                                    vy0 i6 = js8.i(oVar.M, false, 1, null);
                                    i6.t0 = false;
                                    LinearLayout linearLayout = new LinearLayout(oVar.M);
                                    linearLayout.setPadding(0, 0, 0, bm.M(4.0f));
                                    linearLayout.setOrientation(1);
                                    zk5 zk5Var = new zk5(oVar.M, (iwb) null);
                                    zk5Var.setText(kh6.M0(2131750562, null));
                                    linearLayout.addView(zk5Var, k1f.t(-2, -2, 51, 3, 1, 3, 0));
                                    linearLayout.addView(new yx(oVar, oVar.M), k1f.t(-1, -2, 51, 3, 0, 3, 0));
                                    zk5 zk5Var2 = new zk5(oVar.M, (iwb) null);
                                    zk5Var2.setText(kh6.M0(2131750557, null));
                                    linearLayout.addView(zk5Var2, k1f.t(-2, -2, 51, 3, 4, 3, 2));
                                    int i7 = 0;
                                    while (i7 < b4) {
                                        Activity activity2 = oVar.M;
                                        kd kdVar = new kd((Context) activity2, (byte) (z ? 1 : 0));
                                        byte b7 = b2;
                                        int i8 = nwb.i6;
                                        pg0 f0 = nwb.f0(nwb.x0(null, i8, false), b4, -1);
                                        hxb M2 = lxb.M(i8);
                                        kdVar.setBackground(f0);
                                        lxb.j(kdVar, f0, null, M2, null);
                                        RadioButton radioButton = new RadioButton(activity2);
                                        kdVar.b = radioButton;
                                        radioButton.setSize(bm.M(20.0f));
                                        lxb.O(radioButton, nwb.D5, nwb.E5, null);
                                        boolean z4 = kh6.a0;
                                        kdVar.addView(radioButton, k1f.d(22, 22.0f, (z4 ? 5 : 3) | 48, z4 ? 0 : 22, 13.0f, z4 ? 22 : 0, 0.0f));
                                        TextView textView = new TextView(activity2);
                                        lxb.X(textView, nwb.G6, null);
                                        js8.w(textView, 1, 16.0f, 1, 1);
                                        textView.setSingleLine(true);
                                        textView.setGravity((kh6.a0 ? 5 : 3) | 16);
                                        boolean z5 = kh6.a0;
                                        kdVar.addView(textView, k1f.d(-1, -1.0f, (z5 ? 5 : 3) | 48, z5 ? 17 : 62, 0.0f, z5 ? 62 : 17, 0.0f));
                                        kdVarArr[i7] = kdVar;
                                        if (i7 == 0) {
                                            String M0 = kh6.M0(2131751558, null);
                                            Typeface typeface = Typeface.DEFAULT;
                                            textView.setText(M0);
                                            textView.setTypeface(typeface);
                                            kdVar.setContentDescription(M0);
                                            kdVar.invalidate();
                                        } else if (i7 == 1) {
                                            Typeface typeface2 = Typeface.SERIF;
                                            textView.setText("Serif");
                                            textView.setTypeface(typeface2);
                                            kdVar.setContentDescription("Serif");
                                            kdVar.invalidate();
                                        }
                                        ((RadioButton) kdVarArr[i7].b).a(i7 == oVar.a, false);
                                        kdVarArr[i7].setTag(Integer.valueOf(i7));
                                        kdVarArr[i7].setOnClickListener(new ut(oVar, b6));
                                        linearLayout.addView(kdVarArr[i7], k1f.o(-1, 50));
                                        i7++;
                                        b2 = b7;
                                        b4 = 2;
                                    }
                                    i6.N = linearLayout;
                                    oVar.J = i6;
                                    oVar.Y(i6);
                                    break;
                                }
                            } else if (num.intValue() != 5) {
                                if (num.intValue() == 10 && (x6dVar = oVar.v0[0].F) != null && x6dVar.b() != null) {
                                    oVar.e(x6dVar.b(), null, 1);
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
                                    String E = hf4.E(file);
                                    Pattern pattern = zq6.a;
                                    bm.v2(file, null, ("diff".equalsIgnoreCase(E) || "patch".equalsIgnoreCase(E)) ? "text/x-diff" : "text/markdown", oVar.M, null, true);
                                    break;
                                } else if (str != null) {
                                    String K0 = bm.K0(str2, true);
                                    String K02 = bm.K0(str, true);
                                    du duVar = new du(oVar, str, z3 ? 1 : 0);
                                    rd rdVar = new rd(oVar, K02, K0, b4);
                                    if (!oVar.v0[0].e() || !xi7.s1(oVar.Y).T2(K02) || xi7.s1(oVar.Y).R2(true)) {
                                        duVar.run();
                                        break;
                                    } else {
                                        dk.l0(activity, null, str, true, new pg2((Object) rdVar, (Object) duVar, (byte) (z2 ? 1 : 0)));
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
                    bm.c(spannableStringBuilder, 1, false, true);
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
                            ib.b(activity4, str7);
                            vw0 webView = mVar2.getWebView();
                            String str8 = z3a.a().b;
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
                bm.f3(new wx6((xi0) obj3, (String) obj, (Runnable) obj2, b2));
                break;
            case 5:
                bs0 bs0Var = (bs0) obj3;
                hv0 hv0Var = (hv0) obj2;
                int[] iArr = (int[]) obj;
                bs0Var.getClass();
                boolean z6 = false;
                while (i3 < iArr.length) {
                    if (iArr[i3] == 0) {
                        z6 = true;
                    }
                    i3++;
                }
                bs0Var.d = true;
                bs0Var.e = true;
                bs0Var.j();
                Iterator it = bs0Var.f.iterator();
                while (it.hasNext()) {
                    ((Runnable) it.next()).run();
                }
                hv0Var.a(Boolean.TRUE, Boolean.valueOf(z6));
                break;
            case 6:
                bs0 bs0Var2 = (bs0) obj3;
                kk8 kk8Var = (kk8) obj2;
                int[] iArr2 = (int[]) obj;
                boolean z7 = false;
                while (i3 < iArr2.length) {
                    if (iArr2[i3] == 0) {
                        z7 = true;
                    }
                    i3++;
                }
                bs0Var2.d = z7;
                bs0Var2.e = z7;
                bs0Var2.j();
                Iterator it2 = bs0Var2.f.iterator();
                while (it2.hasNext()) {
                    ((Runnable) it2.next()).run();
                }
                if (kk8Var != null) {
                    kk8Var.run();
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
                    if ((eVar instanceof kw1) && (ys1Var = (kw1Var = (kw1) eVar).a0) != null) {
                        ys1Var.V();
                        kw1Var.a0.N0(true, false, true);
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
                                    i10 = nwb.d6;
                                }
                                i = nwb.w0(i10, fy0Var.G);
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
                            bm.O3(fy0Var.Y.getBackButton(), fy0Var.y0 ? R.drawable.ic_ab_back : R.drawable.ic_close_white);
                            gr0 gr0Var = fy0Var.o0;
                            if (gr0Var != null) {
                                boolean z10 = fy0Var.y0;
                                gr0Var.L = z10;
                                gr0Var.M.d(z10);
                                gr0Var.invalidate();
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
                                            fq0[] fq0VarArr = by0Var.f;
                                            hq0.b(fq0VarArr[0].l, (gq0) jqVar.c, false);
                                            hq0.b(fq0VarArr[1].l, (gq0) jqVar.d, false);
                                            by0Var.invalidate();
                                            if (totalHeight != by0Var.getTotalHeight() && by0Var.r != null) {
                                                int totalHeight2 = by0Var.getTotalHeight();
                                                Runnable runnable = by0Var.r;
                                                if (totalHeight < totalHeight2) {
                                                    bm.g3(runnable, 200L);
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
                                        n8d n8dVar = gz0Var.a;
                                        fy0Var.I = n8dVar == null ? n8dVar.a : njc.t0;
                                        vw0Var = gz0Var.b;
                                        if (vw0Var == null) {
                                            vw0Var.onResume();
                                            xx0Var.L(fy0Var.I, gz0Var.b, gz0Var.d, gz0Var.f, gz0Var.e);
                                            boolean z11 = gz0Var.t || gz0Var.b.b;
                                            String str9 = gz0Var.x;
                                            xx0Var.e("setState(" + z11 + ", " + str9 + ")");
                                            xx0Var.O = z11;
                                            xx0Var.b = str9;
                                            if (nwb.I.o() != gz0Var.D) {
                                                xx0Var.w();
                                            }
                                        } else {
                                            n8dVar.q = null;
                                            n8dVar.r = 0L;
                                        }
                                        fy0Var.x(eVar, gz0Var.a);
                                        fy0Var.d0 = gz0Var.v;
                                        if (gz0Var.G) {
                                            fy0Var.X0 = true;
                                            fy0Var.j();
                                            zw zwVar = fy0Var.Z0;
                                            String r2 = fy0Var.o() ? fy0Var.x0.e : bkc.r(xi7.s1(fy0Var.I).X1(Long.valueOf(fy0Var.J)));
                                            String str10 = gz0Var.H;
                                            fy0Var.Y0 = str10;
                                            zwVar.a(r2, str10);
                                            zw zwVar2 = fy0Var.Z0;
                                            Paint paint2 = fy0Var.R;
                                            zwVar2.b(bm.B(paint2.getColor()) <= f, false);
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
                            n8d n8dVar2 = gz0Var.a;
                            fy0Var.I = n8dVar2 == null ? n8dVar2.a : njc.t0;
                            vw0Var = gz0Var.b;
                            if (vw0Var == null) {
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
                bm.w1(t51Var);
                bm.g3(runnable2, 80L);
                break;
            case 13:
                qd1 qd1Var = (qd1) obj3;
                vd1 vd1Var = (vd1) obj2;
                Boolean bool = (Boolean) obj;
                qd1Var.a.j(bool.booleanValue());
                qd1Var.f(bool.booleanValue() ? vd1Var : null);
                break;
            case 14:
                hi1 hi1Var = (hi1) obj3;
                glc glcVar = (glc) obj2;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj;
                boolean startsWith = tL_error.text.startsWith("FLOOD_WAIT");
                String str11 = tL_error.text;
                if (startsWith) {
                    hi1Var.f = Utilities.z(str11).intValue();
                } else if (str11.startsWith("BOOSTS_EMPTY")) {
                    hi1Var.b = true;
                }
                hi1Var.a = false;
                glcVar.a(hi1Var);
                break;
            case 15:
                hj1 hj1Var = (hj1) obj3;
                TLRPC.Chat chat = (TLRPC.Chat) obj2;
                TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = (TL_stories.TL_premium_boostsStatus) obj;
                hj1Var.c = tL_premium_boostsStatus;
                if (tL_premium_boostsStatus != null) {
                    int i12 = tL_premium_boostsStatus.level;
                    hj1Var.b = i12;
                    if (chat != null) {
                        chat.flags |= 1024;
                        chat.level = i12;
                    }
                }
                hj1Var.e1(true);
                l61 l61Var = hj1Var.Q;
                if (l61Var != null) {
                    l61Var.setLoading(false);
                    break;
                }
                break;
            case 16:
                yi1 yi1Var = (yi1) obj3;
                oi7 oi7Var = (oi7) obj2;
                View view2 = (View) obj;
                if (view2 instanceof xi1) {
                    xi1 xi1Var = (xi1) view2;
                    xi1Var.setBackgroundColor(nwb.w0(nwb.d6, yi1Var.a));
                    yi1Var.b.getClass();
                    int S4 = RecyclerView.S(view2);
                    if (oi7Var != null) {
                        ArrayList arrayList = oi7Var.c;
                        if (S4 >= 0 && S4 < arrayList.size()) {
                            xi1Var.a((ni7) arrayList.get(S4));
                        }
                    }
                    view2.invalidate();
                    break;
                }
                break;
            case 17:
                fa6 fa6Var = (fa6) obj2;
                fa6Var.m1((hi1) obj);
                ((vk1) obj3).m0.showDialog(fa6Var);
                break;
            case 18:
                ((kw1) obj3).P9((kj5[]) obj2, (wz5) obj);
                break;
            case 19:
                kw1 kw1Var2 = (kw1) obj3;
                kw1Var2.getClass();
                TLRPC.TL_messages_sendQuickReplyMessages tL_messages_sendQuickReplyMessages = new TLRPC.TL_messages_sendQuickReplyMessages();
                tL_messages_sendQuickReplyMessages.peer = kw1Var2.getMessagesController().j1(kw1Var2.l6);
                tL_messages_sendQuickReplyMessages.shortcut_id = ((h99) obj2).a;
                kw1Var2.getConnectionsManager().sendRequest(tL_messages_sendQuickReplyMessages, null);
                ys1 ys1Var2 = kw1Var2.a0;
                if (ys1Var2 != null) {
                    ys1Var2.setFieldText(null);
                    break;
                }
                break;
            case 20:
                kw1 kw1Var3 = (kw1) obj3;
                kw1Var3.getClass();
                ofa b8 = ofa.b((String) obj2, kw1Var3.l6, kw1Var3.F5, kw1Var3.m4, null, false, null, null, null, true, 0, 0, null, false);
                b8.K = kw1Var3.X6();
                b8.Q = ((Long) obj).longValue();
                b8.R = kw1Var3.j7();
                b8.T = kw1Var3.y5;
                kw1Var3.getSendMessagesHelper().q0(b8);
                kw1Var3.a0.setFieldText("");
                kw1Var3.D7(false);
                break;
            case 21:
                kw1 kw1Var4 = (kw1) obj3;
                TLRPC.BotInlineResult botInlineResult = (TLRPC.BotInlineResult) obj2;
                Long l = (Long) obj;
                if (kw1Var4.g4 == 1) {
                    dk.I(kw1Var4.getParentActivity(), kw1Var4.l6, new cf((Object) kw1Var4, (Object) botInlineResult, (Object) l, (byte) 12), kw1Var4.Da);
                    break;
                } else {
                    kw1Var4.zb(botInlineResult, true, 0, l.longValue());
                    break;
                }
            case 22:
                kw1 kw1Var5 = (kw1) obj3;
                de[] deVarArr = (de[]) obj2;
                TL_stats.TL_statsPollStats tL_statsPollStats = (TL_stats.TL_statsPollStats) obj;
                try {
                    deVarArr[0].dismiss();
                } catch (Throwable unused2) {
                }
                deVarArr[0] = null;
                if (tL_statsPollStats != null) {
                    if (tL_statsPollStats.votes_graph instanceof TL_stats.TL_statsGraphError) {
                        lu2.u(null, 2131746823, m41.b0(kw1Var5), R.raw.timer_toast, 24);
                        break;
                    } else {
                        new nq8(kw1Var5.getParentActivity(), kw1Var5.Da, tL_statsPollStats).show();
                        break;
                    }
                }
                break;
            case 23:
                kw1 kw1Var6 = (kw1) obj3;
                pa7 pa7Var = (pa7) obj2;
                TLRPC.SuggestedPost c = ((bd7) obj).c();
                if (pa7Var != null && pa7Var.k != null) {
                    kw1Var6.getMessagesController().e(pa7Var, c);
                    break;
                }
                break;
            case 24:
                ((kw1) obj3).dc = true;
                ((hk1) obj2).run();
                break;
            case 25:
                h99 h99Var = (h99) obj2;
                String str12 = (String) obj;
                kw1 kw1Var7 = ((as1) obj3).b;
                if (h99Var != null) {
                    i2 = ((e) kw1Var7).currentAccount;
                    i99.f(i2).k(h99Var.a, str12);
                }
                kw1Var7.f4 = str12;
                kw1Var7.p1.setTitle(str12);
                break;
            case 26:
                pa7 pa7Var2 = (pa7) obj2;
                Long l2 = (Long) obj;
                kw1 kw1Var8 = ((uv1) obj3).a;
                if (kw1Var8.r5()) {
                    ofa b9 = ofa.b(pa7Var2.C0(), kw1Var8.l6, kw1Var8.F5, kw1Var8.m4, null, false, null, null, null, true, 0, 0, null, false);
                    b9.K = kw1Var8.X6();
                    b9.W = l2.longValue();
                    kw1Var8.getSendMessagesHelper().q0(b9);
                    break;
                }
                break;
            case 27:
                vd2 vd2Var = (vd2) obj2;
                kw1 kw1Var9 = ((uv1) obj3).a;
                if (((Boolean) obj).booleanValue()) {
                    while (i3 < kw1Var9.A0.getChildCount()) {
                        View childAt = kw1Var9.A0.getChildAt(i3);
                        if (childAt instanceof vd2) {
                            vd2 vd2Var2 = (vd2) childAt;
                            if (vd2Var2.getMessageObject() != null && vd2Var2.getMessageObject().p4()) {
                                vd2Var2.I3();
                            }
                        }
                        i3++;
                    }
                    break;
                } else {
                    if (vd2Var.getMessageObject() != null) {
                        vd2Var.getMessageObject().t2 = Boolean.FALSE;
                    }
                    vd2Var.I3();
                    break;
                }
                break;
            case 28:
                uv1 uv1Var = (uv1) obj3;
                y0 y0Var = (y0) obj2;
                boolean booleanValue = ((Boolean) obj).booleanValue();
                kw1 kw1Var10 = uv1Var.a;
                if (booleanValue) {
                    kw1Var10.getMessagesController().T4(true);
                    m41.b0(kw1Var10).P(R.raw.chats_infotip, bm.G2(bm.Q2(kh6.M0(2131745238, null), -1, 2, new dv1(uv1Var, b3), null), true)).k(true);
                    y0Var.a(Boolean.TRUE);
                    break;
                } else {
                    m41.b0(kw1Var10).I(R.raw.error, kh6.M0(2131754296, null), kh6.M0(2131754297, null)).j();
                    break;
                }
            default:
                TLRPC.Message message = (TLRPC.Message) obj2;
                ((uv1) obj3).a.getMessagesController().t(message.id, -1, gi3.n(message.peer_id), (String) obj, true);
                break;
        }
    }
}
