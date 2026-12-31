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
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.RadioButton;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.k;
import org.telegram.ui.l;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class x0 implements yjf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ x0(Object obj, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    private final void b(Object obj) {
        iu1 iu1Var = (iu1) this.c;
        x0 x0Var = (x0) this.b;
        boolean booleanValue = ((Boolean) obj).booleanValue();
        wu1 wu1Var = iu1Var.a;
        if (!booleanValue) {
            j41.b0(wu1Var).I(R.raw.error, rf6.M0(2131754296, null), rf6.M0(2131754297, null)).j();
            return;
        }
        wu1Var.getMessagesController().X4(true);
        j41.b0(wu1Var).P(R.raw.chats_infotip, pm.I2(pm.S2(rf6.M0(2131745097, null), -1, 2, new xt1(iu1Var, (byte) 9), null), true)).k(true);
        x0Var.a(Boolean.TRUE);
    }

    /* JADX WARN: Removed duplicated region for block: B:178:0x0417  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x0470  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x047b  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x04e1  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x04ce  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x0473  */
    @Override // yjf
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj) {
        TLRPC.Document document;
        v6g v6gVar;
        String str;
        String str2;
        File file;
        String str3;
        FrameLayout frameLayout;
        String str4;
        Uri uri;
        int i;
        float f;
        yq yqVar;
        sw0 sw0Var;
        wu1 wu1Var;
        xr1 xr1Var;
        int i2;
        byte b = this.a;
        byte b2 = 16;
        boolean z = true;
        boolean z2 = true;
        int i3 = 0;
        Object obj2 = this.b;
        Object obj3 = this.c;
        switch (b) {
            case 0:
                y0 y0Var = (y0) obj3;
                String str5 = (String) obj2;
                dpd dpdVar = (dpd) obj;
                if (dpdVar != null && dpdVar.set != null) {
                    String replace = str5.replace("️", "");
                    int i4 = 0;
                    while (true) {
                        if (i4 < dpdVar.packs.size()) {
                            if (dpdVar.packs.get(i4).documents.isEmpty() || !TextUtils.equals(dpdVar.packs.get(i4).emoticon.replace("️", ""), replace)) {
                                i4++;
                            } else {
                                long longValue = dpdVar.packs.get(i4).documents.get(0).longValue();
                                for (int i5 = 0; i5 < dpdVar.documents.size(); i5++) {
                                    if (dpdVar.documents.get(i5).id == longValue) {
                                        document = dpdVar.documents.get(i5);
                                    }
                                }
                            }
                        }
                    }
                    document = null;
                    if (document != null) {
                        y0Var.h.k(tq5.c(document), "24_24", tq5.d(le4.y(document.thumbs, 24, false, null, false), document), "24_24", wx3.g(str5), null);
                        break;
                    }
                }
                break;
            case 1:
                lc lcVar = (lc) obj3;
                String str6 = (String) obj2;
                jxb jxbVar = (jxb) obj;
                jy0 jy0Var = lcVar.c;
                zv3 zv3Var = lcVar.f2;
                lcVar.k2 = false;
                k61 k61Var = lcVar.i2;
                k61Var.setLoading(false);
                vfd vfdVar = lcVar.j2;
                if (vfdVar != null) {
                    k61Var.i(rf6.a0(null, null, 2131754282, vfdVar.title), true, true);
                }
                lcVar.Z0();
                if (jxbVar == null) {
                    pm.x1(zv3Var.d);
                    lcVar.dismiss();
                    gu8 gu8Var = lcVar.W1;
                    if (gu8Var != null) {
                        gu8Var.a(str6);
                        break;
                    }
                } else if ("AGENT_KEY_INVALID".equals(jxbVar.text)) {
                    lcVar.Y0(true);
                    pm.F3(-6.0f, zv3Var, null);
                    break;
                } else if ("AGENT_PROVIDER_UNAVAILABLE".equals(jxbVar.text)) {
                    loa.v(null, 2131754263, new j41(jy0Var, lcVar.K0), null);
                    break;
                } else {
                    boolean equals = "AGENT_NOT_AVAILABLE".equals(jxbVar.text);
                    wue wueVar = lcVar.K0;
                    if (equals) {
                        loa.v(null, 2131754268, new j41(jy0Var, wueVar), null);
                        break;
                    } else {
                        new j41(jy0Var, wueVar).f0(jxbVar, false);
                        break;
                    }
                }
                break;
            case 2:
                we weVar = (we) obj3;
                Float f2 = (Float) obj;
                if (weVar.n == ((ValueAnimator[]) obj2)[0]) {
                    ue ueVar = weVar.k;
                    float floatValue = f2.floatValue();
                    if (ueVar.b != floatValue) {
                        ueVar.b = floatValue;
                        ueVar.invalidate();
                    }
                    bf bfVar = weVar.o;
                    cn0 cn0Var = bfVar.H0;
                    if (cn0Var != null) {
                        cn0Var.updateColors();
                        bfVar.b1.invalidate();
                        break;
                    }
                }
                break;
            case 3:
                l lVar = (l) obj3;
                Activity activity = (Activity) obj2;
                Integer num = (Integer) obj;
                wx wxVar = lVar.O;
                ke[] keVarArr = lVar.X0;
                if ((!lVar.y0[0].b() || lVar.y0[0].c.I != null) && lVar.P != null) {
                    if (num.intValue() == 1) {
                        gv gvVar = lVar.l0;
                        int M = pm.M(56.0f);
                        lVar.N0 = M;
                        gvVar.setHeight(M);
                        lVar.l0.h(true);
                        break;
                    } else {
                        byte b3 = 2;
                        if (num.intValue() == 2) {
                            boolean e = lVar.y0[0].e();
                            k[] kVarArr = lVar.y0;
                            if (!e) {
                                tcd tcdVar = kVarArr[0].c.I;
                                if (tcdVar != null) {
                                    str4 = tcdVar.url;
                                }
                            } else if (kVarArr[0].getWebView() != null) {
                                str4 = lVar.y0[0].getWebView().getUrl();
                            }
                            String r = ww0.r(str4);
                            lVar.Y(new bia(lVar.P, null, r, false, r, false, pm.B(lVar.l0.getBackgroundColor()) < 0.721f ? new j63() : null));
                            break;
                        } else if (num.intValue() == 6) {
                            boolean e2 = lVar.y0[0].e();
                            k[] kVarArr2 = lVar.y0;
                            if (!e2) {
                                k kVar = kVarArr2[0];
                                tcd tcdVar2 = kVar.c.I;
                                if (tcdVar2 != null) {
                                    str3 = tcdVar2.url;
                                    frameLayout = kVar;
                                }
                            } else if (kVarArr2[0].getWebView() != null) {
                                str3 = lVar.y0[0].getWebView().getUrl();
                                frameLayout = lVar.y0[0].f;
                            }
                            l.c(str3, lVar.b0, frameLayout, wxVar, null);
                            break;
                        } else if (num.intValue() == 7) {
                            uh0 uh0Var = new uh0();
                            uh0Var.a = true;
                            e T = LaunchActivity.T();
                            if (T != null) {
                                T.showAsSheet(new xn0(wxVar != null ? new ku(lVar, b3) : null, new hu(lVar, b3)), uh0Var);
                                break;
                            }
                        } else {
                            byte b4 = 3;
                            if (num.intValue() == 8) {
                                uh0 uh0Var2 = new uh0();
                                uh0Var2.a = true;
                                e T2 = LaunchActivity.T();
                                if (T2 != null) {
                                    T2.showAsSheet(new zj5(wxVar != null ? new ku(lVar, b4) : null, new hu(lVar, b4)), uh0Var2);
                                    break;
                                }
                            } else if (num.intValue() == 9) {
                                if (lVar.y0[0].getWebView() != null) {
                                    lVar.y0[0].getWebView().goForward();
                                    break;
                                }
                            } else if (num.intValue() != 3) {
                                byte b5 = 4;
                                if (num.intValue() == 4) {
                                    if (lVar.y0[0].e()) {
                                        e T3 = LaunchActivity.T();
                                        if (T3 != null) {
                                            uh0 uh0Var3 = new uh0();
                                            uh0Var3.a = true;
                                            T3.showAsSheet(new n6g(new hu(lVar, b4)), uh0Var3);
                                            break;
                                        }
                                    } else {
                                        sy0 j = qp8.j(lVar.P, false, 1, null);
                                        j.w0 = false;
                                        LinearLayout linearLayout = new LinearLayout(lVar.P);
                                        linearLayout.setPadding(0, 0, 0, pm.M(4.0f));
                                        linearLayout.setOrientation(1);
                                        xi5 xi5Var = new xi5(lVar.P, (wue) null);
                                        xi5Var.setText(rf6.M0(2131750527, null));
                                        linearLayout.addView(xi5Var, g2i.t(-2, -2, 51, 3, 1, 3, 0));
                                        linearLayout.addView(new gy(lVar, lVar.P), g2i.t(-1, -2, 51, 3, 0, 3, 0));
                                        xi5 xi5Var2 = new xi5(lVar.P, (wue) null);
                                        xi5Var2.setText(rf6.M0(2131750522, null));
                                        linearLayout.addView(xi5Var2, g2i.t(-2, -2, 51, 3, 4, 3, 2));
                                        int i6 = 0;
                                        while (i6 < b3) {
                                            Activity activity2 = lVar.P;
                                            ke keVar = new ke((Context) activity2, (byte) (z ? 1 : 0));
                                            int i7 = ave.c6;
                                            byte b6 = b2;
                                            rq9 d0 = ave.d0(ave.v0(null, i7, false), b3, -1);
                                            xve M2 = bwe.M(i7);
                                            keVar.setBackground(d0);
                                            bwe.j(keVar, d0, null, M2, null);
                                            RadioButton radioButton = new RadioButton(activity2);
                                            keVar.b = radioButton;
                                            radioButton.setSize(pm.M(20.0f));
                                            bwe.O(radioButton, ave.x5, ave.y5, null);
                                            boolean z3 = rf6.a0;
                                            keVar.addView(radioButton, g2i.d(22, 22.0f, (z3 ? 5 : 3) | 48, z3 ? 0 : 22, 13.0f, z3 ? 22 : 0, 0.0f));
                                            TextView textView = new TextView(activity2);
                                            bwe.X(textView, ave.A6, null);
                                            qp8.x(textView, 1, 16.0f, 1, 1);
                                            textView.setSingleLine(true);
                                            textView.setGravity((rf6.a0 ? 5 : 3) | 16);
                                            boolean z4 = rf6.a0;
                                            keVar.addView(textView, g2i.d(-1, -1.0f, (z4 ? 5 : 3) | 48, z4 ? 17 : 62, 0.0f, z4 ? 62 : 17, 0.0f));
                                            keVarArr[i6] = keVar;
                                            if (i6 == 0) {
                                                String M0 = rf6.M0(2131751523, null);
                                                Typeface typeface = Typeface.DEFAULT;
                                                textView.setText(M0);
                                                textView.setTypeface(typeface);
                                                keVar.setContentDescription(M0);
                                                keVar.invalidate();
                                            } else if (i6 == 1) {
                                                Typeface typeface2 = Typeface.SERIF;
                                                textView.setText("Serif");
                                                textView.setTypeface(typeface2);
                                                keVar.setContentDescription("Serif");
                                                keVar.invalidate();
                                            }
                                            ((RadioButton) keVarArr[i6].b).a(i6 == lVar.a, false);
                                            keVarArr[i6].setTag(Integer.valueOf(i6));
                                            keVarArr[i6].setOnClickListener(new iu(lVar, b5));
                                            linearLayout.addView(keVarArr[i6], g2i.o(-1, 50));
                                            i6++;
                                            b2 = b6;
                                            b3 = 2;
                                        }
                                        j.Q = linearLayout;
                                        lVar.M = j;
                                        lVar.Y(j);
                                        break;
                                    }
                                } else if (num.intValue() != 5) {
                                    if (num.intValue() == 10 && (v6gVar = lVar.y0[0].I) != null && v6gVar.b() != null) {
                                        lVar.e(v6gVar.b(), null, 1);
                                        break;
                                    }
                                } else if (lVar.y0[0].e() && lVar.y0[0].getWebView() != null) {
                                    lVar.y0[0].getWebView().reload();
                                    break;
                                }
                            } else {
                                boolean e3 = lVar.y0[0].e();
                                k[] kVarArr3 = lVar.y0;
                                if (!e3) {
                                    tcd tcdVar3 = kVarArr3[0].c.I;
                                    if (tcdVar3 != null) {
                                        String str7 = tcdVar3.url;
                                        vjc vjcVar = tcdVar3.cached_page;
                                        if (vjcVar != null) {
                                            file = vjcVar.local;
                                            str = str7;
                                            str2 = null;
                                        } else {
                                            str = str7;
                                            str2 = null;
                                            file = null;
                                        }
                                    }
                                } else if (kVarArr3[0].getWebView() != null) {
                                    str = lVar.y0[0].getWebView().getUrl();
                                    str2 = lVar.y0[0].getWebView().getOpenURL();
                                    file = null;
                                }
                                Activity activity3 = lVar.P;
                                if (activity3 != null && !activity3.isFinishing()) {
                                    if (file != null) {
                                        String F = le4.F(file);
                                        Pattern pattern = ip6.a;
                                        pm.w2(file, null, ("diff".equalsIgnoreCase(F) || "patch".equalsIgnoreCase(F)) ? "text/x-diff" : "text/markdown", lVar.P, null, true);
                                        break;
                                    } else if (str != null) {
                                        String L0 = pm.L0(str2, true);
                                        String L02 = pm.L0(str, true);
                                        ru ruVar = new ru(lVar, str, z2 ? 1 : 0);
                                        se7 se7Var = new se7(lVar, L02, L0, b4);
                                        if (!lVar.y0[0].e() || !gg7.w1(lVar.b0).V2(L02) || gg7.w1(lVar.b0).T2(true)) {
                                            ruVar.run();
                                            break;
                                        } else {
                                            sk.l0(activity, null, str, true, new ye2(se7Var, ruVar, b4));
                                            break;
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                break;
            case 4:
                k kVar2 = (k) obj3;
                Activity activity4 = (Activity) obj2;
                String str8 = (String) obj;
                if (!TextUtils.isEmpty(str8) && kVar2.getWebView() != null) {
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str8.trim());
                    pm.c(spannableStringBuilder, 1, false, true);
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
                            sw0 webView = kVar2.getWebView();
                            String str9 = c0a.a().b;
                            webView.loadUrl(str9 != null ? str9 + URLEncoder.encode(str8) : null);
                            break;
                        } else {
                            if (uri != null && uri.getScheme() == null && uri.getHost() == null && uri.getPath() != null) {
                                str8 = j4h.x(uri, "https", null, uri.getEncodedPath(), "/");
                            }
                            kVar2.getWebView().loadUrl(str8);
                            break;
                        }
                    }
                }
                break;
            case 5:
                pm.h3(new ft6((ij0) obj3, (String) obj, (Runnable) obj2, b2));
                break;
            case 6:
                gs0 gs0Var = (gs0) obj3;
                ev0 ev0Var = (ev0) obj2;
                int[] iArr = (int[]) obj;
                gs0Var.getClass();
                boolean z5 = false;
                while (i3 < iArr.length) {
                    if (iArr[i3] == 0) {
                        z5 = true;
                    }
                    i3++;
                }
                gs0Var.d = true;
                gs0Var.e = true;
                gs0Var.j();
                Iterator it = gs0Var.f.iterator();
                while (it.hasNext()) {
                    ((Runnable) it.next()).run();
                }
                ev0Var.a(Boolean.TRUE, Boolean.valueOf(z5));
                break;
            case 7:
                gs0 gs0Var2 = (gs0) obj3;
                as8 as8Var = (as8) obj2;
                int[] iArr2 = (int[]) obj;
                boolean z6 = false;
                while (i3 < iArr2.length) {
                    if (iArr2[i3] == 0) {
                        z6 = true;
                    }
                    i3++;
                }
                gs0Var2.d = z6;
                gs0Var2.e = z6;
                gs0Var2.j();
                Iterator it2 = gs0Var2.f.iterator();
                while (it2.hasNext()) {
                    ((Runnable) it2.next()).run();
                }
                if (as8Var != null) {
                    as8Var.run();
                    break;
                }
                break;
            case 8:
                ((File[]) obj3)[0] = (File) obj;
                ((lt0) obj2).run();
                break;
            case 9:
                ((xx0) obj3).d.H.D((String) obj2, (String) obj, false);
                break;
            case 10:
                dz0 dz0Var = (dz0) obj3;
                cz0 cz0Var = (cz0) obj2;
                e eVar = (e) obj;
                if (eVar != null) {
                    if ((eVar instanceof wu1) && (xr1Var = (wu1Var = (wu1) eVar).e0) != null) {
                        xr1Var.W();
                        wu1Var.e0.S0(true, false, true);
                    }
                    if (eVar.getContext() != null && eVar.getParentActivity() != null) {
                        cy0 cy0Var = new cy0(eVar.getContext(), eVar.getResourceProvider());
                        cy0Var.p0 = eVar.getParentActivity();
                        if (cz0Var != null && cz0Var.a != null) {
                            cy0Var.J0 = true;
                            boolean z7 = cz0Var.o;
                            cy0Var.a0 = z7;
                            if (z7) {
                                cy0Var.A(cz0Var.r, false);
                            }
                            if (cz0Var.n) {
                                i = cz0Var.q;
                            } else {
                                int i9 = cz0Var.p;
                                if (i9 < 0) {
                                    i9 = ave.X5;
                                }
                                i = ave.u0(i9, cy0Var.J);
                            }
                            cy0Var.y(i, cz0Var.n, false);
                            cy0Var.D(cz0Var.s, false);
                            cy0Var.K0 = cz0Var.j;
                            cy0Var.L0 = cz0Var.k;
                            boolean z8 = cz0Var.u;
                            cy0Var.B0 = z8;
                            ux0 ux0Var = cy0Var.H;
                            ux0Var.setIsBackButtonVisible(z8);
                            cy0Var.x.setAllowSwipes(cz0Var.l);
                            pm.Q3(cy0Var.b0.getBackButton(), cy0Var.B0 ? R.drawable.ic_ab_back : R.drawable.ic_close_white);
                            mr0 mr0Var = cy0Var.r0;
                            if (mr0Var != null) {
                                boolean z9 = cy0Var.B0;
                                mr0Var.O = z9;
                                mr0Var.P.e(z9);
                                mr0Var.invalidate();
                            }
                            cy0Var.w0 = cz0Var.y;
                            cy0Var.E0 = Boolean.valueOf(cz0Var.B);
                            cy0Var.F0 = cz0Var.C;
                            ft0 ft0Var = cz0Var.K;
                            cy0Var.G0 = ft0Var;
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
                                        yqVar = cz0Var.w;
                                        if (yqVar != null) {
                                            yx0 yx0Var = cy0Var.q0;
                                            int totalHeight = yx0Var.getTotalHeight();
                                            yx0Var.e = yqVar;
                                            lq0[] lq0VarArr = yx0Var.f;
                                            nq0.b(lq0VarArr[0].l, (mq0) yqVar.c, false);
                                            nq0.b(lq0VarArr[1].l, (mq0) yqVar.d, false);
                                            yx0Var.invalidate();
                                            if (totalHeight != yx0Var.getTotalHeight() && yx0Var.r != null) {
                                                int totalHeight2 = yx0Var.getTotalHeight();
                                                Runnable runnable = yx0Var.r;
                                                if (totalHeight < totalHeight2) {
                                                    pm.i3(runnable, 200L);
                                                } else {
                                                    runnable.run();
                                                }
                                            }
                                            int i10 = yqVar.b;
                                            Paint paint = yx0Var.a;
                                            yx0Var.e.b = i10;
                                            paint.setColor(i10);
                                            yx0Var.d.a(i10, true);
                                        }
                                        cy0Var.C(cz0Var.z, false, cz0Var.A);
                                        m8g m8gVar = cz0Var.a;
                                        cy0Var.L = m8gVar == null ? m8gVar.a : zhf.w0;
                                        sw0Var = cz0Var.b;
                                        if (sw0Var == null) {
                                            sw0Var.onResume();
                                            ux0Var.L(cy0Var.L, cz0Var.b, cz0Var.d, cz0Var.f, cz0Var.e);
                                            boolean z10 = cz0Var.t || cz0Var.b.b;
                                            String str10 = cz0Var.x;
                                            ux0Var.e("setState(" + z10 + ", " + str10 + ")");
                                            ux0Var.R = z10;
                                            ux0Var.b = str10;
                                            if (ave.I.o() != cz0Var.D) {
                                                ux0Var.w();
                                            }
                                        } else {
                                            m8gVar.q = null;
                                            m8gVar.r = 0L;
                                        }
                                        cy0Var.x(eVar, cz0Var.a);
                                        cy0Var.g0 = cz0Var.v;
                                        if (cz0Var.G) {
                                            cy0Var.a1 = true;
                                            cy0Var.j();
                                            hx hxVar = cy0Var.c1;
                                            String r2 = cy0Var.o() ? cy0Var.A0.e : iif.r(gg7.w1(cy0Var.L).b2(Long.valueOf(cy0Var.M)));
                                            String str11 = cz0Var.H;
                                            cy0Var.b1 = str11;
                                            hxVar.a(r2, str11);
                                            hx hxVar2 = cy0Var.c1;
                                            Paint paint2 = cy0Var.U;
                                            hxVar2.b(pm.B(paint2.getColor()) <= f, false);
                                            cy0Var.c1.setBackgroundColor(paint2.getColor());
                                            cy0Var.c1.setVisibility(0);
                                            cy0Var.c1.setAlpha(1.0f);
                                        }
                                        cy0Var.t(cz0Var.L);
                                        dz0Var.h(dz0Var.x, cz0Var, false);
                                        cy0Var.show();
                                        break;
                                    }
                                }
                            }
                            f = 0.721f;
                            yqVar = cz0Var.w;
                            if (yqVar != null) {
                            }
                            cy0Var.C(cz0Var.z, false, cz0Var.A);
                            m8g m8gVar2 = cz0Var.a;
                            cy0Var.L = m8gVar2 == null ? m8gVar2.a : zhf.w0;
                            sw0Var = cz0Var.b;
                            if (sw0Var == null) {
                            }
                            cy0Var.x(eVar, cz0Var.a);
                            cy0Var.g0 = cz0Var.v;
                            if (cz0Var.G) {
                            }
                            cy0Var.t(cz0Var.L);
                            dz0Var.h(dz0Var.x, cz0Var, false);
                            cy0Var.show();
                        }
                    }
                }
                break;
            case 11:
                jz0 jz0Var = (jz0) obj2;
                ((cz0) obj3).m = (Bitmap) obj;
                jz0Var.d().setDrawingFromOverlay(false);
                jz0Var.release();
                break;
            case 12:
                lz0 lz0Var = (lz0) obj2;
                mz0 mz0Var = (mz0) ((iz0) obj3).q;
                if (((Boolean) obj).booleanValue()) {
                    lz0Var.a(1.0f);
                    if (mz0Var.a.getTabs().isEmpty()) {
                        mz0Var.a(false);
                        break;
                    }
                } else {
                    lz0Var.a(0.0f);
                    break;
                }
                break;
            case 13:
                View view = (View) obj3;
                q51 q51Var = (q51) obj2;
                Runnable runnable2 = (Runnable) obj;
                if (view != null) {
                    view.requestFocus();
                }
                pm.x1(q51Var);
                pm.i3(runnable2, 80L);
                break;
            case 14:
                hd1 hd1Var = (hd1) obj3;
                md1 md1Var = (md1) obj2;
                Boolean bool = (Boolean) obj;
                hd1Var.a.o(bool.booleanValue());
                hd1Var.f(bool.booleanValue() ? md1Var : null);
                break;
            case 15:
                vh1 vh1Var = (vh1) obj3;
                yjf yjfVar = (yjf) obj2;
                jxb jxbVar2 = (jxb) obj;
                boolean startsWith = jxbVar2.text.startsWith("FLOOD_WAIT");
                String str12 = jxbVar2.text;
                if (startsWith) {
                    vh1Var.f = Utilities.A(str12).intValue();
                } else if (str12.startsWith("BOOSTS_EMPTY")) {
                    vh1Var.b = true;
                }
                vh1Var.a = false;
                yjfVar.a(vh1Var);
                break;
            case 16:
                ti1 ti1Var = (ti1) obj3;
                iqb iqbVar = (iqb) obj2;
                osd osdVar = (osd) obj;
                ti1Var.c = osdVar;
                if (osdVar != null) {
                    int i11 = osdVar.level;
                    ti1Var.b = i11;
                    if (iqbVar != null) {
                        iqbVar.flags |= 1024;
                        iqbVar.level = i11;
                    }
                }
                ti1Var.m1(true);
                k61 k61Var2 = ti1Var.T;
                if (k61Var2 != null) {
                    k61Var2.setLoading(false);
                    break;
                }
                break;
            case 17:
                li1 li1Var = (li1) obj3;
                a01 a01Var = (a01) obj2;
                View view2 = (View) obj;
                if (view2 instanceof ki1) {
                    ki1 ki1Var = (ki1) view2;
                    ki1Var.setBackgroundColor(ave.u0(ave.X5, li1Var.a));
                    li1Var.b.getClass();
                    int U = RecyclerView.U(view2);
                    if (a01Var != null) {
                        ArrayList arrayList = (ArrayList) a01Var.d;
                        if (U >= 0 && U < arrayList.size()) {
                            ki1Var.a((wf7) arrayList.get(U));
                        }
                    }
                    view2.invalidate();
                    break;
                }
                break;
            case 18:
                z76 z76Var = (z76) obj2;
                z76Var.n1((vh1) obj);
                ((gk1) obj3).p0.showDialog(z76Var);
                break;
            case 19:
                ((wu1) obj3).aa((lh5[]) obj2, (wx5) obj);
                break;
            case 20:
                wu1 wu1Var2 = (wu1) obj3;
                wu1Var2.getClass();
                yee yeeVar = new yee();
                yeeVar.peer = wu1Var2.getMessagesController().n1(wu1Var2.q6);
                yeeVar.shortcut_id = ((b69) obj2).a;
                wu1Var2.getConnectionsManager().sendRequest(yeeVar, null);
                xr1 xr1Var2 = wu1Var2.e0;
                if (xr1Var2 != null) {
                    xr1Var2.setFieldText(null);
                    break;
                }
                break;
            case 21:
                wu1 wu1Var3 = (wu1) obj3;
                wu1Var3.getClass();
                fba d = fba.d((String) obj2, wu1Var3.q6, wu1Var3.K5, wu1Var3.q4, null, false, null, null, null, true, 0, 0, null, false);
                d.K = wu1Var3.h7();
                d.S = ((Long) obj).longValue();
                d.T = wu1Var3.t7();
                d.V = wu1Var3.D5;
                wu1Var3.getSendMessagesHelper().q0(d);
                wu1Var3.e0.setFieldText("");
                wu1Var3.M7(false);
                break;
            case 22:
                wu1 wu1Var4 = (wu1) obj3;
                pmb pmbVar = (pmb) obj2;
                Long l = (Long) obj;
                if (wu1Var4.k4 == 1) {
                    sk.I(wu1Var4.getParentActivity(), wu1Var4.q6, new cg((Object) wu1Var4, (Object) pmbVar, (Object) l, (byte) 12), wu1Var4.Na);
                    break;
                } else {
                    wu1Var4.Kb(pmbVar, true, 0, l.longValue());
                    break;
                }
            case 23:
                wu1 wu1Var5 = (wu1) obj3;
                bf[] bfVarArr = (bf[]) obj2;
                tsd tsdVar = (tsd) obj;
                try {
                    bfVarArr[0].dismiss();
                } catch (Throwable unused2) {
                }
                bfVarArr[0] = null;
                if (tsdVar != null) {
                    if (tsdVar.votes_graph instanceof jzc) {
                        os2.v(null, 2131746688, j41.b0(wu1Var5), R.raw.timer_toast, 24);
                        break;
                    } else {
                        new vn8(wu1Var5.getParentActivity(), wu1Var5.Na, tsdVar).show();
                        break;
                    }
                }
                break;
            case 24:
                ((wu1) obj3).nc = true;
                ((xi1) obj2).run();
                break;
            case 25:
                b69 b69Var = (b69) obj2;
                String str13 = (String) obj;
                wu1 wu1Var6 = ((dr1) obj3).b;
                if (b69Var != null) {
                    i2 = ((e) wu1Var6).currentAccount;
                    c69.f(i2).k(b69Var.a, str13);
                }
                wu1Var6.j4 = str13;
                wu1Var6.t1.setTitle(str13);
                break;
            case 26:
                z77 z77Var = (z77) obj2;
                Long l2 = (Long) obj;
                wu1 wu1Var7 = ((iu1) obj3).a;
                if (wu1Var7.y5()) {
                    fba d2 = fba.d(z77Var.F0(), wu1Var7.q6, wu1Var7.K5, wu1Var7.q4, null, false, null, null, null, true, 0, 0, null, false);
                    d2.K = wu1Var7.h7();
                    d2.Y = l2.longValue();
                    wu1Var7.getSendMessagesHelper().q0(d2);
                    break;
                }
                break;
            case 27:
                hc2 hc2Var = (hc2) obj2;
                wu1 wu1Var8 = ((iu1) obj3).a;
                if (((Boolean) obj).booleanValue()) {
                    while (i3 < wu1Var8.E0.getChildCount()) {
                        View childAt = wu1Var8.E0.getChildAt(i3);
                        if (childAt instanceof hc2) {
                            hc2 hc2Var2 = (hc2) childAt;
                            if (hc2Var2.getMessageObject() != null && hc2Var2.getMessageObject().C4()) {
                                hc2Var2.e4();
                            }
                        }
                        i3++;
                    }
                    break;
                } else {
                    if (hc2Var.getMessageObject() != null) {
                        hc2Var.getMessageObject().u2 = Boolean.FALSE;
                    }
                    hc2Var.e4();
                    break;
                }
                break;
            case 28:
                b(obj);
                break;
            default:
                fac facVar = (fac) obj2;
                ((iu1) obj3).a.getMessagesController().t(facVar.id, -1, nth.n(facVar.peer_id), (String) obj, true);
                break;
        }
    }
}
