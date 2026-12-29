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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class x0 implements ubf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ x0(Object obj, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    private final void b(Object obj) {
        kv1 kv1Var = (kv1) this.c;
        x0 x0Var = (x0) this.b;
        boolean booleanValue = ((Boolean) obj).booleanValue();
        yv1 yv1Var = kv1Var.a;
        if (!booleanValue) {
            v41.b0(yv1Var).I(R.raw.error, fj6.M0(2131754296, null), fj6.M0(2131754297, null)).j();
            return;
        }
        yv1Var.getMessagesController().X4(true);
        v41.b0(yv1Var).P(R.raw.chats_infotip, nm.I2(nm.S2(fj6.M0(2131745097, null), -1, 2, new vu1(kv1Var, (byte) 9), null), true)).k(true);
        x0Var.a(Boolean.TRUE);
    }

    /* JADX WARN: Removed duplicated region for block: B:178:0x0417  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x0470  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x047b  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x04e1  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x04ce  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x0473  */
    @Override // ubf
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj) {
        TLRPC.Document document;
        dzf dzfVar;
        String str;
        String str2;
        File file;
        String str3;
        FrameLayout frameLayout;
        String str4;
        Uri uri;
        int i;
        float f;
        wq wqVar;
        dx0 dx0Var;
        yv1 yv1Var;
        ts1 ts1Var;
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
                        y0Var.h.k(au5.b(document), "24_24", au5.c(pg4.y(document.thumbs, 24, false, null, false), document), "24_24", oz3.g(str5), null);
                        break;
                    }
                }
                break;
            case 1:
                kc kcVar = (kc) obj3;
                String str6 = (String) obj2;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj;
                uy0 uy0Var = kcVar.c;
                qx3 qx3Var = kcVar.f2;
                kcVar.k2 = false;
                w61 w61Var = kcVar.i2;
                w61Var.setLoading(false);
                t7d t7dVar = kcVar.j2;
                if (t7dVar != null) {
                    w61Var.i(fj6.a0(null, null, 2131754282, t7dVar.title), true, true);
                }
                kcVar.Z0();
                if (tL_error == null) {
                    nm.x1(qx3Var.d);
                    kcVar.dismiss();
                    hz8 hz8Var = kcVar.W1;
                    if (hz8Var != null) {
                        hz8Var.a(str6);
                        break;
                    }
                } else if ("AGENT_KEY_INVALID".equals(tL_error.text)) {
                    kcVar.Y0(true);
                    nm.F3(-6.0f, qx3Var, null);
                    break;
                } else if ("AGENT_PROVIDER_UNAVAILABLE".equals(tL_error.text)) {
                    mob.w(null, 2131754263, new v41(uy0Var, kcVar.K0), null);
                    break;
                } else {
                    boolean equals = "AGENT_NOT_AVAILABLE".equals(tL_error.text);
                    ule uleVar = kcVar.K0;
                    if (equals) {
                        mob.w(null, 2131754268, new v41(uy0Var, uleVar), null);
                        break;
                    } else {
                        new v41(uy0Var, uleVar).g0(tL_error, false);
                        break;
                    }
                }
                break;
            case 2:
                ue ueVar = (ue) obj3;
                Float f2 = (Float) obj;
                if (ueVar.n == ((ValueAnimator[]) obj2)[0]) {
                    se seVar = ueVar.k;
                    float floatValue = f2.floatValue();
                    if (seVar.b != floatValue) {
                        seVar.b = floatValue;
                        seVar.invalidate();
                    }
                    ze zeVar = ueVar.o;
                    in0 in0Var = zeVar.H0;
                    if (in0Var != null) {
                        in0Var.updateColors();
                        zeVar.b1.invalidate();
                        break;
                    }
                }
                break;
            case 3:
                l lVar = (l) obj3;
                Activity activity = (Activity) obj2;
                Integer num = (Integer) obj;
                ay ayVar = lVar.O;
                ie[] ieVarArr = lVar.X0;
                if ((!lVar.y0[0].b() || lVar.y0[0].c.I != null) && lVar.P != null) {
                    if (num.intValue() == 1) {
                        fv fvVar = lVar.l0;
                        int M = nm.M(56.0f);
                        lVar.N0 = M;
                        fvVar.setHeight(M);
                        lVar.l0.h(true);
                        break;
                    } else {
                        byte b3 = 2;
                        if (num.intValue() == 2) {
                            boolean e = lVar.y0[0].e();
                            k[] kVarArr = lVar.y0;
                            if (!e) {
                                d5d d5dVar = kVarArr[0].c.I;
                                if (d5dVar != null) {
                                    str4 = d5dVar.url;
                                }
                            } else if (kVarArr[0].getWebView() != null) {
                                str4 = lVar.y0[0].getWebView().getUrl();
                            }
                            String r = hx0.r(str4);
                            lVar.Y(new noa(lVar.P, null, r, false, r, false, nm.B(lVar.l0.getBackgroundColor()) < 0.721f ? new y73() : null));
                            break;
                        } else if (num.intValue() == 6) {
                            boolean e2 = lVar.y0[0].e();
                            k[] kVarArr2 = lVar.y0;
                            if (!e2) {
                                k kVar = kVarArr2[0];
                                d5d d5dVar2 = kVar.c.I;
                                if (d5dVar2 != null) {
                                    str3 = d5dVar2.url;
                                    frameLayout = kVar;
                                }
                            } else if (kVarArr2[0].getWebView() != null) {
                                str3 = lVar.y0[0].getWebView().getUrl();
                                frameLayout = lVar.y0[0].f;
                            }
                            l.c(str3, lVar.b0, frameLayout, ayVar, null);
                            break;
                        } else if (num.intValue() == 7) {
                            ai0 ai0Var = new ai0();
                            ai0Var.a = true;
                            e T = LaunchActivity.T();
                            if (T != null) {
                                T.showAsSheet(new do0(ayVar != null ? new ju(lVar, b3) : null, new gu(lVar, b3)), ai0Var);
                                break;
                            }
                        } else {
                            byte b4 = 3;
                            if (num.intValue() == 8) {
                                ai0 ai0Var2 = new ai0();
                                ai0Var2.a = true;
                                e T2 = LaunchActivity.T();
                                if (T2 != null) {
                                    T2.showAsSheet(new dn5(ayVar != null ? new ju(lVar, b4) : null, new gu(lVar, b4)), ai0Var2);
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
                                            ai0 ai0Var3 = new ai0();
                                            ai0Var3.a = true;
                                            T3.showAsSheet(new vyf(new gu(lVar, b4)), ai0Var3);
                                            break;
                                        }
                                    } else {
                                        dz0 j = nu8.j(lVar.P, false, 1, null);
                                        j.w0 = false;
                                        LinearLayout linearLayout = new LinearLayout(lVar.P);
                                        linearLayout.setPadding(0, 0, 0, nm.M(4.0f));
                                        linearLayout.setOrientation(1);
                                        bm5 bm5Var = new bm5(lVar.P, (ule) null);
                                        bm5Var.setText(fj6.M0(2131750527, null));
                                        linearLayout.addView(bm5Var, euh.t(-2, -2, 51, 3, 1, 3, 0));
                                        linearLayout.addView(new ky(lVar, lVar.P), euh.t(-1, -2, 51, 3, 0, 3, 0));
                                        bm5 bm5Var2 = new bm5(lVar.P, (ule) null);
                                        bm5Var2.setText(fj6.M0(2131750522, null));
                                        linearLayout.addView(bm5Var2, euh.t(-2, -2, 51, 3, 4, 3, 2));
                                        int i6 = 0;
                                        while (i6 < b3) {
                                            Activity activity2 = lVar.P;
                                            ie ieVar = new ie((Context) activity2, (byte) (z ? 1 : 0));
                                            int i7 = yle.c6;
                                            byte b6 = b2;
                                            qw9 d0 = yle.d0(yle.v0(null, i7, false), b3, -1);
                                            wme M2 = ane.M(i7);
                                            ieVar.setBackground(d0);
                                            ane.j(ieVar, d0, null, M2, null);
                                            RadioButton radioButton = new RadioButton(activity2);
                                            ieVar.b = radioButton;
                                            radioButton.setSize(nm.M(20.0f));
                                            ane.O(radioButton, yle.x5, yle.y5, null);
                                            boolean z3 = fj6.a0;
                                            ieVar.addView(radioButton, euh.d(22, 22.0f, (z3 ? 5 : 3) | 48, z3 ? 0 : 22, 13.0f, z3 ? 22 : 0, 0.0f));
                                            TextView textView = new TextView(activity2);
                                            ane.X(textView, yle.A6, null);
                                            nu8.x(textView, 1, 16.0f, 1, 1);
                                            textView.setSingleLine(true);
                                            textView.setGravity((fj6.a0 ? 5 : 3) | 16);
                                            boolean z4 = fj6.a0;
                                            ieVar.addView(textView, euh.d(-1, -1.0f, (z4 ? 5 : 3) | 48, z4 ? 17 : 62, 0.0f, z4 ? 62 : 17, 0.0f));
                                            ieVarArr[i6] = ieVar;
                                            if (i6 == 0) {
                                                String M0 = fj6.M0(2131751523, null);
                                                Typeface typeface = Typeface.DEFAULT;
                                                textView.setText(M0);
                                                textView.setTypeface(typeface);
                                                ieVar.setContentDescription(M0);
                                                ieVar.invalidate();
                                            } else if (i6 == 1) {
                                                Typeface typeface2 = Typeface.SERIF;
                                                textView.setText("Serif");
                                                textView.setTypeface(typeface2);
                                                ieVar.setContentDescription("Serif");
                                                ieVar.invalidate();
                                            }
                                            ((RadioButton) ieVarArr[i6].b).a(i6 == lVar.a, false);
                                            ieVarArr[i6].setTag(Integer.valueOf(i6));
                                            ieVarArr[i6].setOnClickListener(new hu(lVar, b5));
                                            linearLayout.addView(ieVarArr[i6], euh.o(-1, 50));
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
                                    if (num.intValue() == 10 && (dzfVar = lVar.y0[0].I) != null && dzfVar.b() != null) {
                                        lVar.e(dzfVar.b(), null, 1);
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
                                    d5d d5dVar3 = kVarArr3[0].c.I;
                                    if (d5dVar3 != null) {
                                        String str7 = d5dVar3.url;
                                        xjc xjcVar = d5dVar3.cached_page;
                                        if (xjcVar != null) {
                                            file = xjcVar.local;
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
                                        String F = pg4.F(file);
                                        Pattern pattern = dt6.a;
                                        nm.w2(file, null, ("diff".equalsIgnoreCase(F) || "patch".equalsIgnoreCase(F)) ? "text/x-diff" : "text/markdown", lVar.P, null, true);
                                        break;
                                    } else if (str != null) {
                                        String L0 = nm.L0(str2, true);
                                        String L02 = nm.L0(str, true);
                                        pu puVar = new pu(lVar, str, z2 ? 1 : 0);
                                        xi7 xi7Var = new xi7(lVar, L02, L0, b4);
                                        if (!lVar.y0[0].e() || !mk7.w1(lVar.b0).V2(L02) || mk7.w1(lVar.b0).T2(true)) {
                                            puVar.run();
                                            break;
                                        } else {
                                            qk.l0(activity, null, str, true, new kg2(xi7Var, puVar, b4));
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
                    nm.c(spannableStringBuilder, 1, false, true);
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
                            gb.b(activity4, str8);
                            dx0 webView = kVar2.getWebView();
                            String str9 = a6a.a().b;
                            webView.loadUrl(str9 != null ? str9 + URLEncoder.encode(str8) : null);
                            break;
                        } else {
                            if (uri != null && uri.getScheme() == null && uri.getHost() == null && uri.getPath() != null) {
                                str8 = f21.x(uri, "https", null, uri.getEncodedPath(), "/");
                            }
                            kVar2.getWebView().loadUrl(str8);
                            break;
                        }
                    }
                }
                break;
            case 5:
                nm.h3(new qz6((oj0) obj3, (String) obj, (Runnable) obj2, b2));
                break;
            case 6:
                ps0 ps0Var = (ps0) obj3;
                pv0 pv0Var = (pv0) obj2;
                int[] iArr = (int[]) obj;
                ps0Var.getClass();
                boolean z5 = false;
                while (i3 < iArr.length) {
                    if (iArr[i3] == 0) {
                        z5 = true;
                    }
                    i3++;
                }
                ps0Var.d = true;
                ps0Var.e = true;
                ps0Var.j();
                Iterator it = ps0Var.f.iterator();
                while (it.hasNext()) {
                    ((Runnable) it.next()).run();
                }
                pv0Var.a(Boolean.TRUE, Boolean.valueOf(z5));
                break;
            case 7:
                ps0 ps0Var2 = (ps0) obj3;
                zw8 zw8Var = (zw8) obj2;
                int[] iArr2 = (int[]) obj;
                boolean z6 = false;
                while (i3 < iArr2.length) {
                    if (iArr2[i3] == 0) {
                        z6 = true;
                    }
                    i3++;
                }
                ps0Var2.d = z6;
                ps0Var2.e = z6;
                ps0Var2.j();
                Iterator it2 = ps0Var2.f.iterator();
                while (it2.hasNext()) {
                    ((Runnable) it2.next()).run();
                }
                if (zw8Var != null) {
                    zw8Var.run();
                    break;
                }
                break;
            case 8:
                ((File[]) obj3)[0] = (File) obj;
                ((wt0) obj2).run();
                break;
            case 9:
                ((iy0) obj3).d.H.D((String) obj2, (String) obj, false);
                break;
            case 10:
                oz0 oz0Var = (oz0) obj3;
                nz0 nz0Var = (nz0) obj2;
                e eVar = (e) obj;
                if (eVar != null) {
                    if ((eVar instanceof yv1) && (ts1Var = (yv1Var = (yv1) eVar).e0) != null) {
                        ts1Var.X();
                        yv1Var.e0.R0(true, false, true);
                    }
                    if (eVar.getContext() != null && eVar.getParentActivity() != null) {
                        ny0 ny0Var = new ny0(eVar.getContext(), eVar.getResourceProvider());
                        ny0Var.p0 = eVar.getParentActivity();
                        if (nz0Var != null && nz0Var.a != null) {
                            ny0Var.J0 = true;
                            boolean z7 = nz0Var.o;
                            ny0Var.a0 = z7;
                            if (z7) {
                                ny0Var.A(nz0Var.r, false);
                            }
                            if (nz0Var.n) {
                                i = nz0Var.q;
                            } else {
                                int i9 = nz0Var.p;
                                if (i9 < 0) {
                                    i9 = yle.X5;
                                }
                                i = yle.u0(i9, ny0Var.J);
                            }
                            ny0Var.y(i, nz0Var.n, false);
                            ny0Var.D(nz0Var.s, false);
                            ny0Var.K0 = nz0Var.j;
                            ny0Var.L0 = nz0Var.k;
                            boolean z8 = nz0Var.u;
                            ny0Var.B0 = z8;
                            fy0 fy0Var = ny0Var.H;
                            fy0Var.setIsBackButtonVisible(z8);
                            ny0Var.x.setAllowSwipes(nz0Var.l);
                            nm.Q3(ny0Var.b0.getBackButton(), ny0Var.B0 ? R.drawable.ic_ab_back : R.drawable.ic_close_white);
                            ur0 ur0Var = ny0Var.r0;
                            if (ur0Var != null) {
                                boolean z9 = ny0Var.B0;
                                ur0Var.O = z9;
                                ur0Var.P.e(z9);
                                ur0Var.invalidate();
                            }
                            ny0Var.w0 = nz0Var.y;
                            ny0Var.E0 = Boolean.valueOf(nz0Var.B);
                            ny0Var.F0 = nz0Var.C;
                            qt0 qt0Var = nz0Var.K;
                            ny0Var.G0 = qt0Var;
                            if (qt0Var != null) {
                                ot0 ot0Var = qt0Var.r;
                                SensorManager sensorManager = qt0Var.a;
                                if (qt0Var.l) {
                                    qt0Var.l = false;
                                    if (sensorManager != null) {
                                        Sensor sensor = qt0Var.b;
                                        if (sensor != null) {
                                            f = 0.721f;
                                            sensorManager.registerListener(qt0Var.n, sensor, qt0.a(qt0Var.c));
                                        } else {
                                            f = 0.721f;
                                        }
                                        Sensor sensor2 = qt0Var.d;
                                        if (sensor2 != null) {
                                            sensorManager.registerListener(qt0Var.p, sensor2, qt0.a(qt0Var.e));
                                        }
                                        Sensor sensor3 = qt0Var.g;
                                        if (sensor3 != null) {
                                            sensorManager.registerListener(ot0Var, sensor3, qt0.a(qt0Var.h));
                                        }
                                        Sensor sensor4 = qt0Var.f;
                                        if (sensor4 != null) {
                                            sensorManager.registerListener(ot0Var, sensor4, qt0.a(qt0Var.h));
                                        }
                                        Sensor sensor5 = qt0Var.i;
                                        if (sensor5 != null) {
                                            sensorManager.registerListener(qt0Var.t, sensor5, qt0.a(qt0Var.j));
                                        }
                                        wqVar = nz0Var.w;
                                        if (wqVar != null) {
                                            jy0 jy0Var = ny0Var.q0;
                                            int totalHeight = jy0Var.getTotalHeight();
                                            jy0Var.e = wqVar;
                                            tq0[] tq0VarArr = jy0Var.f;
                                            vq0.b(tq0VarArr[0].l, (uq0) wqVar.c, false);
                                            vq0.b(tq0VarArr[1].l, (uq0) wqVar.d, false);
                                            jy0Var.invalidate();
                                            if (totalHeight != jy0Var.getTotalHeight() && jy0Var.r != null) {
                                                int totalHeight2 = jy0Var.getTotalHeight();
                                                Runnable runnable = jy0Var.r;
                                                if (totalHeight < totalHeight2) {
                                                    nm.i3(runnable, 200L);
                                                } else {
                                                    runnable.run();
                                                }
                                            }
                                            int i10 = wqVar.b;
                                            Paint paint = jy0Var.a;
                                            jy0Var.e.b = i10;
                                            paint.setColor(i10);
                                            jy0Var.d.a(i10, true);
                                        }
                                        ny0Var.C(nz0Var.z, false, nz0Var.A);
                                        t0g t0gVar = nz0Var.a;
                                        ny0Var.L = t0gVar == null ? t0gVar.a : t9f.w0;
                                        dx0Var = nz0Var.b;
                                        if (dx0Var == null) {
                                            dx0Var.onResume();
                                            fy0Var.L(ny0Var.L, nz0Var.b, nz0Var.d, nz0Var.f, nz0Var.e);
                                            boolean z10 = nz0Var.t || nz0Var.b.b;
                                            String str10 = nz0Var.x;
                                            fy0Var.e("setState(" + z10 + ", " + str10 + ")");
                                            fy0Var.R = z10;
                                            fy0Var.b = str10;
                                            if (yle.I.o() != nz0Var.D) {
                                                fy0Var.w();
                                            }
                                        } else {
                                            t0gVar.q = null;
                                            t0gVar.r = 0L;
                                        }
                                        ny0Var.x(eVar, nz0Var.a);
                                        ny0Var.g0 = nz0Var.v;
                                        if (nz0Var.G) {
                                            ny0Var.a1 = true;
                                            ny0Var.i();
                                            lx lxVar = ny0Var.c1;
                                            String r2 = ny0Var.o() ? ny0Var.A0.e : faf.r(mk7.w1(ny0Var.L).b2(Long.valueOf(ny0Var.M)));
                                            String str11 = nz0Var.H;
                                            ny0Var.b1 = str11;
                                            lxVar.a(r2, str11);
                                            lx lxVar2 = ny0Var.c1;
                                            Paint paint2 = ny0Var.U;
                                            lxVar2.b(nm.B(paint2.getColor()) <= f, false);
                                            ny0Var.c1.setBackgroundColor(paint2.getColor());
                                            ny0Var.c1.setVisibility(0);
                                            ny0Var.c1.setAlpha(1.0f);
                                        }
                                        ny0Var.t(nz0Var.L);
                                        oz0Var.h(oz0Var.x, nz0Var, false);
                                        ny0Var.show();
                                        break;
                                    }
                                }
                            }
                            f = 0.721f;
                            wqVar = nz0Var.w;
                            if (wqVar != null) {
                            }
                            ny0Var.C(nz0Var.z, false, nz0Var.A);
                            t0g t0gVar2 = nz0Var.a;
                            ny0Var.L = t0gVar2 == null ? t0gVar2.a : t9f.w0;
                            dx0Var = nz0Var.b;
                            if (dx0Var == null) {
                            }
                            ny0Var.x(eVar, nz0Var.a);
                            ny0Var.g0 = nz0Var.v;
                            if (nz0Var.G) {
                            }
                            ny0Var.t(nz0Var.L);
                            oz0Var.h(oz0Var.x, nz0Var, false);
                            ny0Var.show();
                        }
                    }
                }
                break;
            case 11:
                uz0 uz0Var = (uz0) obj2;
                ((nz0) obj3).m = (Bitmap) obj;
                uz0Var.d().setDrawingFromOverlay(false);
                uz0Var.release();
                break;
            case 12:
                wz0 wz0Var = (wz0) obj2;
                xz0 xz0Var = (xz0) ((tz0) obj3).q;
                if (((Boolean) obj).booleanValue()) {
                    wz0Var.a(1.0f);
                    if (xz0Var.a.getTabs().isEmpty()) {
                        xz0Var.a(false);
                        break;
                    }
                } else {
                    wz0Var.a(0.0f);
                    break;
                }
                break;
            case 13:
                View view = (View) obj3;
                c61 c61Var = (c61) obj2;
                Runnable runnable2 = (Runnable) obj;
                if (view != null) {
                    view.requestFocus();
                }
                nm.x1(c61Var);
                nm.i3(runnable2, 80L);
                break;
            case 14:
                wd1 wd1Var = (wd1) obj3;
                be1 be1Var = (be1) obj2;
                Boolean bool = (Boolean) obj;
                wd1Var.a.m(bool.booleanValue());
                wd1Var.f(bool.booleanValue() ? be1Var : null);
                break;
            case 15:
                ki1 ki1Var = (ki1) obj3;
                ubf ubfVar = (ubf) obj2;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj;
                boolean startsWith = tL_error2.text.startsWith("FLOOD_WAIT");
                String str12 = tL_error2.text;
                if (startsWith) {
                    ki1Var.f = Utilities.A(str12).intValue();
                } else if (str12.startsWith("BOOSTS_EMPTY")) {
                    ki1Var.b = true;
                }
                ki1Var.a = false;
                ubfVar.a(ki1Var);
                break;
            case 16:
                kj1 kj1Var = (kj1) obj3;
                bxb bxbVar = (bxb) obj2;
                ujd ujdVar = (ujd) obj;
                kj1Var.c = ujdVar;
                if (ujdVar != null) {
                    int i11 = ujdVar.level;
                    kj1Var.b = i11;
                    if (bxbVar != null) {
                        bxbVar.flags |= 1024;
                        bxbVar.level = i11;
                    }
                }
                kj1Var.m1(true);
                w61 w61Var2 = kj1Var.T;
                if (w61Var2 != null) {
                    w61Var2.setLoading(false);
                    break;
                }
                break;
            case 17:
                bj1 bj1Var = (bj1) obj3;
                l01 l01Var = (l01) obj2;
                View view2 = (View) obj;
                if (view2 instanceof aj1) {
                    aj1 aj1Var = (aj1) view2;
                    aj1Var.setBackgroundColor(yle.u0(yle.X5, bj1Var.a));
                    bj1Var.b.getClass();
                    int U = RecyclerView.U(view2);
                    if (l01Var != null) {
                        ArrayList arrayList = (ArrayList) l01Var.d;
                        if (U >= 0 && U < arrayList.size()) {
                            aj1Var.a((ck7) arrayList.get(U));
                        }
                    }
                    view2.invalidate();
                    break;
                }
                break;
            case 18:
                kb6 kb6Var = (kb6) obj2;
                kb6Var.n1((ki1) obj);
                ((zk1) obj3).p0.showDialog(kb6Var);
                break;
            case 19:
                ((yv1) obj3).aa((nk5[]) obj2, (h16) obj);
                break;
            case 20:
                yv1 yv1Var2 = (yv1) obj3;
                yv1Var2.getClass();
                x5e x5eVar = new x5e();
                x5eVar.peer = yv1Var2.getMessagesController().n1(yv1Var2.q6);
                x5eVar.shortcut_id = ((ib9) obj2).a;
                yv1Var2.getConnectionsManager().sendRequest(x5eVar, null);
                ts1 ts1Var2 = yv1Var2.e0;
                if (ts1Var2 != null) {
                    ts1Var2.setFieldText(null);
                    break;
                }
                break;
            case 21:
                yv1 yv1Var3 = (yv1) obj3;
                yv1Var3.getClass();
                mha c = mha.c((String) obj2, yv1Var3.q6, yv1Var3.K5, yv1Var3.q4, null, false, null, null, null, true, 0, 0, null, false);
                c.K = yv1Var3.h7();
                c.S = ((Long) obj).longValue();
                c.T = yv1Var3.t7();
                c.V = yv1Var3.D5;
                yv1Var3.getSendMessagesHelper().q0(c);
                yv1Var3.e0.setFieldText("");
                yv1Var3.M7(false);
                break;
            case 22:
                yv1 yv1Var4 = (yv1) obj3;
                ntb ntbVar = (ntb) obj2;
                Long l = (Long) obj;
                if (yv1Var4.k4 == 1) {
                    qk.I(yv1Var4.getParentActivity(), yv1Var4.q6, new ag((Object) yv1Var4, (Object) ntbVar, (Object) l, (byte) 12), yv1Var4.Na);
                    break;
                } else {
                    yv1Var4.Kb(ntbVar, true, 0, l.longValue());
                    break;
                }
            case 23:
                yv1 yv1Var5 = (yv1) obj3;
                ze[] zeVarArr = (ze[]) obj2;
                zjd zjdVar = (zjd) obj;
                try {
                    zeVarArr[0].dismiss();
                } catch (Throwable unused2) {
                }
                zeVarArr[0] = null;
                if (zjdVar != null) {
                    if (zjdVar.votes_graph instanceof buc) {
                        eu2.v(null, 2131746688, v41.b0(yv1Var5), R.raw.timer_toast, 24);
                        break;
                    } else {
                        new qs8(yv1Var5.getParentActivity(), yv1Var5.Na, zjdVar).show();
                        break;
                    }
                }
                break;
            case 24:
                ((yv1) obj3).nc = true;
                ((oj1) obj2).run();
                break;
            case 25:
                ib9 ib9Var = (ib9) obj2;
                String str13 = (String) obj;
                yv1 yv1Var6 = ((xr1) obj3).b;
                if (ib9Var != null) {
                    i2 = ((e) yv1Var6).currentAccount;
                    jb9.f(i2).k(ib9Var.a, str13);
                }
                yv1Var6.j4 = str13;
                yv1Var6.t1.setTitle(str13);
                break;
            case 26:
                dc7 dc7Var = (dc7) obj2;
                Long l2 = (Long) obj;
                yv1 yv1Var7 = ((kv1) obj3).a;
                if (yv1Var7.y5()) {
                    mha c2 = mha.c(dc7Var.F0(), yv1Var7.q6, yv1Var7.K5, yv1Var7.q4, null, false, null, null, null, true, 0, 0, null, false);
                    c2.K = yv1Var7.h7();
                    c2.Y = l2.longValue();
                    yv1Var7.getSendMessagesHelper().q0(c2);
                    break;
                }
                break;
            case 27:
                pd2 pd2Var = (pd2) obj2;
                yv1 yv1Var8 = ((kv1) obj3).a;
                if (((Boolean) obj).booleanValue()) {
                    while (i3 < yv1Var8.E0.getChildCount()) {
                        View childAt = yv1Var8.E0.getChildAt(i3);
                        if (childAt instanceof pd2) {
                            pd2 pd2Var2 = (pd2) childAt;
                            if (pd2Var2.getMessageObject() != null && pd2Var2.getMessageObject().C4()) {
                                pd2Var2.e4();
                            }
                        }
                        i3++;
                    }
                    break;
                } else {
                    if (pd2Var.getMessageObject() != null) {
                        pd2Var.getMessageObject().u2 = Boolean.FALSE;
                    }
                    pd2Var.e4();
                    break;
                }
                break;
            case 28:
                b(obj);
                break;
            default:
                TLRPC.Message message = (TLRPC.Message) obj2;
                ((kv1) obj3).a.getMessagesController().t(message.id, -1, gj3.n(message.peer_id), (String) obj, true);
                break;
        }
    }
}
