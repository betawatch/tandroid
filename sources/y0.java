// default package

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
import org.telegram.tgnet.tl.TL_agent;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_stats;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.RadioButton;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.m;
import org.telegram.ui.o;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class y0 implements rfc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ y0(Object obj, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    private final void b(Object obj) {
        jv1 jv1Var = (jv1) this.c;
        y0 y0Var = (y0) this.b;
        boolean booleanValue = ((Boolean) obj).booleanValue();
        zv1 zv1Var = jv1Var.a;
        if (!booleanValue) {
            d41.b0(zv1Var).I(R.raw.error, nd6.M0(2131754304, null), nd6.M0(2131754305, null)).j();
            return;
        }
        zv1Var.getMessagesController().T4(true);
        d41.b0(zv1Var).P(R.raw.chats_infotip, hm.D2(hm.N2(nd6.M0(2131745270, null), -1, 2, new su1(jv1Var, (byte) 8), null), true)).k(true);
        y0Var.a(Boolean.TRUE);
    }

    /* JADX WARN: Removed duplicated region for block: B:186:0x042f  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x0488  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x0493  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x04f9  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x04e6  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x048b  */
    @Override // rfc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj) {
        TLRPC.Document document;
        x0d x0dVar;
        String str;
        String str2;
        File file;
        String str3;
        FrameLayout frameLayout;
        String str4;
        Uri uri;
        int i;
        float f;
        kq kqVar;
        mw0 mw0Var;
        zv1 zv1Var;
        ns1 ns1Var;
        int i2;
        byte b = this.a;
        byte b2 = 16;
        boolean z = true;
        boolean z2 = true;
        boolean z3 = true;
        int i3 = 0;
        Object obj2 = this.b;
        Object obj3 = this.c;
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
                        z0Var.h.k(ep5.b(document), "24_24", ep5.c(ad4.w(document.thumbs, 24, false, null, false), document), "24_24", uw3.g(str5), null);
                        break;
                    }
                }
                break;
            case 1:
                kc kcVar = (kc) obj3;
                String str6 = (String) obj2;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj;
                dy0 dy0Var = kcVar.c;
                iv3 iv3Var = kcVar.g2;
                kcVar.l2 = false;
                c61 c61Var = kcVar.j2;
                c61Var.setLoading(false);
                TL_agent.agentProvider agentprovider = kcVar.k2;
                if (agentprovider != null) {
                    c61Var.i(nd6.a0(null, null, 2131754290, agentprovider.title), true, true);
                }
                kcVar.e1();
                if (tL_error == null) {
                    hm.t1(iv3Var.d);
                    kcVar.dismiss();
                    tr8 tr8Var = kcVar.X1;
                    if (tr8Var != null) {
                        tr8Var.a(str6);
                        break;
                    }
                } else if ("AGENT_KEY_INVALID".equals(tL_error.text)) {
                    kcVar.d1(true);
                    hm.A3(-6.0f, iv3Var, null);
                    break;
                } else if ("AGENT_PROVIDER_UNAVAILABLE".equals(tL_error.text)) {
                    yqb.x(null, 2131754271, new d41(dy0Var, kcVar.J0), null);
                    break;
                } else {
                    boolean equals = "AGENT_NOT_AVAILABLE".equals(tL_error.text);
                    wqb wqbVar = kcVar.J0;
                    if (equals) {
                        yqb.x(null, 2131754276, new d41(dy0Var, wqbVar), null);
                        break;
                    } else {
                        new d41(dy0Var, wqbVar).g0(tL_error, false);
                        break;
                    }
                }
                break;
            case 2:
                o oVar = (o) obj3;
                Activity activity = (Activity) obj2;
                Integer num = (Integer) obj;
                sx sxVar = oVar.L;
                zd[] zdVarArr = oVar.U0;
                if ((!oVar.v0[0].b() || oVar.v0[0].c.F != null) && oVar.M != null) {
                    if (num.intValue() == 1) {
                        wu wuVar = oVar.i0;
                        int L = hm.L(56.0f);
                        oVar.K0 = L;
                        wuVar.setHeight(L);
                        oVar.i0.h(true);
                        break;
                    } else {
                        byte b3 = 2;
                        if (num.intValue() == 2) {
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
                            String r = qw0.r(str4);
                            oVar.Y(new dha(oVar.M, null, r, false, r, false, hm.B(oVar.i0.getBackgroundColor()) < 0.721f ? new f73() : null));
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
                            o.c(str3, oVar.Y, frameLayout, sxVar, null);
                            break;
                        } else if (num.intValue() == 7) {
                            ch0 ch0Var = new ch0();
                            ch0Var.a = true;
                            e S = LaunchActivity.S();
                            if (S != null) {
                                S.showAsSheet(new dn0(sxVar != null ? new yt(oVar, b3) : null, new vt(oVar, b3)), ch0Var);
                                break;
                            }
                        } else {
                            byte b4 = 3;
                            if (num.intValue() == 8) {
                                ch0 ch0Var2 = new ch0();
                                ch0Var2.a = true;
                                e S2 = LaunchActivity.S();
                                if (S2 != null) {
                                    S2.showAsSheet(new ii5(sxVar != null ? new yt(oVar, b4) : null, new vt(oVar, b4)), ch0Var2);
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
                                            ch0 ch0Var3 = new ch0();
                                            ch0Var3.a = true;
                                            S3.showAsSheet(new q0d(new vt(oVar, b4)), ch0Var3);
                                            break;
                                        }
                                    } else {
                                        my0 i6 = um8.i(oVar.M, false, 1, null);
                                        i6.v0 = false;
                                        LinearLayout linearLayout = new LinearLayout(oVar.M);
                                        linearLayout.setPadding(0, 0, 0, hm.L(4.0f));
                                        linearLayout.setOrientation(1);
                                        fh5 fh5Var = new fh5(oVar.M, (wqb) null);
                                        fh5Var.setText(nd6.M0(2131750537, null));
                                        linearLayout.addView(fh5Var, dve.t(-2, -2, 51, 3, 1, 3, 0));
                                        linearLayout.addView(new cy(oVar, oVar.M), dve.t(-1, -2, 51, 3, 0, 3, 0));
                                        fh5 fh5Var2 = new fh5(oVar.M, (wqb) null);
                                        fh5Var2.setText(nd6.M0(2131750532, null));
                                        linearLayout.addView(fh5Var2, dve.t(-2, -2, 51, 3, 4, 3, 2));
                                        int i7 = 0;
                                        while (i7 < b3) {
                                            Activity activity2 = oVar.M;
                                            zd zdVar = new zd((Context) activity2, (byte) (z ? 1 : 0));
                                            int i8 = brb.i6;
                                            byte b6 = b2;
                                            hg0 f0 = brb.f0(brb.w0(null, i8, false), b3, -1);
                                            wrb M = asb.M(i8);
                                            zdVar.setBackground(f0);
                                            asb.j(zdVar, f0, null, M, null);
                                            RadioButton radioButton = new RadioButton(activity2);
                                            zdVar.b = radioButton;
                                            radioButton.setSize(hm.L(20.0f));
                                            asb.O(radioButton, brb.D5, brb.E5, null);
                                            boolean z4 = nd6.a0;
                                            zdVar.addView(radioButton, dve.d(22, 22.0f, (z4 ? 5 : 3) | 48, z4 ? 0 : 22, 13.0f, z4 ? 22 : 0, 0.0f));
                                            TextView textView = new TextView(activity2);
                                            asb.X(textView, brb.G6, null);
                                            um8.w(textView, 1, 16.0f, 1, 1);
                                            textView.setSingleLine(true);
                                            textView.setGravity((nd6.a0 ? 5 : 3) | 16);
                                            boolean z5 = nd6.a0;
                                            zdVar.addView(textView, dve.d(-1, -1.0f, (z5 ? 5 : 3) | 48, z5 ? 17 : 62, 0.0f, z5 ? 62 : 17, 0.0f));
                                            zdVarArr[i7] = zdVar;
                                            if (i7 == 0) {
                                                String M0 = nd6.M0(2131751533, null);
                                                Typeface typeface = Typeface.DEFAULT;
                                                textView.setText(M0);
                                                textView.setTypeface(typeface);
                                                zdVar.setContentDescription(M0);
                                                zdVar.invalidate();
                                            } else if (i7 == 1) {
                                                Typeface typeface2 = Typeface.SERIF;
                                                textView.setText("Serif");
                                                textView.setTypeface(typeface2);
                                                zdVar.setContentDescription("Serif");
                                                zdVar.invalidate();
                                            }
                                            ((RadioButton) zdVarArr[i7].b).a(i7 == oVar.a, false);
                                            zdVarArr[i7].setTag(Integer.valueOf(i7));
                                            zdVarArr[i7].setOnClickListener(new wt(oVar, b5));
                                            linearLayout.addView(zdVarArr[i7], dve.o(-1, 50));
                                            i7++;
                                            b2 = b6;
                                            b3 = 2;
                                        }
                                        i6.O = linearLayout;
                                        oVar.J = i6;
                                        oVar.Y(i6);
                                        break;
                                    }
                                } else if (num.intValue() != 5) {
                                    if (num.intValue() == 10 && (x0dVar = oVar.v0[0].F) != null && x0dVar.b() != null) {
                                        oVar.e(x0dVar.b(), null, 1);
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
                                        String str7 = webPage3.url;
                                        TL_iv.Page page = webPage3.cached_page;
                                        if (page != null) {
                                            file = page.local;
                                            str = str7;
                                            str2 = null;
                                        } else {
                                            str = str7;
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
                                        String D = ad4.D(file);
                                        Pattern pattern = bn6.a;
                                        hm.s2(file, null, ("diff".equalsIgnoreCase(D) || "patch".equalsIgnoreCase(D)) ? "text/x-diff" : "text/markdown", oVar.M, null, true);
                                        break;
                                    } else if (str != null) {
                                        String J0 = hm.J0(str2, true);
                                        String J02 = hm.J0(str, true);
                                        fu fuVar = new fu(oVar, str, z3 ? 1 : 0);
                                        gu guVar = new gu(oVar, J02, J0, z2 ? 1 : 0);
                                        if (!oVar.v0[0].e() || !ye7.t1(oVar.Y).U2(J02) || ye7.t1(oVar.Y).S2(true)) {
                                            fuVar.run();
                                            break;
                                        } else {
                                            jk.l0(activity, null, str, true, new wf2(guVar, fuVar, b4));
                                            break;
                                        }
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
                String str8 = (String) obj;
                if (!TextUtils.isEmpty(str8) && mVar2.getWebView() != null) {
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str8.trim());
                    hm.c(spannableStringBuilder, 1, false, true);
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
                        uri = Uri.parse(str8);
                    } catch (Exception unused) {
                        uri = null;
                    }
                    if (uri == null || !TextUtils.equals(uri.getScheme(), "javascript")) {
                        if ((uRLSpanArr.length <= 0 || length != 0 || i9 <= 0) && (uri == null || uri.getScheme() == null)) {
                            fb.b(activity4, str8);
                            mw0 webView = mVar2.getWebView();
                            String str9 = ty9.a().b;
                            webView.loadUrl(str9 != null ? str9 + URLEncoder.encode(str8) : null);
                            break;
                        } else {
                            if (uri != null && uri.getScheme() == null && uri.getHost() == null && uri.getPath() != null) {
                                str8 = m11.x(uri, "https", null, uri.getEncodedPath(), "/");
                            }
                            mVar2.getWebView().loadUrl(str8);
                            break;
                        }
                    }
                }
                break;
            case 4:
                hm.c3(new bu6((pi0) obj3, (String) obj, (Runnable) obj2, b2));
                break;
            case 5:
                tr0 tr0Var = (tr0) obj3;
                yu0 yu0Var = (yu0) obj2;
                int[] iArr = (int[]) obj;
                tr0Var.getClass();
                boolean z6 = false;
                while (i3 < iArr.length) {
                    if (iArr[i3] == 0) {
                        z6 = true;
                    }
                    i3++;
                }
                tr0Var.d = true;
                tr0Var.e = true;
                tr0Var.j();
                Iterator it = tr0Var.f.iterator();
                while (it.hasNext()) {
                    ((Runnable) it.next()).run();
                }
                yu0Var.a(Boolean.TRUE, Boolean.valueOf(z6));
                break;
            case 6:
                tr0 tr0Var2 = (tr0) obj3;
                lr8 lr8Var = (lr8) obj2;
                int[] iArr2 = (int[]) obj;
                boolean z7 = false;
                while (i3 < iArr2.length) {
                    if (iArr2[i3] == 0) {
                        z7 = true;
                    }
                    i3++;
                }
                tr0Var2.d = z7;
                tr0Var2.e = z7;
                tr0Var2.j();
                Iterator it2 = tr0Var2.f.iterator();
                while (it2.hasNext()) {
                    ((Runnable) it2.next()).run();
                }
                if (lr8Var != null) {
                    lr8Var.run();
                    break;
                }
                break;
            case 7:
                ((File[]) obj3)[0] = (File) obj;
                ((et0) obj2).run();
                break;
            case 8:
                ((rx0) obj3).d.E.D((String) obj2, (String) obj, false);
                break;
            case 9:
                yy0 yy0Var = (yy0) obj3;
                xy0 xy0Var = (xy0) obj2;
                e eVar = (e) obj;
                if (eVar != null) {
                    if ((eVar instanceof zv1) && (ns1Var = (zv1Var = (zv1) eVar).a0) != null) {
                        ns1Var.U();
                        zv1Var.a0.O0(true, false, true);
                    }
                    if (eVar.getContext() != null && eVar.getParentActivity() != null) {
                        wx0 wx0Var = new wx0(eVar.getContext(), eVar.getResourceProvider());
                        wx0Var.m0 = eVar.getParentActivity();
                        if (xy0Var != null && xy0Var.a != null) {
                            wx0Var.G0 = true;
                            boolean z8 = xy0Var.o;
                            wx0Var.X = z8;
                            if (z8) {
                                wx0Var.A(xy0Var.r, false);
                            }
                            if (xy0Var.n) {
                                i = xy0Var.q;
                            } else {
                                int i10 = xy0Var.p;
                                if (i10 < 0) {
                                    i10 = brb.d6;
                                }
                                i = brb.v0(i10, wx0Var.G);
                            }
                            wx0Var.y(i, xy0Var.n, false);
                            wx0Var.D(xy0Var.s, false);
                            wx0Var.H0 = xy0Var.j;
                            wx0Var.I0 = xy0Var.k;
                            boolean z9 = xy0Var.u;
                            wx0Var.y0 = z9;
                            ox0 ox0Var = wx0Var.E;
                            ox0Var.setIsBackButtonVisible(z9);
                            wx0Var.x.setAllowSwipes(xy0Var.l);
                            hm.L3(wx0Var.Y.getBackButton(), wx0Var.y0 ? R.drawable.ic_ab_back : R.drawable.ic_close_white);
                            yq0 yq0Var = wx0Var.o0;
                            if (yq0Var != null) {
                                boolean z10 = wx0Var.y0;
                                yq0Var.L = z10;
                                yq0Var.M.d(z10);
                                yq0Var.invalidate();
                            }
                            wx0Var.t0 = xy0Var.y;
                            wx0Var.B0 = Boolean.valueOf(xy0Var.B);
                            wx0Var.C0 = xy0Var.C;
                            xs0 xs0Var = xy0Var.K;
                            wx0Var.D0 = xs0Var;
                            if (xs0Var != null) {
                                us0 us0Var = xs0Var.r;
                                SensorManager sensorManager = xs0Var.a;
                                if (xs0Var.l) {
                                    xs0Var.l = false;
                                    if (sensorManager != null) {
                                        Sensor sensor = xs0Var.b;
                                        if (sensor != null) {
                                            f = 0.721f;
                                            sensorManager.registerListener(xs0Var.n, sensor, xs0.a(xs0Var.c));
                                        } else {
                                            f = 0.721f;
                                        }
                                        Sensor sensor2 = xs0Var.d;
                                        if (sensor2 != null) {
                                            sensorManager.registerListener(xs0Var.p, sensor2, xs0.a(xs0Var.e));
                                        }
                                        Sensor sensor3 = xs0Var.g;
                                        if (sensor3 != null) {
                                            sensorManager.registerListener(us0Var, sensor3, xs0.a(xs0Var.h));
                                        }
                                        Sensor sensor4 = xs0Var.f;
                                        if (sensor4 != null) {
                                            sensorManager.registerListener(us0Var, sensor4, xs0.a(xs0Var.h));
                                        }
                                        Sensor sensor5 = xs0Var.i;
                                        if (sensor5 != null) {
                                            sensorManager.registerListener(xs0Var.t, sensor5, xs0.a(xs0Var.j));
                                        }
                                        kqVar = xy0Var.w;
                                        if (kqVar != null) {
                                            sx0 sx0Var = wx0Var.n0;
                                            int totalHeight = sx0Var.getTotalHeight();
                                            sx0Var.e = kqVar;
                                            xp0[] xp0VarArr = sx0Var.f;
                                            zp0.b(xp0VarArr[0].l, (yp0) kqVar.c, false);
                                            zp0.b(xp0VarArr[1].l, (yp0) kqVar.d, false);
                                            sx0Var.invalidate();
                                            if (totalHeight != sx0Var.getTotalHeight() && sx0Var.r != null) {
                                                int totalHeight2 = sx0Var.getTotalHeight();
                                                Runnable runnable = sx0Var.r;
                                                if (totalHeight < totalHeight2) {
                                                    hm.d3(runnable, 200L);
                                                } else {
                                                    runnable.run();
                                                }
                                            }
                                            int i11 = kqVar.b;
                                            Paint paint = sx0Var.a;
                                            sx0Var.e.b = i11;
                                            paint.setColor(i11);
                                            sx0Var.d.a(i11, true);
                                        }
                                        wx0Var.C(xy0Var.z, false, xy0Var.A);
                                        n2d n2dVar = xy0Var.a;
                                        wx0Var.I = n2dVar == null ? n2dVar.a : aec.t0;
                                        mw0Var = xy0Var.b;
                                        if (mw0Var == null) {
                                            mw0Var.onResume();
                                            ox0Var.L(wx0Var.I, xy0Var.b, xy0Var.d, xy0Var.f, xy0Var.e);
                                            boolean z11 = xy0Var.t || xy0Var.b.b;
                                            String str10 = xy0Var.x;
                                            ox0Var.e("setState(" + z11 + ", " + str10 + ")");
                                            ox0Var.O = z11;
                                            ox0Var.b = str10;
                                            if (brb.I.o() != xy0Var.D) {
                                                ox0Var.w();
                                            }
                                        } else {
                                            n2dVar.q = null;
                                            n2dVar.r = 0L;
                                        }
                                        wx0Var.x(eVar, xy0Var.a);
                                        wx0Var.d0 = xy0Var.v;
                                        if (xy0Var.G) {
                                            wx0Var.X0 = true;
                                            wx0Var.j();
                                            cx cxVar = wx0Var.Z0;
                                            String r2 = wx0Var.o() ? wx0Var.x0.e : nec.r(ye7.t1(wx0Var.I).Y1(Long.valueOf(wx0Var.J)));
                                            String str11 = xy0Var.H;
                                            wx0Var.Y0 = str11;
                                            cxVar.a(r2, str11);
                                            cx cxVar2 = wx0Var.Z0;
                                            Paint paint2 = wx0Var.R;
                                            cxVar2.b(hm.B(paint2.getColor()) <= f, false);
                                            wx0Var.Z0.setBackgroundColor(paint2.getColor());
                                            wx0Var.Z0.setVisibility(0);
                                            wx0Var.Z0.setAlpha(1.0f);
                                        }
                                        wx0Var.t(xy0Var.L);
                                        yy0Var.h(yy0Var.x, xy0Var, false);
                                        wx0Var.show();
                                        break;
                                    }
                                }
                            }
                            f = 0.721f;
                            kqVar = xy0Var.w;
                            if (kqVar != null) {
                            }
                            wx0Var.C(xy0Var.z, false, xy0Var.A);
                            n2d n2dVar2 = xy0Var.a;
                            wx0Var.I = n2dVar2 == null ? n2dVar2.a : aec.t0;
                            mw0Var = xy0Var.b;
                            if (mw0Var == null) {
                            }
                            wx0Var.x(eVar, xy0Var.a);
                            wx0Var.d0 = xy0Var.v;
                            if (xy0Var.G) {
                            }
                            wx0Var.t(xy0Var.L);
                            yy0Var.h(yy0Var.x, xy0Var, false);
                            wx0Var.show();
                        }
                    }
                }
                break;
            case 10:
                dz0 dz0Var = (dz0) obj2;
                ((xy0) obj3).m = (Bitmap) obj;
                dz0Var.d().setDrawingFromOverlay(false);
                dz0Var.release();
                break;
            case 11:
                fz0 fz0Var = (fz0) obj2;
                gz0 gz0Var = (gz0) ((cz0) obj3).q;
                if (((Boolean) obj).booleanValue()) {
                    fz0Var.a(1.0f);
                    if (gz0Var.a.getTabs().isEmpty()) {
                        gz0Var.a(false);
                        break;
                    }
                } else {
                    fz0Var.a(0.0f);
                    break;
                }
                break;
            case 12:
                View view = (View) obj3;
                k51 k51Var = (k51) obj2;
                Runnable runnable2 = (Runnable) obj;
                if (view != null) {
                    view.requestFocus();
                }
                hm.t1(k51Var);
                hm.d3(runnable2, 80L);
                break;
            case 13:
                id1 id1Var = (id1) obj3;
                md1 md1Var = (md1) obj2;
                Boolean bool = (Boolean) obj;
                id1Var.a.j(bool.booleanValue());
                id1Var.f(bool.booleanValue() ? md1Var : null);
                break;
            case 14:
                wh1 wh1Var = (wh1) obj3;
                rfc rfcVar = (rfc) obj2;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj;
                boolean startsWith = tL_error2.text.startsWith("FLOOD_WAIT");
                String str12 = tL_error2.text;
                if (startsWith) {
                    wh1Var.f = Utilities.z(str12).intValue();
                } else if (str12.startsWith("BOOSTS_EMPTY")) {
                    wh1Var.b = true;
                }
                wh1Var.a = false;
                rfcVar.a(wh1Var);
                break;
            case 15:
                wi1 wi1Var = (wi1) obj3;
                TLRPC.Chat chat = (TLRPC.Chat) obj2;
                TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = (TL_stories.TL_premium_boostsStatus) obj;
                wi1Var.c = tL_premium_boostsStatus;
                if (tL_premium_boostsStatus != null) {
                    int i12 = tL_premium_boostsStatus.level;
                    wi1Var.b = i12;
                    if (chat != null) {
                        chat.flags |= 1024;
                        chat.level = i12;
                    }
                }
                wi1Var.e1(true);
                c61 c61Var2 = wi1Var.Q;
                if (c61Var2 != null) {
                    c61Var2.setLoading(false);
                    break;
                }
                break;
            case 16:
                ni1 ni1Var = (ni1) obj3;
                pe7 pe7Var = (pe7) obj2;
                View view2 = (View) obj;
                if (view2 instanceof mi1) {
                    mi1 mi1Var = (mi1) view2;
                    mi1Var.setBackgroundColor(brb.v0(brb.d6, ni1Var.a));
                    ni1Var.b.getClass();
                    int S4 = RecyclerView.S(view2);
                    if (pe7Var != null) {
                        ArrayList arrayList = pe7Var.c;
                        if (S4 >= 0 && S4 < arrayList.size()) {
                            mi1Var.a((oe7) arrayList.get(S4));
                        }
                    }
                    view2.invalidate();
                    break;
                }
                break;
            case 17:
                j66 j66Var = (j66) obj2;
                j66Var.s1((wh1) obj);
                ((jk1) obj3).m0.showDialog(j66Var);
                break;
            case 18:
                zv1 zv1Var2 = (zv1) obj3;
                zv1Var2.getClass();
                TLRPC.TL_messages_sendQuickReplyMessages tL_messages_sendQuickReplyMessages = new TLRPC.TL_messages_sendQuickReplyMessages();
                tL_messages_sendQuickReplyMessages.peer = zv1Var2.getMessagesController().k1(zv1Var2.l6);
                tL_messages_sendQuickReplyMessages.shortcut_id = ((p39) obj2).a;
                zv1Var2.getConnectionsManager().sendRequest(tL_messages_sendQuickReplyMessages, null);
                ns1 ns1Var2 = zv1Var2.a0;
                if (ns1Var2 != null) {
                    ns1Var2.setFieldText(null);
                    break;
                }
                break;
            case 19:
                zv1 zv1Var3 = (zv1) obj3;
                zv1Var3.getClass();
                haa b7 = haa.b((String) obj2, zv1Var3.l6, zv1Var3.F5, zv1Var3.m4, null, false, null, null, null, true, 0, 0, null, false);
                b7.K = zv1Var3.X6();
                b7.Q = ((Long) obj).longValue();
                b7.R = zv1Var3.k7();
                b7.T = zv1Var3.y5;
                zv1Var3.getSendMessagesHelper().q0(b7);
                zv1Var3.a0.setFieldText("");
                zv1Var3.E7(false);
                break;
            case 20:
                zv1 zv1Var4 = (zv1) obj3;
                TLRPC.BotInlineResult botInlineResult = (TLRPC.BotInlineResult) obj2;
                Long l = (Long) obj;
                if (zv1Var4.g4 == 1) {
                    jk.J(zv1Var4.getParentActivity(), zv1Var4.l6, new jf((Object) zv1Var4, (Object) botInlineResult, (Object) l, (byte) 12), zv1Var4.Ca);
                    break;
                } else {
                    zv1Var4.zb(botInlineResult, true, 0, l.longValue());
                    break;
                }
            case 21:
                ((zv1) obj3).Q9((kh9[]) obj2, (bw5) obj);
                break;
            case 22:
                zv1 zv1Var5 = (zv1) obj3;
                ie[] ieVarArr = (ie[]) obj2;
                TL_stats.TL_statsPollStats tL_statsPollStats = (TL_stats.TL_statsPollStats) obj;
                try {
                    ieVarArr[0].dismiss();
                } catch (Throwable unused2) {
                }
                ieVarArr[0] = null;
                if (tL_statsPollStats != null) {
                    if (tL_statsPollStats.votes_graph instanceof TL_stats.TL_statsGraphError) {
                        ht2.v(null, 2131746852, d41.b0(zv1Var5), R.raw.timer_toast, 24);
                        break;
                    } else {
                        new xk8(zv1Var5.getParentActivity(), zv1Var5.Ca, tL_statsPollStats).show();
                        break;
                    }
                }
                break;
            case 23:
                zv1 zv1Var6 = (zv1) obj3;
                s67 s67Var = (s67) obj2;
                TLRPC.SuggestedPost c = ((e97) obj).c();
                if (s67Var != null && s67Var.k != null) {
                    zv1Var6.getMessagesController().e(s67Var, c);
                    break;
                }
                break;
            case 24:
                ((zv1) obj3).Vb = true;
                ((vj1) obj2).run();
                break;
            case 25:
                p39 p39Var = (p39) obj2;
                String str13 = (String) obj;
                zv1 zv1Var7 = ((or1) obj3).b;
                if (p39Var != null) {
                    i2 = ((e) zv1Var7).currentAccount;
                    q39.f(i2).k(p39Var.a, str13);
                }
                zv1Var7.f4 = str13;
                zv1Var7.p1.setTitle(str13);
                break;
            case 26:
                s67 s67Var2 = (s67) obj2;
                Long l2 = (Long) obj;
                zv1 zv1Var8 = ((jv1) obj3).a;
                if (zv1Var8.r5()) {
                    haa b8 = haa.b(s67Var2.C0(), zv1Var8.l6, zv1Var8.F5, zv1Var8.m4, null, false, null, null, null, true, 0, 0, null, false);
                    b8.K = zv1Var8.X6();
                    b8.W = l2.longValue();
                    zv1Var8.getSendMessagesHelper().q0(b8);
                    break;
                }
                break;
            case 27:
                bd2 bd2Var = (bd2) obj2;
                zv1 zv1Var9 = ((jv1) obj3).a;
                if (((Boolean) obj).booleanValue()) {
                    while (i3 < zv1Var9.A0.getChildCount()) {
                        View childAt = zv1Var9.A0.getChildAt(i3);
                        if (childAt instanceof bd2) {
                            bd2 bd2Var2 = (bd2) childAt;
                            if (bd2Var2.getMessageObject() != null && bd2Var2.getMessageObject().o4()) {
                                bd2Var2.K3();
                            }
                        }
                        i3++;
                    }
                    break;
                } else {
                    if (bd2Var.getMessageObject() != null) {
                        bd2Var.getMessageObject().t2 = Boolean.FALSE;
                    }
                    bd2Var.K3();
                    break;
                }
                break;
            case 28:
                b(obj);
                break;
            default:
                TLRPC.Message message = (TLRPC.Message) obj2;
                ((jv1) obj3).a.getMessagesController().t(message.id, -1, fh3.n(message.peer_id), (String) obj, true);
                break;
        }
    }
}
