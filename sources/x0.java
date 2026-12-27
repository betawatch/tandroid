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
import org.telegram.tgnet.tl.TL_agent;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_stats;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.RadioButton;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.m;
import org.telegram.ui.o;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class x0 implements qhe {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ x0(Object obj, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    private final void b(Object obj) {
        bx1 bx1Var = (bx1) this.c;
        wf2 wf2Var = (wf2) this.b;
        rx1 rx1Var = bx1Var.a;
        if (!((Boolean) obj).booleanValue()) {
            if (wf2Var.getMessageObject() != null) {
                wf2Var.getMessageObject().u2 = Boolean.FALSE;
            }
            wf2Var.b4();
            return;
        }
        for (int i = 0; i < rx1Var.E0.getChildCount(); i++) {
            View childAt = rx1Var.E0.getChildAt(i);
            if (childAt instanceof wf2) {
                wf2 wf2Var2 = (wf2) childAt;
                if (wf2Var2.getMessageObject() != null && wf2Var2.getMessageObject().A4()) {
                    wf2Var2.b4();
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:167:0x042c  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x0485  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x0490  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x04fa  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x04e7  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x0488  */
    @Override // qhe
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj) {
        TLRPC.Document document;
        x4f x4fVar;
        String str;
        String str2;
        File file;
        String str3;
        FrameLayout frameLayout;
        String str4;
        Uri uri;
        int i;
        float f;
        jr jrVar;
        cy0 cy0Var;
        rx1 rx1Var;
        eu1 eu1Var;
        int i2;
        byte b = this.a;
        byte b2 = 9;
        byte b3 = 2;
        boolean z = true;
        boolean z2 = true;
        int i3 = 0;
        Object obj2 = this.b;
        Object obj3 = this.c;
        switch (b) {
            case 0:
                y0 y0Var = (y0) obj3;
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
                        y0Var.h.k(oz5.b(document), "24_24", oz5.c(hk4.y(document.thumbs, 24, false, null, false), document), "24_24", p24.g(str5), null);
                        break;
                    }
                }
                break;
            case 1:
                nc ncVar = (nc) obj3;
                String str6 = (String) obj2;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj;
                uz0 uz0Var = ncVar.c;
                q04 q04Var = ncVar.f2;
                ncVar.k2 = false;
                z71 z71Var = ncVar.i2;
                z71Var.setLoading(false);
                TL_agent.agentProvider agentprovider = ncVar.j2;
                if (agentprovider != null) {
                    z71Var.i(qo6.a0(null, null, 2131754282, agentprovider.title), true, true);
                }
                ncVar.Z0();
                if (tL_error == null) {
                    an.x1(q04Var.d);
                    ncVar.dismiss();
                    d69 d69Var = ncVar.W1;
                    if (d69Var != null) {
                        d69Var.a(str6);
                        break;
                    }
                } else if ("AGENT_KEY_INVALID".equals(tL_error.text)) {
                    ncVar.Y0(true);
                    an.F3(-6.0f, q04Var, null);
                    break;
                } else if ("AGENT_PROVIDER_UNAVAILABLE".equals(tL_error.text)) {
                    ayb.v(null, 2131754263, new x51(uz0Var, ncVar.K0), null);
                    break;
                } else {
                    boolean equals = "AGENT_NOT_AVAILABLE".equals(tL_error.text);
                    krd krdVar = ncVar.K0;
                    if (equals) {
                        ayb.v(null, 2131754268, new x51(uz0Var, krdVar), null);
                        break;
                    } else {
                        new x51(uz0Var, krdVar).g0(tL_error, false);
                        break;
                    }
                }
                break;
            case 2:
                ye yeVar = (ye) obj3;
                Float f2 = (Float) obj;
                if (yeVar.n == ((ValueAnimator[]) obj2)[0]) {
                    we weVar = yeVar.k;
                    float floatValue = f2.floatValue();
                    if (weVar.b != floatValue) {
                        weVar.b = floatValue;
                        weVar.invalidate();
                    }
                    df dfVar = yeVar.o;
                    eo0 eo0Var = dfVar.H0;
                    if (eo0Var != null) {
                        eo0Var.updateColors();
                        dfVar.b1.invalidate();
                        break;
                    }
                }
                break;
            case 3:
                o oVar = (o) obj3;
                Activity activity = (Activity) obj2;
                Integer num = (Integer) obj;
                qy qyVar = oVar.O;
                me[] meVarArr = oVar.X0;
                if ((!oVar.y0[0].b() || oVar.y0[0].c.I != null) && oVar.P != null) {
                    if (num.intValue() == 1) {
                        tv tvVar = oVar.l0;
                        int M = an.M(56.0f);
                        oVar.N0 = M;
                        tvVar.setHeight(M);
                        oVar.l0.h(true);
                        break;
                    } else if (num.intValue() == 2) {
                        boolean e = oVar.y0[0].e();
                        m[] mVarArr = oVar.y0;
                        if (!e) {
                            TLRPC.WebPage webPage = mVarArr[0].c.I;
                            if (webPage != null) {
                                str4 = webPage.url;
                            }
                        } else if (mVarArr[0].getWebView() != null) {
                            str4 = oVar.y0[0].getWebView().getUrl();
                        }
                        String r = hy0.r(str4);
                        oVar.Y(new bxa(oVar.P, null, r, false, r, false, an.B(oVar.l0.getBackgroundColor()) < 0.721f ? new ua3() : null));
                        break;
                    } else if (num.intValue() == 6) {
                        boolean e2 = oVar.y0[0].e();
                        m[] mVarArr2 = oVar.y0;
                        if (!e2) {
                            m mVar = mVarArr2[0];
                            TLRPC.WebPage webPage2 = mVar.c.I;
                            if (webPage2 != null) {
                                str3 = webPage2.url;
                                frameLayout = mVar;
                            }
                        } else if (mVarArr2[0].getWebView() != null) {
                            str3 = oVar.y0[0].getWebView().getUrl();
                            frameLayout = oVar.y0[0].f;
                        }
                        o.c(str3, oVar.b0, frameLayout, qyVar, null);
                        break;
                    } else if (num.intValue() == 7) {
                        ti0 ti0Var = new ti0();
                        ti0Var.a = true;
                        e T = LaunchActivity.T();
                        if (T != null) {
                            T.showAsSheet(new zo0(qyVar != null ? new xu(oVar, b3) : null, new uu(oVar, b3)), ti0Var);
                            break;
                        }
                    } else {
                        byte b4 = 3;
                        if (num.intValue() == 8) {
                            ti0 ti0Var2 = new ti0();
                            ti0Var2.a = true;
                            e T2 = LaunchActivity.T();
                            if (T2 != null) {
                                T2.showAsSheet(new qs5(qyVar != null ? new xu(oVar, b4) : null, new uu(oVar, b4)), ti0Var2);
                                break;
                            }
                        } else if (num.intValue() == 9) {
                            if (oVar.y0[0].getWebView() != null) {
                                oVar.y0[0].getWebView().goForward();
                                break;
                            }
                        } else if (num.intValue() != 3) {
                            byte b5 = 4;
                            if (num.intValue() == 4) {
                                if (oVar.y0[0].e()) {
                                    e T3 = LaunchActivity.T();
                                    if (T3 != null) {
                                        ti0 ti0Var3 = new ti0();
                                        ti0Var3.a = true;
                                        T3.showAsSheet(new q4f(new uu(oVar, b4)), ti0Var3);
                                        break;
                                    }
                                } else {
                                    d01 j = g19.j(oVar.P, false, 1, null);
                                    j.w0 = false;
                                    LinearLayout linearLayout = new LinearLayout(oVar.P);
                                    linearLayout.setPadding(0, 0, 0, an.M(4.0f));
                                    linearLayout.setOrientation(1);
                                    or5 or5Var = new or5(oVar.P, (krd) null);
                                    or5Var.setText(qo6.M0(2131750527, null));
                                    linearLayout.addView(or5Var, tzg.t(-2, -2, 51, 3, 1, 3, 0));
                                    linearLayout.addView(new zy(oVar, oVar.P), tzg.t(-1, -2, 51, 3, 0, 3, 0));
                                    or5 or5Var2 = new or5(oVar.P, (krd) null);
                                    or5Var2.setText(qo6.M0(2131750522, null));
                                    linearLayout.addView(or5Var2, tzg.t(-2, -2, 51, 3, 4, 3, 2));
                                    int i6 = 0;
                                    while (i6 < b3) {
                                        Activity activity2 = oVar.P;
                                        me meVar = new me((Context) activity2, (byte) (z ? 1 : 0));
                                        int i7 = ord.c6;
                                        e4a d0 = ord.d0(ord.v0(null, i7, false), b3, -1);
                                        msd M2 = qsd.M(i7);
                                        meVar.setBackground(d0);
                                        qsd.j(meVar, d0, null, M2, null);
                                        RadioButton radioButton = new RadioButton(activity2);
                                        meVar.b = radioButton;
                                        radioButton.setSize(an.M(20.0f));
                                        qsd.O(radioButton, ord.x5, ord.y5, null);
                                        boolean z3 = qo6.a0;
                                        meVar.addView(radioButton, tzg.d(22, 22.0f, (z3 ? 5 : 3) | 48, z3 ? 0 : 22, 13.0f, z3 ? 22 : 0, 0.0f));
                                        TextView textView = new TextView(activity2);
                                        qsd.X(textView, ord.A6, null);
                                        g19.x(textView, 1, 16.0f, 1, 1);
                                        textView.setSingleLine(true);
                                        textView.setGravity((qo6.a0 ? 5 : 3) | 16);
                                        boolean z4 = qo6.a0;
                                        meVar.addView(textView, tzg.d(-1, -1.0f, (z4 ? 5 : 3) | 48, z4 ? 17 : 62, 0.0f, z4 ? 62 : 17, 0.0f));
                                        meVarArr[i6] = meVar;
                                        if (i6 == 0) {
                                            String M0 = qo6.M0(2131751523, null);
                                            Typeface typeface = Typeface.DEFAULT;
                                            textView.setText(M0);
                                            textView.setTypeface(typeface);
                                            meVar.setContentDescription(M0);
                                            meVar.invalidate();
                                        } else if (i6 == 1) {
                                            Typeface typeface2 = Typeface.SERIF;
                                            textView.setText("Serif");
                                            textView.setTypeface(typeface2);
                                            meVar.setContentDescription("Serif");
                                            meVar.invalidate();
                                        }
                                        ((RadioButton) meVarArr[i6].b).a(i6 == oVar.a, false);
                                        meVarArr[i6].setTag(Integer.valueOf(i6));
                                        meVarArr[i6].setOnClickListener(new vu(oVar, b5));
                                        linearLayout.addView(meVarArr[i6], tzg.o(-1, 50));
                                        i6++;
                                        b3 = 2;
                                    }
                                    j.Q = linearLayout;
                                    oVar.M = j;
                                    oVar.Y(j);
                                    break;
                                }
                            } else if (num.intValue() != 5) {
                                if (num.intValue() == 10 && (x4fVar = oVar.y0[0].I) != null && x4fVar.b() != null) {
                                    oVar.e(x4fVar.b(), null, 1);
                                    break;
                                }
                            } else if (oVar.y0[0].e() && oVar.y0[0].getWebView() != null) {
                                oVar.y0[0].getWebView().reload();
                                break;
                            }
                        } else {
                            boolean e3 = oVar.y0[0].e();
                            m[] mVarArr3 = oVar.y0;
                            if (!e3) {
                                TLRPC.WebPage webPage3 = mVarArr3[0].c.I;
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
                                str = oVar.y0[0].getWebView().getUrl();
                                str2 = oVar.y0[0].getWebView().getOpenURL();
                                file = null;
                            }
                            Activity activity3 = oVar.P;
                            if (activity3 != null && !activity3.isFinishing()) {
                                if (file != null) {
                                    String F = hk4.F(file);
                                    Pattern pattern = uy6.a;
                                    an.w2(file, null, ("diff".equalsIgnoreCase(F) || "patch".equalsIgnoreCase(F)) ? "text/x-diff" : "text/markdown", oVar.P, null, true);
                                    break;
                                } else if (str != null) {
                                    String L0 = an.L0(str2, true);
                                    String L02 = an.L0(str, true);
                                    ev evVar = new ev(oVar, str, z2 ? 1 : 0);
                                    vo7 vo7Var = new vo7(oVar, L02, L0, b4);
                                    if (!oVar.y0[0].e() || !kq7.w1(oVar.b0).X2(L02) || kq7.w1(oVar.b0).V2(true)) {
                                        evVar.run();
                                        break;
                                    } else {
                                        dl.l0(activity, null, str, true, new vi2(vo7Var, evVar, b4));
                                        break;
                                    }
                                }
                            }
                        }
                    }
                }
                break;
            case 4:
                m mVar2 = (m) obj3;
                Activity activity4 = (Activity) obj2;
                String str8 = (String) obj;
                if (!TextUtils.isEmpty(str8) && mVar2.getWebView() != null) {
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str8.trim());
                    an.c(spannableStringBuilder, 1, false, true);
                    URLSpan[] uRLSpanArr = (URLSpan[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), URLSpan.class);
                    int length = spannableStringBuilder.length();
                    int i8 = 0;
                    while (i3 < uRLSpanArr.length) {
                        length = Math.min(spannableStringBuilder.getSpanStart(uRLSpanArr[i3]), length);
                        i8 = Math.max(spannableStringBuilder.getSpanEnd(uRLSpanArr[i3]), i8);
                        i3++;
                    }
                    Pattern pattern2 = Utilities.a;
                    try {
                        uri = Uri.parse(str8);
                    } catch (Exception unused) {
                        uri = null;
                    }
                    if (uri == null || !TextUtils.equals(uri.getScheme(), "javascript")) {
                        if ((uRLSpanArr.length <= 0 || length != 0 || i8 <= 0) && (uri == null || uri.getScheme() == null)) {
                            ib.b(activity4, str8);
                            cy0 webView = mVar2.getWebView();
                            String str9 = zda.a().b;
                            webView.loadUrl(str9 != null ? str9 + URLEncoder.encode(str8) : null);
                            break;
                        } else {
                            if (uri != null && uri.getScheme() == null && uri.getHost() == null && uri.getPath() != null) {
                                str8 = g31.x(uri, "https", null, uri.getEncodedPath(), "/");
                            }
                            mVar2.getWebView().loadUrl(str8);
                            break;
                        }
                    }
                }
                break;
            case 5:
                an.h3(new h57(obj3, obj, obj2, (byte) 15));
                break;
            case 6:
                nt0 nt0Var = (nt0) obj3;
                pw0 pw0Var = (pw0) obj2;
                int[] iArr = (int[]) obj;
                nt0Var.getClass();
                boolean z5 = false;
                while (i3 < iArr.length) {
                    if (iArr[i3] == 0) {
                        z5 = true;
                    }
                    i3++;
                }
                nt0Var.d = true;
                nt0Var.e = true;
                nt0Var.j();
                Iterator it = nt0Var.f.iterator();
                while (it.hasNext()) {
                    ((Runnable) it.next()).run();
                }
                pw0Var.a(Boolean.TRUE, Boolean.valueOf(z5));
                break;
            case 7:
                nt0 nt0Var2 = (nt0) obj3;
                g49 g49Var = (g49) obj2;
                int[] iArr2 = (int[]) obj;
                boolean z6 = false;
                while (i3 < iArr2.length) {
                    if (iArr2[i3] == 0) {
                        z6 = true;
                    }
                    i3++;
                }
                nt0Var2.d = z6;
                nt0Var2.e = z6;
                nt0Var2.j();
                Iterator it2 = nt0Var2.f.iterator();
                while (it2.hasNext()) {
                    ((Runnable) it2.next()).run();
                }
                if (g49Var != null) {
                    g49Var.run();
                    break;
                }
                break;
            case 8:
                ((File[]) obj3)[0] = (File) obj;
                ((uu0) obj2).run();
                break;
            case 9:
                ((iz0) obj3).d.H.D((String) obj2, (String) obj, false);
                break;
            case 10:
                p01 p01Var = (p01) obj3;
                o01 o01Var = (o01) obj2;
                e eVar = (e) obj;
                if (eVar != null) {
                    if ((eVar instanceof rx1) && (eu1Var = (rx1Var = (rx1) eVar).e0) != null) {
                        eu1Var.W();
                        rx1Var.e0.R0(true, false, true);
                    }
                    if (eVar.getContext() != null && eVar.getParentActivity() != null) {
                        nz0 nz0Var = new nz0(eVar.getContext(), eVar.getResourceProvider());
                        nz0Var.p0 = eVar.getParentActivity();
                        if (o01Var != null && o01Var.a != null) {
                            nz0Var.J0 = true;
                            boolean z7 = o01Var.o;
                            nz0Var.a0 = z7;
                            if (z7) {
                                nz0Var.A(o01Var.r, false);
                            }
                            if (o01Var.n) {
                                i = o01Var.q;
                            } else {
                                int i9 = o01Var.p;
                                if (i9 < 0) {
                                    i9 = ord.X5;
                                }
                                i = ord.u0(i9, nz0Var.J);
                            }
                            nz0Var.y(i, o01Var.n, false);
                            nz0Var.D(o01Var.s, false);
                            nz0Var.K0 = o01Var.j;
                            nz0Var.L0 = o01Var.k;
                            boolean z8 = o01Var.u;
                            nz0Var.B0 = z8;
                            fz0 fz0Var = nz0Var.H;
                            fz0Var.setIsBackButtonVisible(z8);
                            nz0Var.x.setAllowSwipes(o01Var.l);
                            an.Q3(nz0Var.b0.getBackButton(), nz0Var.B0 ? R.drawable.ic_ab_back : R.drawable.ic_close_white);
                            ss0 ss0Var = nz0Var.r0;
                            if (ss0Var != null) {
                                boolean z9 = nz0Var.B0;
                                ss0Var.O = z9;
                                ss0Var.P.e(z9);
                                ss0Var.invalidate();
                            }
                            nz0Var.w0 = o01Var.y;
                            nz0Var.E0 = Boolean.valueOf(o01Var.B);
                            nz0Var.F0 = o01Var.C;
                            ou0 ou0Var = o01Var.K;
                            nz0Var.G0 = ou0Var;
                            if (ou0Var != null) {
                                mu0 mu0Var = ou0Var.r;
                                SensorManager sensorManager = ou0Var.a;
                                if (ou0Var.l) {
                                    ou0Var.l = false;
                                    if (sensorManager != null) {
                                        Sensor sensor = ou0Var.b;
                                        if (sensor != null) {
                                            f = 0.721f;
                                            sensorManager.registerListener(ou0Var.n, sensor, ou0.a(ou0Var.c));
                                        } else {
                                            f = 0.721f;
                                        }
                                        Sensor sensor2 = ou0Var.d;
                                        if (sensor2 != null) {
                                            sensorManager.registerListener(ou0Var.p, sensor2, ou0.a(ou0Var.e));
                                        }
                                        Sensor sensor3 = ou0Var.g;
                                        if (sensor3 != null) {
                                            sensorManager.registerListener(mu0Var, sensor3, ou0.a(ou0Var.h));
                                        }
                                        Sensor sensor4 = ou0Var.f;
                                        if (sensor4 != null) {
                                            sensorManager.registerListener(mu0Var, sensor4, ou0.a(ou0Var.h));
                                        }
                                        Sensor sensor5 = ou0Var.i;
                                        if (sensor5 != null) {
                                            sensorManager.registerListener(ou0Var.t, sensor5, ou0.a(ou0Var.j));
                                        }
                                        jrVar = o01Var.w;
                                        if (jrVar != null) {
                                            jz0 jz0Var = nz0Var.q0;
                                            int totalHeight = jz0Var.getTotalHeight();
                                            jz0Var.e = jrVar;
                                            rr0[] rr0VarArr = jz0Var.f;
                                            tr0.b(rr0VarArr[0].l, (sr0) jrVar.c, false);
                                            tr0.b(rr0VarArr[1].l, (sr0) jrVar.d, false);
                                            jz0Var.invalidate();
                                            if (totalHeight != jz0Var.getTotalHeight() && jz0Var.r != null) {
                                                int totalHeight2 = jz0Var.getTotalHeight();
                                                Runnable runnable = jz0Var.r;
                                                if (totalHeight < totalHeight2) {
                                                    an.i3(runnable, 200L);
                                                } else {
                                                    runnable.run();
                                                }
                                            }
                                            int i10 = jrVar.b;
                                            Paint paint = jz0Var.a;
                                            jz0Var.e.b = i10;
                                            paint.setColor(i10);
                                            jz0Var.d.a(i10, true);
                                        }
                                        nz0Var.C(o01Var.z, false, o01Var.A);
                                        o6f o6fVar = o01Var.a;
                                        nz0Var.L = o6fVar == null ? o6fVar.a : mfe.w0;
                                        cy0Var = o01Var.b;
                                        if (cy0Var == null) {
                                            cy0Var.onResume();
                                            fz0Var.L(nz0Var.L, o01Var.b, o01Var.d, o01Var.f, o01Var.e);
                                            boolean z10 = o01Var.t || o01Var.b.b;
                                            String str10 = o01Var.x;
                                            fz0Var.e("setState(" + z10 + ", " + str10 + ")");
                                            fz0Var.R = z10;
                                            fz0Var.b = str10;
                                            if (ord.I.o() != o01Var.D) {
                                                fz0Var.w();
                                            }
                                        } else {
                                            o6fVar.q = null;
                                            o6fVar.r = 0L;
                                        }
                                        nz0Var.x(eVar, o01Var.a);
                                        nz0Var.g0 = o01Var.v;
                                        if (o01Var.G) {
                                            nz0Var.a1 = true;
                                            nz0Var.j();
                                            zx zxVar = nz0Var.c1;
                                            String r2 = nz0Var.o() ? nz0Var.A0.e : zfe.r(kq7.w1(nz0Var.L).b2(Long.valueOf(nz0Var.M)));
                                            String str11 = o01Var.H;
                                            nz0Var.b1 = str11;
                                            zxVar.a(r2, str11);
                                            zx zxVar2 = nz0Var.c1;
                                            Paint paint2 = nz0Var.U;
                                            zxVar2.b(an.B(paint2.getColor()) <= f, false);
                                            nz0Var.c1.setBackgroundColor(paint2.getColor());
                                            nz0Var.c1.setVisibility(0);
                                            nz0Var.c1.setAlpha(1.0f);
                                        }
                                        nz0Var.t(o01Var.L);
                                        p01Var.h(p01Var.x, o01Var, false);
                                        nz0Var.show();
                                        break;
                                    }
                                }
                            }
                            f = 0.721f;
                            jrVar = o01Var.w;
                            if (jrVar != null) {
                            }
                            nz0Var.C(o01Var.z, false, o01Var.A);
                            o6f o6fVar2 = o01Var.a;
                            nz0Var.L = o6fVar2 == null ? o6fVar2.a : mfe.w0;
                            cy0Var = o01Var.b;
                            if (cy0Var == null) {
                            }
                            nz0Var.x(eVar, o01Var.a);
                            nz0Var.g0 = o01Var.v;
                            if (o01Var.G) {
                            }
                            nz0Var.t(o01Var.L);
                            p01Var.h(p01Var.x, o01Var, false);
                            nz0Var.show();
                        }
                    }
                }
                break;
            case 11:
                u01 u01Var = (u01) obj2;
                ((o01) obj3).m = (Bitmap) obj;
                u01Var.d().setDrawingFromOverlay(false);
                u01Var.release();
                break;
            case 12:
                w01 w01Var = (w01) obj2;
                x01 x01Var = (x01) ((t01) obj3).q;
                if (((Boolean) obj).booleanValue()) {
                    w01Var.a(1.0f);
                    if (x01Var.a.getTabs().isEmpty()) {
                        x01Var.a(false);
                        break;
                    }
                } else {
                    w01Var.a(0.0f);
                    break;
                }
                break;
            case 13:
                View view = (View) obj3;
                e71 e71Var = (e71) obj2;
                Runnable runnable2 = (Runnable) obj;
                if (view != null) {
                    view.requestFocus();
                }
                an.x1(e71Var);
                an.i3(runnable2, 80L);
                break;
            case 14:
                ef1 ef1Var = (ef1) obj3;
                jf1 jf1Var = (jf1) obj2;
                Boolean bool = (Boolean) obj;
                ef1Var.a.r(bool.booleanValue());
                ef1Var.f(bool.booleanValue() ? jf1Var : null);
                break;
            case 15:
                uj1 uj1Var = (uj1) obj3;
                qhe qheVar = (qhe) obj2;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj;
                boolean startsWith = tL_error2.text.startsWith("FLOOD_WAIT");
                String str12 = tL_error2.text;
                if (startsWith) {
                    uj1Var.f = Utilities.z(str12).intValue();
                } else if (str12.startsWith("BOOSTS_EMPTY")) {
                    uj1Var.b = true;
                }
                uj1Var.a = false;
                qheVar.a(uj1Var);
                break;
            case 16:
                uk1 uk1Var = (uk1) obj3;
                TLRPC.Chat chat = (TLRPC.Chat) obj2;
                opc opcVar = (opc) obj;
                uk1Var.c = opcVar;
                if (opcVar != null) {
                    int i11 = opcVar.level;
                    uk1Var.b = i11;
                    if (chat != null) {
                        chat.flags |= 1024;
                        chat.level = i11;
                    }
                }
                uk1Var.m1(true);
                z71 z71Var2 = uk1Var.T;
                if (z71Var2 != null) {
                    z71Var2.setLoading(false);
                    break;
                }
                break;
            case 17:
                lk1 lk1Var = (lk1) obj3;
                bq7 bq7Var = (bq7) obj2;
                View view2 = (View) obj;
                if (view2 instanceof kk1) {
                    kk1 kk1Var = (kk1) view2;
                    kk1Var.setBackgroundColor(ord.u0(ord.X5, lk1Var.a));
                    lk1Var.b.getClass();
                    int U = RecyclerView.U(view2);
                    if (bq7Var != null) {
                        ArrayList arrayList = bq7Var.c;
                        if (U >= 0 && U < arrayList.size()) {
                            kk1Var.a((aq7) arrayList.get(U));
                        }
                    }
                    view2.invalidate();
                    break;
                }
                break;
            case 18:
                kh6 kh6Var = (kh6) obj2;
                kh6Var.n1((uj1) obj);
                ((jm1) obj3).p0.showDialog(kh6Var);
                break;
            case 19:
                ((rx1) obj3).aa((zp5[]) obj2, (y66) obj);
                break;
            case 20:
                rx1 rx1Var2 = (rx1) obj3;
                rx1Var2.getClass();
                cbd cbdVar = new cbd();
                cbdVar.peer = rx1Var2.getMessagesController().n1(rx1Var2.q6);
                cbdVar.shortcut_id = ((oi9) obj2).a;
                rx1Var2.getConnectionsManager().sendRequest(cbdVar, null);
                eu1 eu1Var2 = rx1Var2.e0;
                if (eu1Var2 != null) {
                    eu1Var2.setFieldText(null);
                    break;
                }
                break;
            case 21:
                rx1 rx1Var3 = (rx1) obj3;
                rx1Var3.getClass();
                upa b6 = upa.b((String) obj2, rx1Var3.q6, rx1Var3.K5, rx1Var3.q4, null, false, null, null, null, true, 0, 0, null, false);
                b6.K = rx1Var3.h7();
                b6.S = ((Long) obj).longValue();
                b6.T = rx1Var3.t7();
                b6.V = rx1Var3.D5;
                rx1Var3.getSendMessagesHelper().q0(b6);
                rx1Var3.e0.setFieldText("");
                rx1Var3.M7(false);
                break;
            case 22:
                rx1 rx1Var4 = (rx1) obj3;
                TLRPC.BotInlineResult botInlineResult = (TLRPC.BotInlineResult) obj2;
                Long l = (Long) obj;
                if (rx1Var4.k4 == 1) {
                    dl.I(rx1Var4.getParentActivity(), rx1Var4.q6, new dg((Object) rx1Var4, (Object) botInlineResult, (Object) l, (byte) 12), rx1Var4.Na);
                    break;
                } else {
                    rx1Var4.Kb(botInlineResult, true, 0, l.longValue());
                    break;
                }
            case 23:
                rx1 rx1Var5 = (rx1) obj3;
                df[] dfVarArr = (df[]) obj2;
                rpc rpcVar = (rpc) obj;
                try {
                    dfVarArr[0].dismiss();
                } catch (Throwable unused2) {
                }
                dfVarArr[0] = null;
                if (rpcVar != null) {
                    if (rpcVar.votes_graph instanceof TL_stats.TL_statsGraphError) {
                        sw2.v(null, 2131746721, x51.b0(rx1Var5), R.raw.timer_toast, 24);
                        break;
                    } else {
                        new iz8(rx1Var5.getParentActivity(), rx1Var5.Na, rpcVar).show();
                        break;
                    }
                }
                break;
            case 24:
                rx1 rx1Var6 = (rx1) obj3;
                vh7 vh7Var = (vh7) obj2;
                TLRPC.SuggestedPost c = ((kk7) obj).c();
                if (vh7Var != null && vh7Var.k != null) {
                    rx1Var6.getMessagesController().e(vh7Var, c);
                    break;
                }
                break;
            case 25:
                ((rx1) obj3).nc = true;
                ((xk1) obj2).run();
                break;
            case 26:
                oi9 oi9Var = (oi9) obj2;
                String str13 = (String) obj;
                rx1 rx1Var7 = ((it1) obj3).b;
                if (oi9Var != null) {
                    i2 = ((e) rx1Var7).currentAccount;
                    pi9.f(i2).k(oi9Var.a, str13);
                }
                rx1Var7.j4 = str13;
                rx1Var7.t1.setTitle(str13);
                break;
            case 27:
                vh7 vh7Var2 = (vh7) obj2;
                Long l2 = (Long) obj;
                rx1 rx1Var8 = ((bx1) obj3).a;
                if (rx1Var8.y5()) {
                    upa b7 = upa.b(vh7Var2.F0(), rx1Var8.q6, rx1Var8.K5, rx1Var8.q4, null, false, null, null, null, true, 0, 0, null, false);
                    b7.K = rx1Var8.h7();
                    b7.Y = l2.longValue();
                    rx1Var8.getSendMessagesHelper().q0(b7);
                    break;
                }
                break;
            case 28:
                b(obj);
                break;
            default:
                bx1 bx1Var = (bx1) obj3;
                x0 x0Var = (x0) obj2;
                boolean booleanValue = ((Boolean) obj).booleanValue();
                rx1 rx1Var9 = bx1Var.a;
                if (booleanValue) {
                    rx1Var9.getMessagesController().Z4(true);
                    x51.b0(rx1Var9).P(R.raw.chats_infotip, an.I2(an.S2(qo6.M0(2131745130, null), -1, 2, new jw1(bx1Var, b2), null), true)).k(true);
                    x0Var.a(Boolean.TRUE);
                    break;
                } else {
                    x51.b0(rx1Var9).I(R.raw.error, qo6.M0(2131754296, null), qo6.M0(2131754297, null)).j();
                    break;
                }
        }
    }
}
