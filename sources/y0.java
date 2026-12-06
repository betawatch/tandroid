// default package

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.hardware.Sensor;
import android.hardware.SensorManager;
import android.net.Uri;
import android.text.Editable;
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
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.RadioButton;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.m;
import org.telegram.ui.o;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class y0 implements mkc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ y0(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    /* JADX WARN: Removed duplicated region for block: B:198:0x04b3  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x050c  */
    /* JADX WARN: Removed duplicated region for block: B:212:0x0517  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x0581  */
    /* JADX WARN: Removed duplicated region for block: B:233:0x056e  */
    /* JADX WARN: Removed duplicated region for block: B:234:0x050f  */
    @Override // mkc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj) {
        TLRPC.Document document;
        d6d d6dVar;
        String str;
        String str2;
        File file;
        String str3;
        FrameLayout frameLayout;
        String str4;
        Uri uri;
        int i;
        float f;
        cq cqVar;
        qw0 qw0Var;
        gw1 gw1Var;
        ts1 ts1Var;
        int i2;
        byte b = this.a;
        byte b2 = 16;
        byte b3 = 8;
        byte b4 = 2;
        int i3 = 0;
        boolean z = true;
        boolean z2 = true;
        boolean z3 = true;
        boolean z4 = true;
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
                        z0Var.h.k(sr5.b(document), "24_24", sr5.c(df4.x(document.thumbs, 24, false, null, false), document), "24_24", yx3.g(str5), null);
                        break;
                    }
                }
                break;
            case 1:
                o oVar = (o) obj3;
                Activity activity = (Activity) obj2;
                Integer num = (Integer) obj;
                kx kxVar = oVar.L;
                ld[] ldVarArr = oVar.U0;
                if ((!oVar.v0[0].b() || oVar.v0[0].c.F != null) && oVar.M != null) {
                    if (num.intValue() == 1) {
                        ou ouVar = oVar.i0;
                        int M = ul.M(56.0f);
                        oVar.K0 = M;
                        ouVar.setHeight(M);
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
                        String r = uw0.r(str4);
                        oVar.Y(new qla(oVar.M, null, r, false, r, false, ul.B(oVar.i0.getBackgroundColor()) < 0.721f ? new b83() : null));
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
                        o.c(str3, oVar.Y, frameLayout, kxVar, null);
                        break;
                    } else if (num.intValue() == 7) {
                        eh0 eh0Var = new eh0();
                        eh0Var.a = true;
                        e S = LaunchActivity.S();
                        if (S != null) {
                            S.showAsSheet(new gn0(kxVar != null ? new qt(oVar, b4) : null, new nt(oVar, b4)), eh0Var);
                            break;
                        }
                    } else {
                        byte b5 = 3;
                        if (num.intValue() == 8) {
                            eh0 eh0Var2 = new eh0();
                            eh0Var2.a = true;
                            e S2 = LaunchActivity.S();
                            if (S2 != null) {
                                S2.showAsSheet(new xk5(kxVar != null ? new qt(oVar, b5) : null, new nt(oVar, b5)), eh0Var2);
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
                                        eh0 eh0Var3 = new eh0();
                                        eh0Var3.a = true;
                                        S3.showAsSheet(new w5d(new nt(oVar, b5)), eh0Var3);
                                        break;
                                    }
                                } else {
                                    qy0 i6 = er8.i(oVar.M, false, 1, null);
                                    i6.t0 = false;
                                    LinearLayout linearLayout = new LinearLayout(oVar.M);
                                    linearLayout.setPadding(0, 0, 0, ul.M(4.0f));
                                    linearLayout.setOrientation(1);
                                    vj5 vj5Var = new vj5(oVar.M, (nvb) null);
                                    vj5Var.setText(fg6.M0(2131750562, null));
                                    linearLayout.addView(vj5Var, n0f.t(-2, -2, 51, 3, 1, 3, 0));
                                    linearLayout.addView(new tx(oVar, oVar.M), n0f.t(-1, -2, 51, 3, 0, 3, 0));
                                    vj5 vj5Var2 = new vj5(oVar.M, (nvb) null);
                                    vj5Var2.setText(fg6.M0(2131750557, null));
                                    linearLayout.addView(vj5Var2, n0f.t(-2, -2, 51, 3, 4, 3, 2));
                                    int i7 = 0;
                                    while (i7 < b4) {
                                        Activity activity2 = oVar.M;
                                        ld ldVar = new ld((Context) activity2, (byte) (z ? 1 : 0));
                                        byte b7 = b2;
                                        int i8 = svb.i6;
                                        kg0 f0 = svb.f0(svb.x0(null, i8, false), b4, -1);
                                        mwb M2 = qwb.M(i8);
                                        ldVar.setBackground(f0);
                                        qwb.j(ldVar, f0, null, M2, null);
                                        RadioButton radioButton = new RadioButton(activity2);
                                        ldVar.b = radioButton;
                                        radioButton.setSize(ul.M(20.0f));
                                        qwb.O(radioButton, svb.D5, svb.E5, null);
                                        boolean z5 = fg6.a0;
                                        ldVar.addView(radioButton, n0f.d(22, 22.0f, (z5 ? 5 : 3) | 48, z5 ? 0 : 22, 13.0f, z5 ? 22 : 0, 0.0f));
                                        TextView textView = new TextView(activity2);
                                        qwb.X(textView, svb.G6, null);
                                        er8.w(textView, 1, 16.0f, 1, 1);
                                        textView.setSingleLine(true);
                                        textView.setGravity((fg6.a0 ? 5 : 3) | 16);
                                        boolean z6 = fg6.a0;
                                        ldVar.addView(textView, n0f.d(-1, -1.0f, (z6 ? 5 : 3) | 48, z6 ? 17 : 62, 0.0f, z6 ? 62 : 17, 0.0f));
                                        ldVarArr[i7] = ldVar;
                                        if (i7 == 0) {
                                            String M0 = fg6.M0(2131751558, null);
                                            Typeface typeface = Typeface.DEFAULT;
                                            textView.setText(M0);
                                            textView.setTypeface(typeface);
                                            ldVar.setContentDescription(M0);
                                            ldVar.invalidate();
                                        } else if (i7 == 1) {
                                            Typeface typeface2 = Typeface.SERIF;
                                            textView.setText("Serif");
                                            textView.setTypeface(typeface2);
                                            ldVar.setContentDescription("Serif");
                                            ldVar.invalidate();
                                        }
                                        ((RadioButton) ldVarArr[i7].b).a(i7 == oVar.a, false);
                                        ldVarArr[i7].setTag(Integer.valueOf(i7));
                                        ldVarArr[i7].setOnClickListener(new ot(oVar, b6));
                                        linearLayout.addView(ldVarArr[i7], n0f.o(-1, 50));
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
                                if (num.intValue() == 10 && (d6dVar = oVar.v0[0].F) != null && d6dVar.b() != null) {
                                    oVar.e(d6dVar.b(), null, 1);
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
                                    String E = df4.E(file);
                                    Pattern pattern = sp6.a;
                                    ul.u2(file, null, ("diff".equalsIgnoreCase(E) || "patch".equalsIgnoreCase(E)) ? "text/x-diff" : "text/markdown", oVar.M, null, true);
                                    break;
                                } else if (str != null) {
                                    String K0 = ul.K0(str2, true);
                                    String K02 = ul.K0(str, true);
                                    xt xtVar = new xt(oVar, str, z4 ? 1 : 0);
                                    yt ytVar = new yt(oVar, K02, K0, z3 ? 1 : 0);
                                    if (!oVar.v0[0].e() || !qh7.s1(oVar.Y).T2(K02) || qh7.s1(oVar.Y).R2(true)) {
                                        xtVar.run();
                                        break;
                                    } else {
                                        xj.l0(activity, null, str, true, new lg2((Object) ytVar, (Object) xtVar, (byte) (z2 ? 1 : 0)));
                                        break;
                                    }
                                }
                            }
                        }
                    }
                }
                break;
            case 2:
                m mVar2 = (m) obj3;
                Activity activity4 = (Activity) obj2;
                String str7 = (String) obj;
                if (!TextUtils.isEmpty(str7) && mVar2.getWebView() != null) {
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str7.trim());
                    ul.c(spannableStringBuilder, 1, false, true);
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
                            qw0 webView = mVar2.getWebView();
                            String str8 = d3a.a().b;
                            webView.loadUrl(str8 != null ? str8 + URLEncoder.encode(str7) : null);
                            break;
                        } else {
                            if (uri != null && uri.getScheme() == null && uri.getHost() == null && uri.getPath() != null) {
                                str7 = q11.x(uri, "https", null, uri.getEncodedPath(), "/");
                            }
                            mVar2.getWebView().loadUrl(str7);
                            break;
                        }
                    }
                }
                break;
            case 3:
                ul.e3(new rw6((si0) obj3, (String) obj, (Runnable) obj2, b2));
                break;
            case 4:
                wr0 wr0Var = (wr0) obj3;
                cv0 cv0Var = (cv0) obj2;
                int[] iArr = (int[]) obj;
                wr0Var.getClass();
                boolean z7 = false;
                while (i3 < iArr.length) {
                    if (iArr[i3] == 0) {
                        z7 = true;
                    }
                    i3++;
                }
                wr0Var.d = true;
                wr0Var.e = true;
                wr0Var.j();
                Iterator it = wr0Var.f.iterator();
                while (it.hasNext()) {
                    ((Runnable) it.next()).run();
                }
                cv0Var.a(Boolean.TRUE, Boolean.valueOf(z7));
                break;
            case 5:
                wr0 wr0Var2 = (wr0) obj3;
                yo8 yo8Var = (yo8) obj2;
                int[] iArr2 = (int[]) obj;
                boolean z8 = false;
                while (i3 < iArr2.length) {
                    if (iArr2[i3] == 0) {
                        z8 = true;
                    }
                    i3++;
                }
                wr0Var2.d = z8;
                wr0Var2.e = z8;
                wr0Var2.j();
                Iterator it2 = wr0Var2.f.iterator();
                while (it2.hasNext()) {
                    ((Runnable) it2.next()).run();
                }
                if (yo8Var != null) {
                    yo8Var.run();
                    break;
                }
                break;
            case 6:
                ((File[]) obj3)[0] = (File) obj;
                ((ht0) obj2).run();
                break;
            case 7:
                ((vx0) obj3).d.E.D((String) obj2, (String) obj, false);
                break;
            case 8:
                cz0 cz0Var = (cz0) obj3;
                bz0 bz0Var = (bz0) obj2;
                e eVar = (e) obj;
                if (eVar != null) {
                    if ((eVar instanceof gw1) && (ts1Var = (gw1Var = (gw1) eVar).a0) != null) {
                        ts1Var.V();
                        gw1Var.a0.N0(true, false, true);
                    }
                    if (eVar.getContext() != null && eVar.getParentActivity() != null) {
                        ay0 ay0Var = new ay0(eVar.getContext(), eVar.getResourceProvider());
                        ay0Var.m0 = eVar.getParentActivity();
                        if (bz0Var != null && bz0Var.a != null) {
                            ay0Var.G0 = true;
                            boolean z9 = bz0Var.o;
                            ay0Var.X = z9;
                            if (z9) {
                                ay0Var.A(bz0Var.r, false);
                            }
                            if (bz0Var.n) {
                                i = bz0Var.q;
                            } else {
                                int i10 = bz0Var.p;
                                if (i10 < 0) {
                                    i10 = svb.d6;
                                }
                                i = svb.w0(i10, ay0Var.G);
                            }
                            ay0Var.y(i, bz0Var.n, false);
                            ay0Var.D(bz0Var.s, false);
                            ay0Var.H0 = bz0Var.j;
                            ay0Var.I0 = bz0Var.k;
                            boolean z10 = bz0Var.u;
                            ay0Var.y0 = z10;
                            sx0 sx0Var = ay0Var.E;
                            sx0Var.setIsBackButtonVisible(z10);
                            ay0Var.x.setAllowSwipes(bz0Var.l);
                            ul.N3(ay0Var.Y.getBackButton(), ay0Var.y0 ? R.drawable.ic_ab_back : R.drawable.ic_close_white);
                            br0 br0Var = ay0Var.o0;
                            if (br0Var != null) {
                                boolean z11 = ay0Var.y0;
                                br0Var.L = z11;
                                br0Var.M.d(z11);
                                br0Var.invalidate();
                            }
                            ay0Var.t0 = bz0Var.y;
                            ay0Var.B0 = Boolean.valueOf(bz0Var.B);
                            ay0Var.C0 = bz0Var.C;
                            at0 at0Var = bz0Var.K;
                            ay0Var.D0 = at0Var;
                            if (at0Var != null) {
                                xs0 xs0Var = at0Var.r;
                                SensorManager sensorManager = at0Var.a;
                                if (at0Var.l) {
                                    at0Var.l = false;
                                    if (sensorManager != null) {
                                        Sensor sensor = at0Var.b;
                                        if (sensor != null) {
                                            f = 0.721f;
                                            sensorManager.registerListener(at0Var.n, sensor, at0.a(at0Var.c));
                                        } else {
                                            f = 0.721f;
                                        }
                                        Sensor sensor2 = at0Var.d;
                                        if (sensor2 != null) {
                                            sensorManager.registerListener(at0Var.p, sensor2, at0.a(at0Var.e));
                                        }
                                        Sensor sensor3 = at0Var.g;
                                        if (sensor3 != null) {
                                            sensorManager.registerListener(xs0Var, sensor3, at0.a(at0Var.h));
                                        }
                                        Sensor sensor4 = at0Var.f;
                                        if (sensor4 != null) {
                                            sensorManager.registerListener(xs0Var, sensor4, at0.a(at0Var.h));
                                        }
                                        Sensor sensor5 = at0Var.i;
                                        if (sensor5 != null) {
                                            sensorManager.registerListener(at0Var.t, sensor5, at0.a(at0Var.j));
                                        }
                                        cqVar = bz0Var.w;
                                        if (cqVar != null) {
                                            wx0 wx0Var = ay0Var.n0;
                                            int totalHeight = wx0Var.getTotalHeight();
                                            wx0Var.e = cqVar;
                                            aq0[] aq0VarArr = wx0Var.f;
                                            cq0.b(aq0VarArr[0].l, (bq0) cqVar.c, false);
                                            cq0.b(aq0VarArr[1].l, (bq0) cqVar.d, false);
                                            wx0Var.invalidate();
                                            if (totalHeight != wx0Var.getTotalHeight() && wx0Var.r != null) {
                                                int totalHeight2 = wx0Var.getTotalHeight();
                                                Runnable runnable = wx0Var.r;
                                                if (totalHeight < totalHeight2) {
                                                    ul.f3(runnable, 200L);
                                                } else {
                                                    runnable.run();
                                                }
                                            }
                                            int i11 = cqVar.b;
                                            Paint paint = wx0Var.a;
                                            wx0Var.e.b = i11;
                                            paint.setColor(i11);
                                            wx0Var.d.a(i11, true);
                                        }
                                        ay0Var.C(bz0Var.z, false, bz0Var.A);
                                        t7d t7dVar = bz0Var.a;
                                        ay0Var.I = t7dVar == null ? t7dVar.a : uic.t0;
                                        qw0Var = bz0Var.b;
                                        if (qw0Var == null) {
                                            qw0Var.onResume();
                                            sx0Var.L(ay0Var.I, bz0Var.b, bz0Var.d, bz0Var.f, bz0Var.e);
                                            boolean z12 = bz0Var.t || bz0Var.b.b;
                                            String str9 = bz0Var.x;
                                            sx0Var.e("setState(" + z12 + ", " + str9 + ")");
                                            sx0Var.O = z12;
                                            sx0Var.b = str9;
                                            if (svb.I.o() != bz0Var.D) {
                                                sx0Var.w();
                                            }
                                        } else {
                                            t7dVar.q = null;
                                            t7dVar.r = 0L;
                                        }
                                        ay0Var.x(eVar, bz0Var.a);
                                        ay0Var.d0 = bz0Var.v;
                                        if (bz0Var.G) {
                                            ay0Var.X0 = true;
                                            ay0Var.j();
                                            uw uwVar = ay0Var.Z0;
                                            String r2 = ay0Var.o() ? ay0Var.x0.e : ijc.r(qh7.s1(ay0Var.I).X1(Long.valueOf(ay0Var.J)));
                                            String str10 = bz0Var.H;
                                            ay0Var.Y0 = str10;
                                            uwVar.a(r2, str10);
                                            uw uwVar2 = ay0Var.Z0;
                                            Paint paint2 = ay0Var.R;
                                            uwVar2.b(ul.B(paint2.getColor()) <= f, false);
                                            ay0Var.Z0.setBackgroundColor(paint2.getColor());
                                            ay0Var.Z0.setVisibility(0);
                                            ay0Var.Z0.setAlpha(1.0f);
                                        }
                                        ay0Var.t(bz0Var.L);
                                        cz0Var.h(cz0Var.x, bz0Var, false);
                                        ay0Var.show();
                                        break;
                                    }
                                }
                            }
                            f = 0.721f;
                            cqVar = bz0Var.w;
                            if (cqVar != null) {
                            }
                            ay0Var.C(bz0Var.z, false, bz0Var.A);
                            t7d t7dVar2 = bz0Var.a;
                            ay0Var.I = t7dVar2 == null ? t7dVar2.a : uic.t0;
                            qw0Var = bz0Var.b;
                            if (qw0Var == null) {
                            }
                            ay0Var.x(eVar, bz0Var.a);
                            ay0Var.d0 = bz0Var.v;
                            if (bz0Var.G) {
                            }
                            ay0Var.t(bz0Var.L);
                            cz0Var.h(cz0Var.x, bz0Var, false);
                            ay0Var.show();
                        }
                    }
                }
                break;
            case 9:
                hz0 hz0Var = (hz0) obj2;
                ((bz0) obj3).m = (Bitmap) obj;
                hz0Var.d().setDrawingFromOverlay(false);
                hz0Var.release();
                break;
            case 10:
                jz0 jz0Var = (jz0) obj2;
                kz0 kz0Var = (kz0) ((gz0) obj3).q;
                if (((Boolean) obj).booleanValue()) {
                    jz0Var.a(1.0f);
                    if (kz0Var.a.getTabs().isEmpty()) {
                        kz0Var.a(false);
                        break;
                    }
                } else {
                    jz0Var.a(0.0f);
                    break;
                }
                break;
            case 11:
                View view = (View) obj3;
                o51 o51Var = (o51) obj2;
                Runnable runnable2 = (Runnable) obj;
                if (view != null) {
                    view.requestFocus();
                }
                ul.v1(o51Var);
                ul.f3(runnable2, 80L);
                break;
            case 12:
                ld1 ld1Var = (ld1) obj3;
                qd1 qd1Var = (qd1) obj2;
                Boolean bool = (Boolean) obj;
                ld1Var.a.i(bool.booleanValue());
                ld1Var.f(bool.booleanValue() ? qd1Var : null);
                break;
            case 13:
                di1 di1Var = (di1) obj3;
                mkc mkcVar = (mkc) obj2;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj;
                boolean startsWith = tL_error.text.startsWith("FLOOD_WAIT");
                String str11 = tL_error.text;
                if (startsWith) {
                    di1Var.f = Utilities.z(str11).intValue();
                } else if (str11.startsWith("BOOSTS_EMPTY")) {
                    di1Var.b = true;
                }
                di1Var.a = false;
                mkcVar.a(di1Var);
                break;
            case 14:
                dj1 dj1Var = (dj1) obj3;
                TLRPC.Chat chat = (TLRPC.Chat) obj2;
                TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = (TL_stories.TL_premium_boostsStatus) obj;
                dj1Var.c = tL_premium_boostsStatus;
                if (tL_premium_boostsStatus != null) {
                    int i12 = tL_premium_boostsStatus.level;
                    dj1Var.b = i12;
                    if (chat != null) {
                        chat.flags |= 1024;
                        chat.level = i12;
                    }
                }
                dj1Var.e1(true);
                g61 g61Var = dj1Var.Q;
                if (g61Var != null) {
                    g61Var.setLoading(false);
                    break;
                }
                break;
            case 15:
                ui1 ui1Var = (ui1) obj3;
                hh7 hh7Var = (hh7) obj2;
                View view2 = (View) obj;
                if (view2 instanceof ti1) {
                    ti1 ti1Var = (ti1) view2;
                    ti1Var.setBackgroundColor(svb.w0(svb.d6, ui1Var.a));
                    ui1Var.b.getClass();
                    int S4 = RecyclerView.S(view2);
                    if (hh7Var != null) {
                        ArrayList arrayList = hh7Var.c;
                        if (S4 >= 0 && S4 < arrayList.size()) {
                            ti1Var.a((gh7) arrayList.get(S4));
                        }
                    }
                    view2.invalidate();
                    break;
                }
                break;
            case 16:
                z86 z86Var = (z86) obj2;
                z86Var.m1((di1) obj);
                ((pk1) obj3).m0.showDialog(z86Var);
                break;
            case 17:
                ((gw1) obj3).P9((gi5[]) obj2, (sy5) obj);
                break;
            case 18:
                gw1 gw1Var2 = (gw1) obj3;
                gw1Var2.getClass();
                TLRPC.TL_messages_sendQuickReplyMessages tL_messages_sendQuickReplyMessages = new TLRPC.TL_messages_sendQuickReplyMessages();
                tL_messages_sendQuickReplyMessages.peer = gw1Var2.getMessagesController().j1(gw1Var2.l6);
                tL_messages_sendQuickReplyMessages.shortcut_id = ((c89) obj2).a;
                gw1Var2.getConnectionsManager().sendRequest(tL_messages_sendQuickReplyMessages, null);
                ts1 ts1Var2 = gw1Var2.a0;
                if (ts1Var2 != null) {
                    ts1Var2.setFieldText(null);
                    break;
                }
                break;
            case 19:
                gw1 gw1Var3 = (gw1) obj3;
                gw1Var3.getClass();
                tea b8 = tea.b((String) obj2, gw1Var3.l6, gw1Var3.F5, gw1Var3.m4, null, false, null, null, null, true, 0, 0, null, false);
                b8.K = gw1Var3.X6();
                b8.Q = ((Long) obj).longValue();
                b8.R = gw1Var3.j7();
                b8.T = gw1Var3.y5;
                gw1Var3.getSendMessagesHelper().q0(b8);
                gw1Var3.a0.setFieldText("");
                gw1Var3.D7(false);
                break;
            case 20:
                gw1 gw1Var4 = (gw1) obj3;
                TLRPC.BotInlineResult botInlineResult = (TLRPC.BotInlineResult) obj2;
                Long l = (Long) obj;
                if (gw1Var4.g4 == 1) {
                    xj.I(gw1Var4.getParentActivity(), gw1Var4.l6, new we((Object) gw1Var4, (Object) botInlineResult, (Object) l, (byte) 12), gw1Var4.Da);
                    break;
                } else {
                    gw1Var4.zb(botInlineResult, true, 0, l.longValue());
                    break;
                }
            case 21:
                gw1 gw1Var5 = (gw1) obj3;
                wd[] wdVarArr = (wd[]) obj2;
                TL_stats.TL_statsPollStats tL_statsPollStats = (TL_stats.TL_statsPollStats) obj;
                try {
                    wdVarArr[0].dismiss();
                } catch (Throwable unused2) {
                }
                wdVarArr[0] = null;
                if (tL_statsPollStats != null) {
                    if (tL_statsPollStats.votes_graph instanceof TL_stats.TL_statsGraphError) {
                        gu2.u(null, 2131746832, h41.b0(gw1Var5), R.raw.timer_toast, 24);
                        break;
                    } else {
                        new ip8(gw1Var5.getParentActivity(), gw1Var5.Da, tL_statsPollStats).show();
                        break;
                    }
                }
                break;
            case 22:
                gw1 gw1Var6 = (gw1) obj3;
                k97 k97Var = (k97) obj2;
                TLRPC.SuggestedPost c = ((wb7) obj).c();
                if (k97Var != null && k97Var.k != null) {
                    gw1Var6.getMessagesController().e(k97Var, c);
                    break;
                }
                break;
            case 23:
                ((gw1) obj3).dc = true;
                ((qk1) obj2).run();
                break;
            case 24:
                c89 c89Var = (c89) obj2;
                String str12 = (String) obj;
                gw1 gw1Var7 = ((vr1) obj3).b;
                if (c89Var != null) {
                    i2 = ((e) gw1Var7).currentAccount;
                    d89.f(i2).k(c89Var.a, str12);
                }
                gw1Var7.f4 = str12;
                gw1Var7.p1.setTitle(str12);
                break;
            case 25:
                k97 k97Var2 = (k97) obj2;
                Long l2 = (Long) obj;
                gw1 gw1Var8 = ((qv1) obj3).a;
                if (gw1Var8.r5()) {
                    tea b9 = tea.b(k97Var2.C0(), gw1Var8.l6, gw1Var8.F5, gw1Var8.m4, null, false, null, null, null, true, 0, 0, null, false);
                    b9.K = gw1Var8.X6();
                    b9.W = l2.longValue();
                    gw1Var8.getSendMessagesHelper().q0(b9);
                    break;
                }
                break;
            case 26:
                qd2 qd2Var = (qd2) obj2;
                gw1 gw1Var9 = ((qv1) obj3).a;
                if (((Boolean) obj).booleanValue()) {
                    while (i3 < gw1Var9.A0.getChildCount()) {
                        View childAt = gw1Var9.A0.getChildAt(i3);
                        if (childAt instanceof qd2) {
                            qd2 qd2Var2 = (qd2) childAt;
                            if (qd2Var2.getMessageObject() != null && qd2Var2.getMessageObject().p4()) {
                                qd2Var2.I3();
                            }
                        }
                        i3++;
                    }
                    break;
                } else {
                    if (qd2Var.getMessageObject() != null) {
                        qd2Var.getMessageObject().t2 = Boolean.FALSE;
                    }
                    qd2Var.I3();
                    break;
                }
                break;
            case 27:
                qv1 qv1Var = (qv1) obj3;
                y0 y0Var = (y0) obj2;
                boolean booleanValue = ((Boolean) obj).booleanValue();
                gw1 gw1Var10 = qv1Var.a;
                if (booleanValue) {
                    gw1Var10.getMessagesController().T4(true);
                    h41.b0(gw1Var10).P(R.raw.chats_infotip, ul.F2(ul.P2(fg6.M0(2131745247, null), -1, 2, new zu1(qv1Var, b3), null), true)).k(true);
                    y0Var.a(Boolean.TRUE);
                    break;
                } else {
                    h41.b0(gw1Var10).I(R.raw.error, fg6.M0(2131754296, null), fg6.M0(2131754297, null)).j();
                    break;
                }
            case 28:
                TLRPC.Message message = (TLRPC.Message) obj2;
                ((qv1) obj3).a.getMessagesController().t(message.id, -1, ai3.n(message.peer_id), (String) obj, true);
                break;
            default:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj3;
                int i13 = ChatActivityEnterView.W7;
                ((mkc) obj2).a((CharSequence) obj);
                az1 az1Var = chatActivityEnterView.F0;
                Editable text = az1Var != null ? az1Var.getText() : null;
                chatActivityEnterView.O6 = text != null ? text.toString() : null;
                break;
        }
    }
}
