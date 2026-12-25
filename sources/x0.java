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
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.tlgen.TLMethod_messages_sendQuickReplyMessages;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.RadioButton;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.m;
import org.telegram.ui.o;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class x0 implements cxc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ x0(Object obj, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    private final void b(Object obj) {
        gx1 gx1Var = (gx1) this.c;
        dg2 dg2Var = (dg2) this.b;
        wx1 wx1Var = gx1Var.a;
        if (!((Boolean) obj).booleanValue()) {
            if (dg2Var.getMessageObject() != null) {
                dg2Var.getMessageObject().u2 = Boolean.FALSE;
            }
            dg2Var.a4();
            return;
        }
        for (int i = 0; i < wx1Var.E0.getChildCount(); i++) {
            View childAt = wx1Var.E0.getChildAt(i);
            if (childAt instanceof dg2) {
                dg2 dg2Var2 = (dg2) childAt;
                if (dg2Var2.getMessageObject() != null && dg2Var2.getMessageObject().A4()) {
                    dg2Var2.a4();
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
    @Override // cxc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj) {
        TLRPC.Document document;
        hkd hkdVar;
        String str;
        String str2;
        File file;
        String str3;
        FrameLayout frameLayout;
        String str4;
        Uri uri;
        int i;
        float f;
        lr lrVar;
        gy0 gy0Var;
        wx1 wx1Var;
        ju1 ju1Var;
        int i2;
        byte b = this.a;
        byte b2 = 8;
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
                        y0Var.h.k(tz5.b(document), "24_24", tz5.c(mk4.y(document.thumbs, 24, false, null, false), document), "24_24", s24.g(str5), null);
                        break;
                    }
                }
                break;
            case 1:
                nc ncVar = (nc) obj3;
                String str6 = (String) obj2;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj;
                yz0 yz0Var = ncVar.c;
                t04 t04Var = ncVar.f2;
                ncVar.k2 = false;
                d81 d81Var = ncVar.i2;
                d81Var.setLoading(false);
                TL_agent.agentProvider agentprovider = ncVar.j2;
                if (agentprovider != null) {
                    d81Var.i(uo6.a0(null, null, 2131754282, agentprovider.title), true, true);
                }
                ncVar.Z0();
                if (tL_error == null) {
                    cn.x1(t04Var.d);
                    ncVar.dismiss();
                    j59 j59Var = ncVar.W1;
                    if (j59Var != null) {
                        j59Var.a(str6);
                        break;
                    }
                } else if ("AGENT_KEY_INVALID".equals(tL_error.text)) {
                    ncVar.Y0(true);
                    cn.E3(-6.0f, t04Var, null);
                    break;
                } else if ("AGENT_PROVIDER_UNAVAILABLE".equals(tL_error.text)) {
                    bxb.v(null, 2131754263, new b61(yz0Var, ncVar.K0), null);
                    break;
                } else {
                    boolean equals = "AGENT_NOT_AVAILABLE".equals(tL_error.text);
                    z6c z6cVar = ncVar.K0;
                    if (equals) {
                        bxb.v(null, 2131754268, new b61(yz0Var, z6cVar), null);
                        break;
                    } else {
                        new b61(yz0Var, z6cVar).g0(tL_error, false);
                        break;
                    }
                }
                break;
            case 2:
                ze zeVar = (ze) obj3;
                Float f2 = (Float) obj;
                if (zeVar.n == ((ValueAnimator[]) obj2)[0]) {
                    xe xeVar = zeVar.k;
                    float floatValue = f2.floatValue();
                    if (xeVar.b != floatValue) {
                        xeVar.b = floatValue;
                        xeVar.invalidate();
                    }
                    ef efVar = zeVar.o;
                    ho0 ho0Var = efVar.H0;
                    if (ho0Var != null) {
                        ho0Var.updateColors();
                        efVar.b1.invalidate();
                        break;
                    }
                }
                break;
            case 3:
                o oVar = (o) obj3;
                Activity activity = (Activity) obj2;
                Integer num = (Integer) obj;
                sy syVar = oVar.O;
                me[] meVarArr = oVar.X0;
                if ((!oVar.y0[0].b() || oVar.y0[0].c.I != null) && oVar.P != null) {
                    if (num.intValue() == 1) {
                        vv vvVar = oVar.l0;
                        int M = cn.M(56.0f);
                        oVar.N0 = M;
                        vvVar.setHeight(M);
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
                        String r = ly0.r(str4);
                        oVar.Y(new jwa(oVar.P, null, r, false, r, false, cn.B(oVar.l0.getBackgroundColor()) < 0.721f ? new ab3() : null));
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
                        o.c(str3, oVar.b0, frameLayout, syVar, null);
                        break;
                    } else if (num.intValue() == 7) {
                        wi0 wi0Var = new wi0();
                        wi0Var.a = true;
                        e T = LaunchActivity.T();
                        if (T != null) {
                            T.showAsSheet(new cp0(syVar != null ? new zu(oVar, b3) : null, new wu(oVar, b3)), wi0Var);
                            break;
                        }
                    } else {
                        byte b4 = 3;
                        if (num.intValue() == 8) {
                            wi0 wi0Var2 = new wi0();
                            wi0Var2.a = true;
                            e T2 = LaunchActivity.T();
                            if (T2 != null) {
                                T2.showAsSheet(new vs5(syVar != null ? new zu(oVar, b4) : null, new wu(oVar, b4)), wi0Var2);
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
                                        wi0 wi0Var3 = new wi0();
                                        wi0Var3.a = true;
                                        T3.showAsSheet(new akd(new wu(oVar, b4)), wi0Var3);
                                        break;
                                    }
                                } else {
                                    h01 j = k09.j(oVar.P, false, 1, null);
                                    j.w0 = false;
                                    LinearLayout linearLayout = new LinearLayout(oVar.P);
                                    linearLayout.setPadding(0, 0, 0, cn.M(4.0f));
                                    linearLayout.setOrientation(1);
                                    tr5 tr5Var = new tr5(oVar.P, (z6c) null);
                                    tr5Var.setText(uo6.M0(2131750527, null));
                                    linearLayout.addView(tr5Var, eff.t(-2, -2, 51, 3, 1, 3, 0));
                                    linearLayout.addView(new bz(oVar, oVar.P), eff.t(-1, -2, 51, 3, 0, 3, 0));
                                    tr5 tr5Var2 = new tr5(oVar.P, (z6c) null);
                                    tr5Var2.setText(uo6.M0(2131750522, null));
                                    linearLayout.addView(tr5Var2, eff.t(-2, -2, 51, 3, 4, 3, 2));
                                    int i6 = 0;
                                    while (i6 < b3) {
                                        Activity activity2 = oVar.P;
                                        me meVar = new me((Context) activity2, (byte) (z ? 1 : 0));
                                        int i7 = d7c.c6;
                                        k3a d0 = d7c.d0(d7c.v0(null, i7, false), b3, -1);
                                        b8c M2 = f8c.M(i7);
                                        meVar.setBackground(d0);
                                        f8c.j(meVar, d0, null, M2, null);
                                        RadioButton radioButton = new RadioButton(activity2);
                                        meVar.b = radioButton;
                                        radioButton.setSize(cn.M(20.0f));
                                        f8c.O(radioButton, d7c.x5, d7c.y5, null);
                                        boolean z3 = uo6.a0;
                                        meVar.addView(radioButton, eff.d(22, 22.0f, (z3 ? 5 : 3) | 48, z3 ? 0 : 22, 13.0f, z3 ? 22 : 0, 0.0f));
                                        TextView textView = new TextView(activity2);
                                        f8c.X(textView, d7c.A6, null);
                                        k09.x(textView, 1, 16.0f, 1, 1);
                                        textView.setSingleLine(true);
                                        textView.setGravity((uo6.a0 ? 5 : 3) | 16);
                                        boolean z4 = uo6.a0;
                                        meVar.addView(textView, eff.d(-1, -1.0f, (z4 ? 5 : 3) | 48, z4 ? 17 : 62, 0.0f, z4 ? 62 : 17, 0.0f));
                                        meVarArr[i6] = meVar;
                                        if (i6 == 0) {
                                            String M0 = uo6.M0(2131751523, null);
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
                                        meVarArr[i6].setOnClickListener(new xu(oVar, b5));
                                        linearLayout.addView(meVarArr[i6], eff.o(-1, 50));
                                        i6++;
                                        b3 = 2;
                                    }
                                    j.Q = linearLayout;
                                    oVar.M = j;
                                    oVar.Y(j);
                                    break;
                                }
                            } else if (num.intValue() != 5) {
                                if (num.intValue() == 10 && (hkdVar = oVar.y0[0].I) != null && hkdVar.b() != null) {
                                    oVar.e(hkdVar.b(), null, 1);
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
                                    String F = mk4.F(file);
                                    Pattern pattern = my6.a;
                                    cn.w2(file, null, ("diff".equalsIgnoreCase(F) || "patch".equalsIgnoreCase(F)) ? "text/x-diff" : "text/markdown", oVar.P, null, true);
                                    break;
                                } else if (str != null) {
                                    String L0 = cn.L0(str2, true);
                                    String L02 = cn.L0(str, true);
                                    gv gvVar = new gv(oVar, str, z2 ? 1 : 0);
                                    se seVar = new se(oVar, L02, L0, b3);
                                    if (!oVar.y0[0].e() || !cq7.w1(oVar.b0).X2(L02) || cq7.w1(oVar.b0).V2(true)) {
                                        gvVar.run();
                                        break;
                                    } else {
                                        el.l0(activity, null, str, true, new cj2(seVar, gvVar, b4));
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
                    cn.c(spannableStringBuilder, 1, false, true);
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
                            gy0 webView = mVar2.getWebView();
                            String str9 = hda.a().b;
                            webView.loadUrl(str9 != null ? str9 + URLEncoder.encode(str8) : null);
                            break;
                        } else {
                            if (uri != null && uri.getScheme() == null && uri.getHost() == null && uri.getPath() != null) {
                                str8 = k31.x(uri, "https", null, uri.getEncodedPath(), "/");
                            }
                            mVar2.getWebView().loadUrl(str8);
                            break;
                        }
                    }
                }
                break;
            case 5:
                cn.g3(new z47(obj3, obj, obj2, (byte) 15));
                break;
            case 6:
                rt0 rt0Var = (rt0) obj3;
                tw0 tw0Var = (tw0) obj2;
                int[] iArr = (int[]) obj;
                rt0Var.getClass();
                boolean z5 = false;
                while (i3 < iArr.length) {
                    if (iArr[i3] == 0) {
                        z5 = true;
                    }
                    i3++;
                }
                rt0Var.d = true;
                rt0Var.e = true;
                rt0Var.j();
                Iterator it = rt0Var.f.iterator();
                while (it.hasNext()) {
                    ((Runnable) it.next()).run();
                }
                tw0Var.a(Boolean.TRUE, Boolean.valueOf(z5));
                break;
            case 7:
                rt0 rt0Var2 = (rt0) obj3;
                x39 x39Var = (x39) obj2;
                int[] iArr2 = (int[]) obj;
                boolean z6 = false;
                while (i3 < iArr2.length) {
                    if (iArr2[i3] == 0) {
                        z6 = true;
                    }
                    i3++;
                }
                rt0Var2.d = z6;
                rt0Var2.e = z6;
                rt0Var2.j();
                Iterator it2 = rt0Var2.f.iterator();
                while (it2.hasNext()) {
                    ((Runnable) it2.next()).run();
                }
                if (x39Var != null) {
                    x39Var.run();
                    break;
                }
                break;
            case 8:
                ((File[]) obj3)[0] = (File) obj;
                ((zu0) obj2).run();
                break;
            case 9:
                ((mz0) obj3).d.H.D((String) obj2, (String) obj, false);
                break;
            case 10:
                u01 u01Var = (u01) obj3;
                t01 t01Var = (t01) obj2;
                e eVar = (e) obj;
                if (eVar != null) {
                    if ((eVar instanceof wx1) && (ju1Var = (wx1Var = (wx1) eVar).e0) != null) {
                        ju1Var.W();
                        wx1Var.e0.R0(true, false, true);
                    }
                    if (eVar.getContext() != null && eVar.getParentActivity() != null) {
                        rz0 rz0Var = new rz0(eVar.getContext(), eVar.getResourceProvider());
                        rz0Var.p0 = eVar.getParentActivity();
                        if (t01Var != null && t01Var.a != null) {
                            rz0Var.J0 = true;
                            boolean z7 = t01Var.o;
                            rz0Var.a0 = z7;
                            if (z7) {
                                rz0Var.A(t01Var.r, false);
                            }
                            if (t01Var.n) {
                                i = t01Var.q;
                            } else {
                                int i9 = t01Var.p;
                                if (i9 < 0) {
                                    i9 = d7c.X5;
                                }
                                i = d7c.u0(i9, rz0Var.J);
                            }
                            rz0Var.y(i, t01Var.n, false);
                            rz0Var.D(t01Var.s, false);
                            rz0Var.K0 = t01Var.j;
                            rz0Var.L0 = t01Var.k;
                            boolean z8 = t01Var.u;
                            rz0Var.B0 = z8;
                            jz0 jz0Var = rz0Var.H;
                            jz0Var.setIsBackButtonVisible(z8);
                            rz0Var.x.setAllowSwipes(t01Var.l);
                            cn.P3(rz0Var.b0.getBackButton(), rz0Var.B0 ? R.drawable.ic_ab_back : R.drawable.ic_close_white);
                            ws0 ws0Var = rz0Var.r0;
                            if (ws0Var != null) {
                                boolean z9 = rz0Var.B0;
                                ws0Var.O = z9;
                                ws0Var.P.e(z9);
                                ws0Var.invalidate();
                            }
                            rz0Var.w0 = t01Var.y;
                            rz0Var.E0 = Boolean.valueOf(t01Var.B);
                            rz0Var.F0 = t01Var.C;
                            su0 su0Var = t01Var.K;
                            rz0Var.G0 = su0Var;
                            if (su0Var != null) {
                                qu0 qu0Var = su0Var.r;
                                SensorManager sensorManager = su0Var.a;
                                if (su0Var.l) {
                                    su0Var.l = false;
                                    if (sensorManager != null) {
                                        Sensor sensor = su0Var.b;
                                        if (sensor != null) {
                                            f = 0.721f;
                                            sensorManager.registerListener(su0Var.n, sensor, su0.a(su0Var.c));
                                        } else {
                                            f = 0.721f;
                                        }
                                        Sensor sensor2 = su0Var.d;
                                        if (sensor2 != null) {
                                            sensorManager.registerListener(su0Var.p, sensor2, su0.a(su0Var.e));
                                        }
                                        Sensor sensor3 = su0Var.g;
                                        if (sensor3 != null) {
                                            sensorManager.registerListener(qu0Var, sensor3, su0.a(su0Var.h));
                                        }
                                        Sensor sensor4 = su0Var.f;
                                        if (sensor4 != null) {
                                            sensorManager.registerListener(qu0Var, sensor4, su0.a(su0Var.h));
                                        }
                                        Sensor sensor5 = su0Var.i;
                                        if (sensor5 != null) {
                                            sensorManager.registerListener(su0Var.t, sensor5, su0.a(su0Var.j));
                                        }
                                        lrVar = t01Var.w;
                                        if (lrVar != null) {
                                            nz0 nz0Var = rz0Var.q0;
                                            int totalHeight = nz0Var.getTotalHeight();
                                            nz0Var.e = lrVar;
                                            vr0[] vr0VarArr = nz0Var.f;
                                            xr0.b(vr0VarArr[0].l, (wr0) lrVar.c, false);
                                            xr0.b(vr0VarArr[1].l, (wr0) lrVar.d, false);
                                            nz0Var.invalidate();
                                            if (totalHeight != nz0Var.getTotalHeight() && nz0Var.r != null) {
                                                int totalHeight2 = nz0Var.getTotalHeight();
                                                Runnable runnable = nz0Var.r;
                                                if (totalHeight < totalHeight2) {
                                                    cn.h3(runnable, 200L);
                                                } else {
                                                    runnable.run();
                                                }
                                            }
                                            int i10 = lrVar.b;
                                            Paint paint = nz0Var.a;
                                            nz0Var.e.b = i10;
                                            paint.setColor(i10);
                                            nz0Var.d.a(i10, true);
                                        }
                                        rz0Var.C(t01Var.z, false, t01Var.A);
                                        amd amdVar = t01Var.a;
                                        rz0Var.L = amdVar == null ? amdVar.a : yuc.w0;
                                        gy0Var = t01Var.b;
                                        if (gy0Var == null) {
                                            gy0Var.onResume();
                                            jz0Var.L(rz0Var.L, t01Var.b, t01Var.d, t01Var.f, t01Var.e);
                                            boolean z10 = t01Var.t || t01Var.b.b;
                                            String str10 = t01Var.x;
                                            jz0Var.e("setState(" + z10 + ", " + str10 + ")");
                                            jz0Var.R = z10;
                                            jz0Var.b = str10;
                                            if (d7c.I.o() != t01Var.D) {
                                                jz0Var.w();
                                            }
                                        } else {
                                            amdVar.q = null;
                                            amdVar.r = 0L;
                                        }
                                        rz0Var.x(eVar, t01Var.a);
                                        rz0Var.g0 = t01Var.v;
                                        if (t01Var.G) {
                                            rz0Var.a1 = true;
                                            rz0Var.j();
                                            cy cyVar = rz0Var.c1;
                                            String r2 = rz0Var.o() ? rz0Var.A0.e : lvc.r(cq7.w1(rz0Var.L).b2(Long.valueOf(rz0Var.M)));
                                            String str11 = t01Var.H;
                                            rz0Var.b1 = str11;
                                            cyVar.a(r2, str11);
                                            cy cyVar2 = rz0Var.c1;
                                            Paint paint2 = rz0Var.U;
                                            cyVar2.b(cn.B(paint2.getColor()) <= f, false);
                                            rz0Var.c1.setBackgroundColor(paint2.getColor());
                                            rz0Var.c1.setVisibility(0);
                                            rz0Var.c1.setAlpha(1.0f);
                                        }
                                        rz0Var.t(t01Var.L);
                                        u01Var.h(u01Var.x, t01Var, false);
                                        rz0Var.show();
                                        break;
                                    }
                                }
                            }
                            f = 0.721f;
                            lrVar = t01Var.w;
                            if (lrVar != null) {
                            }
                            rz0Var.C(t01Var.z, false, t01Var.A);
                            amd amdVar2 = t01Var.a;
                            rz0Var.L = amdVar2 == null ? amdVar2.a : yuc.w0;
                            gy0Var = t01Var.b;
                            if (gy0Var == null) {
                            }
                            rz0Var.x(eVar, t01Var.a);
                            rz0Var.g0 = t01Var.v;
                            if (t01Var.G) {
                            }
                            rz0Var.t(t01Var.L);
                            u01Var.h(u01Var.x, t01Var, false);
                            rz0Var.show();
                        }
                    }
                }
                break;
            case 11:
                z01 z01Var = (z01) obj2;
                ((t01) obj3).m = (Bitmap) obj;
                z01Var.d().setDrawingFromOverlay(false);
                z01Var.release();
                break;
            case 12:
                b11 b11Var = (b11) obj2;
                c11 c11Var = (c11) ((y01) obj3).q;
                if (((Boolean) obj).booleanValue()) {
                    b11Var.a(1.0f);
                    if (c11Var.a.getTabs().isEmpty()) {
                        c11Var.a(false);
                        break;
                    }
                } else {
                    b11Var.a(0.0f);
                    break;
                }
                break;
            case 13:
                View view = (View) obj3;
                i71 i71Var = (i71) obj2;
                Runnable runnable2 = (Runnable) obj;
                if (view != null) {
                    view.requestFocus();
                }
                cn.x1(i71Var);
                cn.h3(runnable2, 80L);
                break;
            case 14:
                if1 if1Var = (if1) obj3;
                nf1 nf1Var = (nf1) obj2;
                Boolean bool = (Boolean) obj;
                if1Var.a.o(bool.booleanValue());
                if1Var.f(bool.booleanValue() ? nf1Var : null);
                break;
            case 15:
                yj1 yj1Var = (yj1) obj3;
                cxc cxcVar = (cxc) obj2;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj;
                boolean startsWith = tL_error2.text.startsWith("FLOOD_WAIT");
                String str12 = tL_error2.text;
                if (startsWith) {
                    yj1Var.f = Utilities.z(str12).intValue();
                } else if (str12.startsWith("BOOSTS_EMPTY")) {
                    yj1Var.b = true;
                }
                yj1Var.a = false;
                cxcVar.a(yj1Var);
                break;
            case 16:
                yk1 yk1Var = (yk1) obj3;
                TLRPC.Chat chat = (TLRPC.Chat) obj2;
                TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = (TL_stories.TL_premium_boostsStatus) obj;
                yk1Var.c = tL_premium_boostsStatus;
                if (tL_premium_boostsStatus != null) {
                    int i11 = tL_premium_boostsStatus.level;
                    yk1Var.b = i11;
                    if (chat != null) {
                        chat.flags |= 1024;
                        chat.level = i11;
                    }
                }
                yk1Var.m1(true);
                d81 d81Var2 = yk1Var.T;
                if (d81Var2 != null) {
                    d81Var2.setLoading(false);
                    break;
                }
                break;
            case 17:
                pk1 pk1Var = (pk1) obj3;
                tp7 tp7Var = (tp7) obj2;
                View view2 = (View) obj;
                if (view2 instanceof ok1) {
                    ok1 ok1Var = (ok1) view2;
                    ok1Var.setBackgroundColor(d7c.u0(d7c.X5, pk1Var.a));
                    pk1Var.b.getClass();
                    int U = RecyclerView.U(view2);
                    if (tp7Var != null) {
                        ArrayList arrayList = tp7Var.c;
                        if (U >= 0 && U < arrayList.size()) {
                            ok1Var.a((sp7) arrayList.get(U));
                        }
                    }
                    view2.invalidate();
                    break;
                }
                break;
            case 18:
                ph6 ph6Var = (ph6) obj2;
                ph6Var.n1((yj1) obj);
                ((nm1) obj3).p0.showDialog(ph6Var);
                break;
            case 19:
                ((wx1) obj3).X9((eq5[]) obj2, (d76) obj);
                break;
            case 20:
                wx1 wx1Var2 = (wx1) obj3;
                wx1Var2.getClass();
                TLMethod_messages_sendQuickReplyMessages tLMethod_messages_sendQuickReplyMessages = new TLMethod_messages_sendQuickReplyMessages();
                tLMethod_messages_sendQuickReplyMessages.peer = wx1Var2.getMessagesController().n1(wx1Var2.p6);
                tLMethod_messages_sendQuickReplyMessages.shortcut_id = ((uh9) obj2).a;
                wx1Var2.getConnectionsManager().sendRequest(tLMethod_messages_sendQuickReplyMessages, null);
                ju1 ju1Var2 = wx1Var2.e0;
                if (ju1Var2 != null) {
                    ju1Var2.setFieldText(null);
                    break;
                }
                break;
            case 21:
                wx1 wx1Var3 = (wx1) obj3;
                wx1Var3.getClass();
                cpa b6 = cpa.b((String) obj2, wx1Var3.p6, wx1Var3.J5, wx1Var3.q4, null, false, null, null, null, true, 0, 0, null, false);
                b6.K = wx1Var3.e7();
                b6.S = ((Long) obj).longValue();
                b6.T = wx1Var3.q7();
                b6.V = wx1Var3.C5;
                wx1Var3.getSendMessagesHelper().q0(b6);
                wx1Var3.e0.setFieldText("");
                wx1Var3.J7(false);
                break;
            case 22:
                wx1 wx1Var4 = (wx1) obj3;
                TLRPC.BotInlineResult botInlineResult = (TLRPC.BotInlineResult) obj2;
                Long l = (Long) obj;
                if (wx1Var4.k4 == 1) {
                    el.I(wx1Var4.getParentActivity(), wx1Var4.p6, new eg((Object) wx1Var4, (Object) botInlineResult, (Object) l, (byte) 12), wx1Var4.Ma);
                    break;
                } else {
                    wx1Var4.Hb(botInlineResult, true, 0, l.longValue());
                    break;
                }
            case 23:
                wx1 wx1Var5 = (wx1) obj3;
                ef[] efVarArr = (ef[]) obj2;
                TL_stats.TL_statsPollStats tL_statsPollStats = (TL_stats.TL_statsPollStats) obj;
                try {
                    efVarArr[0].dismiss();
                } catch (Throwable unused2) {
                }
                efVarArr[0] = null;
                if (tL_statsPollStats != null) {
                    if (tL_statsPollStats.votes_graph instanceof TL_stats.TL_statsGraphError) {
                        yw2.v(null, 2131746721, b61.b0(wx1Var5), R.raw.timer_toast, 24);
                        break;
                    } else {
                        new ny8(wx1Var5.getParentActivity(), wx1Var5.Ma, tL_statsPollStats).show();
                        break;
                    }
                }
                break;
            case 24:
                wx1 wx1Var6 = (wx1) obj3;
                qh7 qh7Var = (qh7) obj2;
                TLRPC.SuggestedPost c = ((fk7) obj).c();
                if (qh7Var != null && qh7Var.k != null) {
                    wx1Var6.getMessagesController().e(qh7Var, c);
                    break;
                }
                break;
            case 25:
                ((wx1) obj3).mc = true;
                ((bl1) obj2).run();
                break;
            case 26:
                uh9 uh9Var = (uh9) obj2;
                String str13 = (String) obj;
                wx1 wx1Var7 = ((mt1) obj3).b;
                if (uh9Var != null) {
                    i2 = ((e) wx1Var7).currentAccount;
                    vh9.f(i2).k(uh9Var.a, str13);
                }
                wx1Var7.j4 = str13;
                wx1Var7.t1.setTitle(str13);
                break;
            case 27:
                qh7 qh7Var2 = (qh7) obj2;
                Long l2 = (Long) obj;
                wx1 wx1Var8 = ((gx1) obj3).a;
                if (wx1Var8.x5()) {
                    cpa b7 = cpa.b(qh7Var2.F0(), wx1Var8.p6, wx1Var8.J5, wx1Var8.q4, null, false, null, null, null, true, 0, 0, null, false);
                    b7.K = wx1Var8.e7();
                    b7.Y = l2.longValue();
                    wx1Var8.getSendMessagesHelper().q0(b7);
                    break;
                }
                break;
            case 28:
                b(obj);
                break;
            default:
                gx1 gx1Var = (gx1) obj3;
                x0 x0Var = (x0) obj2;
                boolean booleanValue = ((Boolean) obj).booleanValue();
                wx1 wx1Var9 = gx1Var.a;
                if (booleanValue) {
                    wx1Var9.getMessagesController().Y4(true);
                    b61.b0(wx1Var9).P(R.raw.chats_infotip, cn.H2(cn.R2(uo6.M0(2131745130, null), -1, 2, new ow1(gx1Var, b2), null), true)).k(true);
                    x0Var.a(Boolean.TRUE);
                    break;
                } else {
                    b61.b0(wx1Var9).I(R.raw.error, uo6.M0(2131754296, null), uo6.M0(2131754297, null)).j();
                    break;
                }
        }
    }
}
