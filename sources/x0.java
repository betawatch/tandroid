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
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.RadioButton;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.k;
import org.telegram.ui.l;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class x0 implements xjf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ x0(Object obj, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    private final void b(Object obj) {
        wt1 wt1Var = (wt1) this.c;
        x0 x0Var = (x0) this.b;
        boolean booleanValue = ((Boolean) obj).booleanValue();
        ku1 ku1Var = wt1Var.a;
        if (!booleanValue) {
            d41.b0(ku1Var).I(R.raw.error, md6.M0(2131754296, null), md6.M0(2131754297, null)).j();
            return;
        }
        ku1Var.getMessagesController().X4(true);
        d41.b0(ku1Var).P(R.raw.chats_infotip, pm.I2(pm.S2(md6.M0(2131745097, null), -1, 2, new nt1(wt1Var, (byte) 9), null), true)).k(true);
        x0Var.a(Boolean.TRUE);
    }

    /* JADX WARN: Removed duplicated region for block: B:178:0x0419  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x0472  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x047d  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x04e3  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x04d0  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x0475  */
    @Override // xjf
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj) {
        dsb dsbVar;
        r6g r6gVar;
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
        ow0 ow0Var;
        ku1 ku1Var;
        pr1 pr1Var;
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
                jpd jpdVar = (jpd) obj;
                if (jpdVar != null && jpdVar.set != null) {
                    String replace = str5.replace("️", "");
                    int i4 = 0;
                    while (true) {
                        if (i4 < jpdVar.packs.size()) {
                            if (jpdVar.packs.get(i4).documents.isEmpty() || !TextUtils.equals(jpdVar.packs.get(i4).emoticon.replace("️", ""), replace)) {
                                i4++;
                            } else {
                                long longValue = jpdVar.packs.get(i4).documents.get(0).longValue();
                                for (int i5 = 0; i5 < jpdVar.documents.size(); i5++) {
                                    if (jpdVar.documents.get(i5).id == longValue) {
                                        dsbVar = jpdVar.documents.get(i5);
                                    }
                                }
                            }
                        }
                    }
                    dsbVar = null;
                    if (dsbVar != null) {
                        y0Var.h.k(vo5.b(dsbVar), "24_24", vo5.c(sc4.y(dsbVar.thumbs, 24, false, null, false), dsbVar), "24_24", lw3.g(str5), null);
                        break;
                    }
                }
                break;
            case 1:
                lc lcVar = (lc) obj3;
                String str6 = (String) obj2;
                bvb bvbVar = (bvb) obj;
                ey0 ey0Var = lcVar.c;
                qu3 qu3Var = lcVar.f2;
                lcVar.k2 = false;
                e61 e61Var = lcVar.i2;
                e61Var.setLoading(false);
                yfd yfdVar = lcVar.j2;
                if (yfdVar != null) {
                    e61Var.i(md6.a0(null, null, 2131754282, yfdVar.title), true, true);
                }
                lcVar.Z0();
                if (bvbVar == null) {
                    pm.x1(qu3Var.d);
                    lcVar.dismiss();
                    dr8 dr8Var = lcVar.W1;
                    if (dr8Var != null) {
                        dr8Var.a(str6);
                        break;
                    }
                } else if ("AGENT_KEY_INVALID".equals(bvbVar.text)) {
                    lcVar.Y0(true);
                    pm.F3(-6.0f, qu3Var, null);
                    break;
                } else if ("AGENT_PROVIDER_UNAVAILABLE".equals(bvbVar.text)) {
                    dja.u(null, 2131754263, new d41(ey0Var, lcVar.K0), null);
                    break;
                } else {
                    boolean equals = "AGENT_NOT_AVAILABLE".equals(bvbVar.text);
                    ave aveVar = lcVar.K0;
                    if (equals) {
                        dja.u(null, 2131754268, new d41(ey0Var, aveVar), null);
                        break;
                    } else {
                        new d41(ey0Var, aveVar).f0(bvbVar, false);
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
                    zm0 zm0Var = bfVar.H0;
                    if (zm0Var != null) {
                        zm0Var.updateColors();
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
                                xcd xcdVar = kVarArr[0].c.I;
                                if (xcdVar != null) {
                                    str4 = xcdVar.url;
                                }
                            } else if (kVarArr[0].getWebView() != null) {
                                str4 = lVar.y0[0].getWebView().getUrl();
                            }
                            String r = sw0.r(str4);
                            lVar.Y(new lda(lVar.P, null, r, false, r, false, pm.B(lVar.l0.getBackgroundColor()) < 0.721f ? new e53() : null));
                            break;
                        } else if (num.intValue() == 6) {
                            boolean e2 = lVar.y0[0].e();
                            k[] kVarArr2 = lVar.y0;
                            if (!e2) {
                                k kVar = kVarArr2[0];
                                xcd xcdVar2 = kVar.c.I;
                                if (xcdVar2 != null) {
                                    str3 = xcdVar2.url;
                                    frameLayout = kVar;
                                }
                            } else if (kVarArr2[0].getWebView() != null) {
                                str3 = lVar.y0[0].getWebView().getUrl();
                                frameLayout = lVar.y0[0].f;
                            }
                            l.c(str3, lVar.b0, frameLayout, wxVar, null);
                            break;
                        } else if (num.intValue() == 7) {
                            th0 th0Var = new th0();
                            th0Var.a = true;
                            e T = LaunchActivity.T();
                            if (T != null) {
                                T.showAsSheet(new un0(wxVar != null ? new ku(lVar, b3) : null, new hu(lVar, b3)), th0Var);
                                break;
                            }
                        } else {
                            byte b4 = 3;
                            if (num.intValue() == 8) {
                                th0 th0Var2 = new th0();
                                th0Var2.a = true;
                                e T2 = LaunchActivity.T();
                                if (T2 != null) {
                                    T2.showAsSheet(new bi5(wxVar != null ? new ku(lVar, b4) : null, new hu(lVar, b4)), th0Var2);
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
                                            th0 th0Var3 = new th0();
                                            th0Var3.a = true;
                                            T3.showAsSheet(new j6g(new hu(lVar, b4)), th0Var3);
                                            break;
                                        }
                                    } else {
                                        ny0 j = qm8.j(lVar.P, false, 1, null);
                                        j.w0 = false;
                                        LinearLayout linearLayout = new LinearLayout(lVar.P);
                                        linearLayout.setPadding(0, 0, 0, pm.M(4.0f));
                                        linearLayout.setOrientation(1);
                                        bh5 bh5Var = new bh5(lVar.P, (ave) null);
                                        bh5Var.setText(md6.M0(2131750527, null));
                                        linearLayout.addView(bh5Var, f2i.t(-2, -2, 51, 3, 1, 3, 0));
                                        linearLayout.addView(new fy(lVar, lVar.P), f2i.t(-1, -2, 51, 3, 0, 3, 0));
                                        bh5 bh5Var2 = new bh5(lVar.P, (ave) null);
                                        bh5Var2.setText(md6.M0(2131750522, null));
                                        linearLayout.addView(bh5Var2, f2i.t(-2, -2, 51, 3, 4, 3, 2));
                                        int i6 = 0;
                                        while (i6 < b3) {
                                            Activity activity2 = lVar.P;
                                            ke keVar = new ke((Context) activity2, (byte) (z ? 1 : 0));
                                            int i7 = eve.c6;
                                            byte b6 = b2;
                                            km9 d0 = eve.d0(eve.v0(null, i7, false), b3, -1);
                                            bwe M2 = fwe.M(i7);
                                            keVar.setBackground(d0);
                                            fwe.j(keVar, d0, null, M2, null);
                                            RadioButton radioButton = new RadioButton(activity2);
                                            keVar.b = radioButton;
                                            radioButton.setSize(pm.M(20.0f));
                                            fwe.O(radioButton, eve.x5, eve.y5, null);
                                            boolean z3 = md6.a0;
                                            keVar.addView(radioButton, f2i.d(22, 22.0f, (z3 ? 5 : 3) | 48, z3 ? 0 : 22, 13.0f, z3 ? 22 : 0, 0.0f));
                                            TextView textView = new TextView(activity2);
                                            fwe.X(textView, eve.A6, null);
                                            qm8.x(textView, 1, 16.0f, 1, 1);
                                            textView.setSingleLine(true);
                                            textView.setGravity((md6.a0 ? 5 : 3) | 16);
                                            boolean z4 = md6.a0;
                                            keVar.addView(textView, f2i.d(-1, -1.0f, (z4 ? 5 : 3) | 48, z4 ? 17 : 62, 0.0f, z4 ? 62 : 17, 0.0f));
                                            keVarArr[i6] = keVar;
                                            if (i6 == 0) {
                                                String M0 = md6.M0(2131751523, null);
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
                                            linearLayout.addView(keVarArr[i6], f2i.o(-1, 50));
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
                                    if (num.intValue() == 10 && (r6gVar = lVar.y0[0].I) != null && r6gVar.b() != null) {
                                        lVar.e(r6gVar.b(), null, 1);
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
                                    xcd xcdVar3 = kVarArr3[0].c.I;
                                    if (xcdVar3 != null) {
                                        String str7 = xcdVar3.url;
                                        nic nicVar = xcdVar3.cached_page;
                                        if (nicVar != null) {
                                            file = nicVar.local;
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
                                        String F = sc4.F(file);
                                        Pattern pattern = cn6.a;
                                        pm.w2(file, null, ("diff".equalsIgnoreCase(F) || "patch".equalsIgnoreCase(F)) ? "text/x-diff" : "text/markdown", lVar.P, null, true);
                                        break;
                                    } else if (str != null) {
                                        String L0 = pm.L0(str2, true);
                                        String L02 = pm.L0(str, true);
                                        ru ruVar = new ru(lVar, str, z2 ? 1 : 0);
                                        ec7 ec7Var = new ec7(lVar, L02, L0, b4);
                                        if (!lVar.y0[0].e() || !rd7.w1(lVar.b0).V2(L02) || rd7.w1(lVar.b0).T2(true)) {
                                            ruVar.run();
                                            break;
                                        } else {
                                            sk.l0(activity, null, str, true, new de2(ec7Var, ruVar, b4));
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
                            ow0 webView = kVar2.getWebView();
                            String str9 = sv9.a().b;
                            webView.loadUrl(str9 != null ? str9 + URLEncoder.encode(str8) : null);
                            break;
                        } else {
                            if (uri != null && uri.getScheme() == null && uri.getHost() == null && uri.getPath() != null) {
                                str8 = i4h.x(uri, "https", null, uri.getEncodedPath(), "/");
                            }
                            kVar2.getWebView().loadUrl(str8);
                            break;
                        }
                    }
                }
                break;
            case 5:
                pm.h3(new ar6((hj0) obj3, (String) obj, (Runnable) obj2, b2));
                break;
            case 6:
                ds0 ds0Var = (ds0) obj3;
                av0 av0Var = (av0) obj2;
                int[] iArr = (int[]) obj;
                ds0Var.getClass();
                boolean z5 = false;
                while (i3 < iArr.length) {
                    if (iArr[i3] == 0) {
                        z5 = true;
                    }
                    i3++;
                }
                ds0Var.d = true;
                ds0Var.e = true;
                ds0Var.j();
                Iterator it = ds0Var.f.iterator();
                while (it.hasNext()) {
                    ((Runnable) it.next()).run();
                }
                av0Var.a(Boolean.TRUE, Boolean.valueOf(z5));
                break;
            case 7:
                ds0 ds0Var2 = (ds0) obj3;
                xo8 xo8Var = (xo8) obj2;
                int[] iArr2 = (int[]) obj;
                boolean z6 = false;
                while (i3 < iArr2.length) {
                    if (iArr2[i3] == 0) {
                        z6 = true;
                    }
                    i3++;
                }
                ds0Var2.d = z6;
                ds0Var2.e = z6;
                ds0Var2.j();
                Iterator it2 = ds0Var2.f.iterator();
                while (it2.hasNext()) {
                    ((Runnable) it2.next()).run();
                }
                if (xo8Var != null) {
                    xo8Var.run();
                    break;
                }
                break;
            case 8:
                ((File[]) obj3)[0] = (File) obj;
                ((it0) obj2).run();
                break;
            case 9:
                ((xx0) ((mi4) obj3).e).H.D((String) obj2, (String) obj, false);
                break;
            case 10:
                yy0 yy0Var = (yy0) obj3;
                xy0 xy0Var = (xy0) obj2;
                e eVar = (e) obj;
                if (eVar != null) {
                    if ((eVar instanceof ku1) && (pr1Var = (ku1Var = (ku1) eVar).e0) != null) {
                        pr1Var.W();
                        ku1Var.e0.S0(true, false, true);
                    }
                    if (eVar.getContext() != null && eVar.getParentActivity() != null) {
                        xx0 xx0Var = new xx0(eVar.getContext(), eVar.getResourceProvider());
                        xx0Var.p0 = eVar.getParentActivity();
                        if (xy0Var != null && xy0Var.a != null) {
                            xx0Var.J0 = true;
                            boolean z7 = xy0Var.o;
                            xx0Var.a0 = z7;
                            if (z7) {
                                xx0Var.A(xy0Var.r, false);
                            }
                            if (xy0Var.n) {
                                i = xy0Var.q;
                            } else {
                                int i9 = xy0Var.p;
                                if (i9 < 0) {
                                    i9 = eve.X5;
                                }
                                i = eve.u0(i9, xx0Var.J);
                            }
                            xx0Var.y(i, xy0Var.n, false);
                            xx0Var.D(xy0Var.s, false);
                            xx0Var.K0 = xy0Var.j;
                            xx0Var.L0 = xy0Var.k;
                            boolean z8 = xy0Var.u;
                            xx0Var.B0 = z8;
                            qx0 qx0Var = xx0Var.H;
                            qx0Var.setIsBackButtonVisible(z8);
                            xx0Var.x.setAllowSwipes(xy0Var.l);
                            pm.Q3(xx0Var.b0.getBackButton(), xx0Var.B0 ? R.drawable.ic_ab_back : R.drawable.ic_close_white);
                            jr0 jr0Var = xx0Var.r0;
                            if (jr0Var != null) {
                                boolean z9 = xx0Var.B0;
                                jr0Var.O = z9;
                                jr0Var.P.e(z9);
                                jr0Var.invalidate();
                            }
                            xx0Var.w0 = xy0Var.y;
                            xx0Var.E0 = Boolean.valueOf(xy0Var.B);
                            xx0Var.F0 = xy0Var.C;
                            ct0 ct0Var = xy0Var.K;
                            xx0Var.G0 = ct0Var;
                            if (ct0Var != null) {
                                at0 at0Var = ct0Var.r;
                                SensorManager sensorManager = ct0Var.a;
                                if (ct0Var.l) {
                                    ct0Var.l = false;
                                    if (sensorManager != null) {
                                        Sensor sensor = ct0Var.b;
                                        if (sensor != null) {
                                            f = 0.721f;
                                            sensorManager.registerListener(ct0Var.n, sensor, ct0.a(ct0Var.c));
                                        } else {
                                            f = 0.721f;
                                        }
                                        Sensor sensor2 = ct0Var.d;
                                        if (sensor2 != null) {
                                            sensorManager.registerListener(ct0Var.p, sensor2, ct0.a(ct0Var.e));
                                        }
                                        Sensor sensor3 = ct0Var.g;
                                        if (sensor3 != null) {
                                            sensorManager.registerListener(at0Var, sensor3, ct0.a(ct0Var.h));
                                        }
                                        Sensor sensor4 = ct0Var.f;
                                        if (sensor4 != null) {
                                            sensorManager.registerListener(at0Var, sensor4, ct0.a(ct0Var.h));
                                        }
                                        Sensor sensor5 = ct0Var.i;
                                        if (sensor5 != null) {
                                            sensorManager.registerListener(ct0Var.t, sensor5, ct0.a(ct0Var.j));
                                        }
                                        yqVar = xy0Var.w;
                                        if (yqVar != null) {
                                            tx0 tx0Var = xx0Var.q0;
                                            int totalHeight = tx0Var.getTotalHeight();
                                            tx0Var.e = yqVar;
                                            iq0[] iq0VarArr = tx0Var.f;
                                            kq0.b(iq0VarArr[0].l, (jq0) yqVar.c, false);
                                            kq0.b(iq0VarArr[1].l, (jq0) yqVar.d, false);
                                            tx0Var.invalidate();
                                            if (totalHeight != tx0Var.getTotalHeight() && tx0Var.r != null) {
                                                int totalHeight2 = tx0Var.getTotalHeight();
                                                Runnable runnable = tx0Var.r;
                                                if (totalHeight < totalHeight2) {
                                                    pm.i3(runnable, 200L);
                                                } else {
                                                    runnable.run();
                                                }
                                            }
                                            int i10 = yqVar.b;
                                            Paint paint = tx0Var.a;
                                            tx0Var.e.b = i10;
                                            paint.setColor(i10);
                                            tx0Var.d.a(i10, true);
                                        }
                                        xx0Var.C(xy0Var.z, false, xy0Var.A);
                                        g8g g8gVar = xy0Var.a;
                                        xx0Var.L = g8gVar == null ? g8gVar.a : yhf.w0;
                                        ow0Var = xy0Var.b;
                                        if (ow0Var == null) {
                                            ow0Var.onResume();
                                            qx0Var.L(xx0Var.L, xy0Var.b, xy0Var.d, xy0Var.f, xy0Var.e);
                                            boolean z10 = xy0Var.t || xy0Var.b.b;
                                            String str10 = xy0Var.x;
                                            qx0Var.e("setState(" + z10 + ", " + str10 + ")");
                                            qx0Var.R = z10;
                                            qx0Var.b = str10;
                                            if (eve.I.o() != xy0Var.D) {
                                                qx0Var.w();
                                            }
                                        } else {
                                            g8gVar.q = null;
                                            g8gVar.r = 0L;
                                        }
                                        xx0Var.x(eVar, xy0Var.a);
                                        xx0Var.g0 = xy0Var.v;
                                        if (xy0Var.G) {
                                            xx0Var.a1 = true;
                                            xx0Var.j();
                                            hx hxVar = xx0Var.c1;
                                            String r2 = xx0Var.o() ? xx0Var.A0.e : hif.r(rd7.w1(xx0Var.L).b2(Long.valueOf(xx0Var.M)));
                                            String str11 = xy0Var.H;
                                            xx0Var.b1 = str11;
                                            hxVar.a(r2, str11);
                                            hx hxVar2 = xx0Var.c1;
                                            Paint paint2 = xx0Var.U;
                                            hxVar2.b(pm.B(paint2.getColor()) <= f, false);
                                            xx0Var.c1.setBackgroundColor(paint2.getColor());
                                            xx0Var.c1.setVisibility(0);
                                            xx0Var.c1.setAlpha(1.0f);
                                        }
                                        xx0Var.t(xy0Var.L);
                                        yy0Var.h(yy0Var.x, xy0Var, false);
                                        xx0Var.show();
                                        break;
                                    }
                                }
                            }
                            f = 0.721f;
                            yqVar = xy0Var.w;
                            if (yqVar != null) {
                            }
                            xx0Var.C(xy0Var.z, false, xy0Var.A);
                            g8g g8gVar2 = xy0Var.a;
                            xx0Var.L = g8gVar2 == null ? g8gVar2.a : yhf.w0;
                            ow0Var = xy0Var.b;
                            if (ow0Var == null) {
                            }
                            xx0Var.x(eVar, xy0Var.a);
                            xx0Var.g0 = xy0Var.v;
                            if (xy0Var.G) {
                            }
                            xx0Var.t(xy0Var.L);
                            yy0Var.h(yy0Var.x, xy0Var, false);
                            xx0Var.show();
                        }
                    }
                }
                break;
            case 11:
                ez0 ez0Var = (ez0) obj2;
                ((xy0) obj3).m = (Bitmap) obj;
                ez0Var.d().setDrawingFromOverlay(false);
                ez0Var.release();
                break;
            case 12:
                gz0 gz0Var = (gz0) obj2;
                hz0 hz0Var = (hz0) ((dz0) obj3).q;
                if (((Boolean) obj).booleanValue()) {
                    gz0Var.a(1.0f);
                    if (hz0Var.a.getTabs().isEmpty()) {
                        hz0Var.a(false);
                        break;
                    }
                } else {
                    gz0Var.a(0.0f);
                    break;
                }
                break;
            case 13:
                View view = (View) obj3;
                k51 k51Var = (k51) obj2;
                Runnable runnable2 = (Runnable) obj;
                if (view != null) {
                    view.requestFocus();
                }
                pm.x1(k51Var);
                pm.i3(runnable2, 80L);
                break;
            case 14:
                bd1 bd1Var = (bd1) obj3;
                gd1 gd1Var = (gd1) obj2;
                Boolean bool = (Boolean) obj;
                bd1Var.a.c(bool.booleanValue());
                bd1Var.f(bool.booleanValue() ? gd1Var : null);
                break;
            case 15:
                ph1 ph1Var = (ph1) obj3;
                xjf xjfVar = (xjf) obj2;
                bvb bvbVar2 = (bvb) obj;
                boolean startsWith = bvbVar2.text.startsWith("FLOOD_WAIT");
                String str12 = bvbVar2.text;
                if (startsWith) {
                    ph1Var.f = Utilities.A(str12).intValue();
                } else if (str12.startsWith("BOOSTS_EMPTY")) {
                    ph1Var.b = true;
                }
                ph1Var.a = false;
                xjfVar.a(ph1Var);
                break;
            case 16:
                mi1 mi1Var = (mi1) obj3;
                jlb jlbVar = (jlb) obj2;
                usd usdVar = (usd) obj;
                mi1Var.c = usdVar;
                if (usdVar != null) {
                    int i11 = usdVar.level;
                    mi1Var.b = i11;
                    if (jlbVar != null) {
                        jlbVar.flags |= 1024;
                        jlbVar.level = i11;
                    }
                }
                mi1Var.m1(true);
                e61 e61Var2 = mi1Var.T;
                if (e61Var2 != null) {
                    e61Var2.setLoading(false);
                    break;
                }
                break;
            case 17:
                ei1 ei1Var = (ei1) obj3;
                vz0 vz0Var = (vz0) obj2;
                View view2 = (View) obj;
                if (view2 instanceof di1) {
                    di1 di1Var = (di1) view2;
                    di1Var.setBackgroundColor(eve.u0(eve.X5, ei1Var.a));
                    ei1Var.b.getClass();
                    int U = RecyclerView.U(view2);
                    if (vz0Var != null) {
                        ArrayList arrayList = (ArrayList) vz0Var.d;
                        if (U >= 0 && U < arrayList.size()) {
                            di1Var.a((hd7) arrayList.get(U));
                        }
                    }
                    view2.invalidate();
                    break;
                }
                break;
            case 18:
                u56 u56Var = (u56) obj2;
                u56Var.n1((ph1) obj);
                ((zj1) obj3).p0.showDialog(u56Var);
                break;
            case 19:
                ((ku1) obj3).aa((pf5[]) obj2, (uv5) obj);
                break;
            case 20:
                ku1 ku1Var2 = (ku1) obj3;
                ku1Var2.getClass();
                gfe gfeVar = new gfe();
                gfeVar.peer = ku1Var2.getMessagesController().n1(ku1Var2.q6);
                gfeVar.shortcut_id = ((o29) obj2).a;
                ku1Var2.getConnectionsManager().sendRequest(gfeVar, null);
                pr1 pr1Var2 = ku1Var2.e0;
                if (pr1Var2 != null) {
                    pr1Var2.setFieldText(null);
                    break;
                }
                break;
            case 21:
                ku1 ku1Var3 = (ku1) obj3;
                ku1Var3.getClass();
                s6a f3 = s6a.f((String) obj2, ku1Var3.q6, ku1Var3.K5, ku1Var3.q4, null, false, null, null, null, true, 0, 0, null, false);
                f3.K = ku1Var3.h7();
                f3.S = ((Long) obj).longValue();
                f3.T = ku1Var3.t7();
                f3.V = ku1Var3.D5;
                ku1Var3.getSendMessagesHelper().q0(f3);
                ku1Var3.e0.setFieldText("");
                ku1Var3.M7(false);
                break;
            case 22:
                ku1 ku1Var4 = (ku1) obj3;
                ghb ghbVar = (ghb) obj2;
                Long l = (Long) obj;
                if (ku1Var4.k4 == 1) {
                    sk.I(ku1Var4.getParentActivity(), ku1Var4.q6, new eg((Object) ku1Var4, (Object) ghbVar, (Object) l, (byte) 12), ku1Var4.Na);
                    break;
                } else {
                    ku1Var4.Kb(ghbVar, true, 0, l.longValue());
                    break;
                }
            case 23:
                ku1 ku1Var5 = (ku1) obj3;
                bf[] bfVarArr = (bf[]) obj2;
                zsd zsdVar = (zsd) obj;
                try {
                    bfVarArr[0].dismiss();
                } catch (Throwable unused2) {
                }
                bfVarArr[0] = null;
                if (zsdVar != null) {
                    if (zsdVar.votes_graph instanceof mzc) {
                        sr2.u(null, 2131746688, d41.b0(ku1Var5), R.raw.timer_toast, 24);
                        break;
                    } else {
                        new vk8(ku1Var5.getParentActivity(), ku1Var5.Na, zsdVar).show();
                        break;
                    }
                }
                break;
            case 24:
                ((ku1) obj3).nc = true;
                ((qi1) obj2).run();
                break;
            case 25:
                o29 o29Var = (o29) obj2;
                String str13 = (String) obj;
                ku1 ku1Var6 = (ku1) ((wq1) obj3).c;
                if (o29Var != null) {
                    i2 = ((e) ku1Var6).currentAccount;
                    p29.f(i2).k(o29Var.a, str13);
                }
                ku1Var6.j4 = str13;
                ku1Var6.t1.setTitle(str13);
                break;
            case 26:
                n57 n57Var = (n57) obj2;
                Long l2 = (Long) obj;
                ku1 ku1Var7 = ((wt1) obj3).a;
                if (ku1Var7.y5()) {
                    s6a f4 = s6a.f(n57Var.F0(), ku1Var7.q6, ku1Var7.K5, ku1Var7.q4, null, false, null, null, null, true, 0, 0, null, false);
                    f4.K = ku1Var7.h7();
                    f4.Y = l2.longValue();
                    ku1Var7.getSendMessagesHelper().q0(f4);
                    break;
                }
                break;
            case 27:
                nb2 nb2Var = (nb2) obj2;
                ku1 ku1Var8 = ((wt1) obj3).a;
                if (((Boolean) obj).booleanValue()) {
                    while (i3 < ku1Var8.E0.getChildCount()) {
                        View childAt = ku1Var8.E0.getChildAt(i3);
                        if (childAt instanceof nb2) {
                            nb2 nb2Var2 = (nb2) childAt;
                            if (nb2Var2.getMessageObject() != null && nb2Var2.getMessageObject().C4()) {
                                nb2Var2.e4();
                            }
                        }
                        i3++;
                    }
                    break;
                } else {
                    if (nb2Var.getMessageObject() != null) {
                        nb2Var.getMessageObject().u2 = Boolean.FALSE;
                    }
                    nb2Var.e4();
                    break;
                }
                break;
            case 28:
                b(obj);
                break;
            default:
                a9c a9cVar = (a9c) obj2;
                ((wt1) obj3).a.getMessagesController().t(a9cVar.id, -1, pth.n(a9cVar.peer_id), (String) obj, true);
                break;
        }
    }
}
