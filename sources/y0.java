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
import org.telegram.tlgen.TLMethod_messages_sendQuickReplyMessages;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.RadioButton;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.m;
import org.telegram.ui.o;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class y0 implements cqc {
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
    @Override // cqc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj) {
        TLRPC.Document document;
        bcd bcdVar;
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
        qw0 qw0Var;
        zv1 zv1Var;
        ps1 ps1Var;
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
                        z0Var.h.k(gu5.b(document), "24_24", gu5.c(uf4.y(document.thumbs, 24, false, null, false), document), "24_24", sy3.g(str5), null);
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
                        String r = vw0.r(str4);
                        oVar.Y(new tpa(oVar.M, null, r, false, r, false, bm.B(oVar.i0.getBackgroundColor()) < 0.721f ? new n83() : null));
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
                        kh0 kh0Var = new kh0();
                        kh0Var.a = true;
                        e T = LaunchActivity.T();
                        if (T != null) {
                            T.showAsSheet(new kn0(pxVar != null ? new xt(oVar, b3) : null, new ut(oVar, b3)), kh0Var);
                            break;
                        }
                    } else {
                        byte b4 = 3;
                        if (num.intValue() == 8) {
                            kh0 kh0Var2 = new kh0();
                            kh0Var2.a = true;
                            e T2 = LaunchActivity.T();
                            if (T2 != null) {
                                T2.showAsSheet(new ln5(pxVar != null ? new xt(oVar, b4) : null, new ut(oVar, b4)), kh0Var2);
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
                                    e T3 = LaunchActivity.T();
                                    if (T3 != null) {
                                        kh0 kh0Var3 = new kh0();
                                        kh0Var3.a = true;
                                        T3.showAsSheet(new ubd(new ut(oVar, b4)), kh0Var3);
                                        break;
                                    }
                                } else {
                                    ry0 j = vu8.j(oVar.M, false, 1, null);
                                    j.t0 = false;
                                    LinearLayout linearLayout = new LinearLayout(oVar.M);
                                    linearLayout.setPadding(0, 0, 0, bm.M(4.0f));
                                    linearLayout.setOrientation(1);
                                    jm5 jm5Var = new jm5(oVar.M, (k0c) null);
                                    jm5Var.setText(wi6.M0(2131750560, null));
                                    linearLayout.addView(jm5Var, o6f.t(-2, -2, 51, 3, 1, 3, 0));
                                    linearLayout.addView(new yx(oVar, oVar.M), o6f.t(-1, -2, 51, 3, 0, 3, 0));
                                    jm5 jm5Var2 = new jm5(oVar.M, (k0c) null);
                                    jm5Var2.setText(wi6.M0(2131750555, null));
                                    linearLayout.addView(jm5Var2, o6f.t(-2, -2, 51, 3, 4, 3, 2));
                                    int i6 = 0;
                                    while (i6 < b3) {
                                        Activity activity2 = oVar.M;
                                        kd kdVar = new kd((Context) activity2, (byte) (z ? 1 : 0));
                                        int i7 = p0c.c6;
                                        tx9 d0 = p0c.d0(p0c.v0(null, i7, false), b3, -1);
                                        n1c M2 = r1c.M(i7);
                                        kdVar.setBackground(d0);
                                        r1c.j(kdVar, d0, null, M2, null);
                                        RadioButton radioButton = new RadioButton(activity2);
                                        kdVar.b = radioButton;
                                        radioButton.setSize(bm.M(20.0f));
                                        r1c.O(radioButton, p0c.x5, p0c.y5, null);
                                        boolean z4 = wi6.a0;
                                        kdVar.addView(radioButton, o6f.d(22, 22.0f, (z4 ? 5 : 3) | 48, z4 ? 0 : 22, 13.0f, z4 ? 22 : 0, 0.0f));
                                        TextView textView = new TextView(activity2);
                                        r1c.X(textView, p0c.A6, null);
                                        vu8.x(textView, 1, 16.0f, 1, 1);
                                        textView.setSingleLine(true);
                                        textView.setGravity((wi6.a0 ? 5 : 3) | 16);
                                        boolean z5 = wi6.a0;
                                        kdVar.addView(textView, o6f.d(-1, -1.0f, (z5 ? 5 : 3) | 48, z5 ? 17 : 62, 0.0f, z5 ? 62 : 17, 0.0f));
                                        kdVarArr[i6] = kdVar;
                                        if (i6 == 0) {
                                            String M0 = wi6.M0(2131751556, null);
                                            Typeface typeface = Typeface.DEFAULT;
                                            textView.setText(M0);
                                            textView.setTypeface(typeface);
                                            kdVar.setContentDescription(M0);
                                            kdVar.invalidate();
                                        } else if (i6 == 1) {
                                            Typeface typeface2 = Typeface.SERIF;
                                            textView.setText("Serif");
                                            textView.setTypeface(typeface2);
                                            kdVar.setContentDescription("Serif");
                                            kdVar.invalidate();
                                        }
                                        ((RadioButton) kdVarArr[i6].b).a(i6 == oVar.a, false);
                                        kdVarArr[i6].setTag(Integer.valueOf(i6));
                                        kdVarArr[i6].setOnClickListener(new vt(oVar, b5));
                                        linearLayout.addView(kdVarArr[i6], o6f.o(-1, 50));
                                        i6++;
                                        b3 = 2;
                                    }
                                    j.N = linearLayout;
                                    oVar.J = j;
                                    oVar.Y(j);
                                    break;
                                }
                            } else if (num.intValue() != 5) {
                                if (num.intValue() == 10 && (bcdVar = oVar.v0[0].F) != null && bcdVar.b() != null) {
                                    oVar.e(bcdVar.b(), null, 1);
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
                                    String F = uf4.F(file);
                                    Pattern pattern = zs6.a;
                                    bm.w2(file, null, ("diff".equalsIgnoreCase(F) || "patch".equalsIgnoreCase(F)) ? "text/x-diff" : "text/markdown", oVar.M, null, true);
                                    break;
                                } else if (str != null) {
                                    String L0 = bm.L0(str2, true);
                                    String L02 = bm.L0(str, true);
                                    eu euVar = new eu(oVar, str, z3 ? 1 : 0);
                                    rd rdVar = new rd(oVar, L02, L0, b3);
                                    if (!oVar.v0[0].e() || !pk7.u1(oVar.Y).U2(L02) || pk7.u1(oVar.Y).S2(true)) {
                                        euVar.run();
                                        break;
                                    } else {
                                        dk.l0(activity, null, str, true, new xg2((Object) rdVar, (Object) euVar, (byte) (z2 ? 1 : 0)));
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
                    int i8 = 0;
                    while (i3 < uRLSpanArr.length) {
                        length = Math.min(spannableStringBuilder.getSpanStart(uRLSpanArr[i3]), length);
                        i8 = Math.max(spannableStringBuilder.getSpanEnd(uRLSpanArr[i3]), i8);
                        i3++;
                    }
                    Pattern pattern2 = Utilities.a;
                    try {
                        uri = Uri.parse(str7);
                    } catch (Exception unused) {
                        uri = null;
                    }
                    if (uri == null || !TextUtils.equals(uri.getScheme(), "javascript")) {
                        if ((uRLSpanArr.length <= 0 || length != 0 || i8 <= 0) && (uri == null || uri.getScheme() == null)) {
                            ib.b(activity4, str7);
                            qw0 webView = mVar2.getWebView();
                            String str8 = x6a.a().b;
                            webView.loadUrl(str8 != null ? str8 + URLEncoder.encode(str7) : null);
                            break;
                        } else {
                            if (uri != null && uri.getScheme() == null && uri.getHost() == null && uri.getPath() != null) {
                                str7 = s11.x(uri, "https", null, uri.getEncodedPath(), "/");
                            }
                            mVar2.getWebView().loadUrl(str7);
                            break;
                        }
                    }
                }
                break;
            case 4:
                bm.g3(new lz6(obj3, obj, obj2, (byte) 15));
                break;
            case 5:
                as0 as0Var = (as0) obj3;
                dv0 dv0Var = (dv0) obj2;
                int[] iArr = (int[]) obj;
                as0Var.getClass();
                boolean z6 = false;
                while (i3 < iArr.length) {
                    if (iArr[i3] == 0) {
                        z6 = true;
                    }
                    i3++;
                }
                as0Var.d = true;
                as0Var.e = true;
                as0Var.j();
                Iterator it = as0Var.f.iterator();
                while (it.hasNext()) {
                    ((Runnable) it.next()).run();
                }
                dv0Var.a(Boolean.TRUE, Boolean.valueOf(z6));
                break;
            case 6:
                as0 as0Var2 = (as0) obj3;
                vk8 vk8Var = (vk8) obj2;
                int[] iArr2 = (int[]) obj;
                boolean z7 = false;
                while (i3 < iArr2.length) {
                    if (iArr2[i3] == 0) {
                        z7 = true;
                    }
                    i3++;
                }
                as0Var2.d = z7;
                as0Var2.e = z7;
                as0Var2.j();
                Iterator it2 = as0Var2.f.iterator();
                while (it2.hasNext()) {
                    ((Runnable) it2.next()).run();
                }
                if (vk8Var != null) {
                    vk8Var.run();
                    break;
                }
                break;
            case 7:
                ((File[]) obj3)[0] = (File) obj;
                ((it0) obj2).run();
                break;
            case 8:
                ((wx0) obj3).d.E.D((String) obj2, (String) obj, false);
                break;
            case 9:
                dz0 dz0Var = (dz0) obj3;
                cz0 cz0Var = (cz0) obj2;
                e eVar = (e) obj;
                if (eVar != null) {
                    if ((eVar instanceof zv1) && (ps1Var = (zv1Var = (zv1) eVar).b0) != null) {
                        ps1Var.V();
                        zv1Var.b0.O0(true, false, true);
                    }
                    if (eVar.getContext() != null && eVar.getParentActivity() != null) {
                        by0 by0Var = new by0(eVar.getContext(), eVar.getResourceProvider());
                        by0Var.m0 = eVar.getParentActivity();
                        if (cz0Var != null && cz0Var.a != null) {
                            by0Var.G0 = true;
                            boolean z8 = cz0Var.o;
                            by0Var.X = z8;
                            if (z8) {
                                by0Var.A(cz0Var.r, false);
                            }
                            if (cz0Var.n) {
                                i = cz0Var.q;
                            } else {
                                int i9 = cz0Var.p;
                                if (i9 < 0) {
                                    i9 = p0c.X5;
                                }
                                i = p0c.u0(i9, by0Var.G);
                            }
                            by0Var.y(i, cz0Var.n, false);
                            by0Var.D(cz0Var.s, false);
                            by0Var.H0 = cz0Var.j;
                            by0Var.I0 = cz0Var.k;
                            boolean z9 = cz0Var.u;
                            by0Var.y0 = z9;
                            tx0 tx0Var = by0Var.E;
                            tx0Var.setIsBackButtonVisible(z9);
                            by0Var.x.setAllowSwipes(cz0Var.l);
                            bm.P3(by0Var.Y.getBackButton(), by0Var.y0 ? R.drawable.ic_ab_back : R.drawable.ic_close_white);
                            fr0 fr0Var = by0Var.o0;
                            if (fr0Var != null) {
                                boolean z10 = by0Var.y0;
                                fr0Var.L = z10;
                                fr0Var.M.e(z10);
                                fr0Var.invalidate();
                            }
                            by0Var.t0 = cz0Var.y;
                            by0Var.B0 = Boolean.valueOf(cz0Var.B);
                            by0Var.C0 = cz0Var.C;
                            bt0 bt0Var = cz0Var.K;
                            by0Var.D0 = bt0Var;
                            if (bt0Var != null) {
                                zs0 zs0Var = bt0Var.r;
                                SensorManager sensorManager = bt0Var.a;
                                if (bt0Var.l) {
                                    bt0Var.l = false;
                                    if (sensorManager != null) {
                                        Sensor sensor = bt0Var.b;
                                        if (sensor != null) {
                                            f = 0.721f;
                                            sensorManager.registerListener(bt0Var.n, sensor, bt0.a(bt0Var.c));
                                        } else {
                                            f = 0.721f;
                                        }
                                        Sensor sensor2 = bt0Var.d;
                                        if (sensor2 != null) {
                                            sensorManager.registerListener(bt0Var.p, sensor2, bt0.a(bt0Var.e));
                                        }
                                        Sensor sensor3 = bt0Var.g;
                                        if (sensor3 != null) {
                                            sensorManager.registerListener(zs0Var, sensor3, bt0.a(bt0Var.h));
                                        }
                                        Sensor sensor4 = bt0Var.f;
                                        if (sensor4 != null) {
                                            sensorManager.registerListener(zs0Var, sensor4, bt0.a(bt0Var.h));
                                        }
                                        Sensor sensor5 = bt0Var.i;
                                        if (sensor5 != null) {
                                            sensorManager.registerListener(bt0Var.t, sensor5, bt0.a(bt0Var.j));
                                        }
                                        kqVar = cz0Var.w;
                                        if (kqVar != null) {
                                            xx0 xx0Var = by0Var.n0;
                                            int totalHeight = xx0Var.getTotalHeight();
                                            xx0Var.e = kqVar;
                                            eq0[] eq0VarArr = xx0Var.f;
                                            gq0.b(eq0VarArr[0].l, (fq0) kqVar.c, false);
                                            gq0.b(eq0VarArr[1].l, (fq0) kqVar.d, false);
                                            xx0Var.invalidate();
                                            if (totalHeight != xx0Var.getTotalHeight() && xx0Var.r != null) {
                                                int totalHeight2 = xx0Var.getTotalHeight();
                                                Runnable runnable = xx0Var.r;
                                                if (totalHeight < totalHeight2) {
                                                    bm.h3(runnable, 200L);
                                                } else {
                                                    runnable.run();
                                                }
                                            }
                                            int i10 = kqVar.b;
                                            Paint paint = xx0Var.a;
                                            xx0Var.e.b = i10;
                                            paint.setColor(i10);
                                            xx0Var.d.a(i10, true);
                                        }
                                        by0Var.C(cz0Var.z, false, cz0Var.A);
                                        sdd sddVar = cz0Var.a;
                                        by0Var.I = sddVar == null ? sddVar.a : znc.t0;
                                        qw0Var = cz0Var.b;
                                        if (qw0Var == null) {
                                            qw0Var.onResume();
                                            tx0Var.L(by0Var.I, cz0Var.b, cz0Var.d, cz0Var.f, cz0Var.e);
                                            boolean z11 = cz0Var.t || cz0Var.b.b;
                                            String str9 = cz0Var.x;
                                            tx0Var.e("setState(" + z11 + ", " + str9 + ")");
                                            tx0Var.O = z11;
                                            tx0Var.b = str9;
                                            if (p0c.I.o() != cz0Var.D) {
                                                tx0Var.w();
                                            }
                                        } else {
                                            sddVar.q = null;
                                            sddVar.r = 0L;
                                        }
                                        by0Var.x(eVar, cz0Var.a);
                                        by0Var.d0 = cz0Var.v;
                                        if (cz0Var.G) {
                                            by0Var.X0 = true;
                                            by0Var.j();
                                            zw zwVar = by0Var.Z0;
                                            String r2 = by0Var.o() ? by0Var.x0.e : moc.r(pk7.u1(by0Var.I).Z1(Long.valueOf(by0Var.J)));
                                            String str10 = cz0Var.H;
                                            by0Var.Y0 = str10;
                                            zwVar.a(r2, str10);
                                            zw zwVar2 = by0Var.Z0;
                                            Paint paint2 = by0Var.R;
                                            zwVar2.b(bm.B(paint2.getColor()) <= f, false);
                                            by0Var.Z0.setBackgroundColor(paint2.getColor());
                                            by0Var.Z0.setVisibility(0);
                                            by0Var.Z0.setAlpha(1.0f);
                                        }
                                        by0Var.t(cz0Var.L);
                                        dz0Var.h(dz0Var.x, cz0Var, false);
                                        by0Var.show();
                                        break;
                                    }
                                }
                            }
                            f = 0.721f;
                            kqVar = cz0Var.w;
                            if (kqVar != null) {
                            }
                            by0Var.C(cz0Var.z, false, cz0Var.A);
                            sdd sddVar2 = cz0Var.a;
                            by0Var.I = sddVar2 == null ? sddVar2.a : znc.t0;
                            qw0Var = cz0Var.b;
                            if (qw0Var == null) {
                            }
                            by0Var.x(eVar, cz0Var.a);
                            by0Var.d0 = cz0Var.v;
                            if (cz0Var.G) {
                            }
                            by0Var.t(cz0Var.L);
                            dz0Var.h(dz0Var.x, cz0Var, false);
                            by0Var.show();
                        }
                    }
                }
                break;
            case 10:
                iz0 iz0Var = (iz0) obj2;
                ((cz0) obj3).m = (Bitmap) obj;
                iz0Var.d().setDrawingFromOverlay(false);
                iz0Var.release();
                break;
            case 11:
                kz0 kz0Var = (kz0) obj2;
                lz0 lz0Var = (lz0) ((hz0) obj3).q;
                if (((Boolean) obj).booleanValue()) {
                    kz0Var.a(1.0f);
                    if (lz0Var.a.getTabs().isEmpty()) {
                        lz0Var.a(false);
                        break;
                    }
                } else {
                    kz0Var.a(0.0f);
                    break;
                }
                break;
            case 12:
                View view = (View) obj3;
                q51 q51Var = (q51) obj2;
                Runnable runnable2 = (Runnable) obj;
                if (view != null) {
                    view.requestFocus();
                }
                bm.x1(q51Var);
                bm.h3(runnable2, 80L);
                break;
            case 13:
                qd1 qd1Var = (qd1) obj3;
                vd1 vd1Var = (vd1) obj2;
                Boolean bool = (Boolean) obj;
                qd1Var.a.o(bool.booleanValue());
                qd1Var.f(bool.booleanValue() ? vd1Var : null);
                break;
            case 14:
                fi1 fi1Var = (fi1) obj3;
                cqc cqcVar = (cqc) obj2;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj;
                boolean startsWith = tL_error.text.startsWith("FLOOD_WAIT");
                String str11 = tL_error.text;
                if (startsWith) {
                    fi1Var.f = Utilities.z(str11).intValue();
                } else if (str11.startsWith("BOOSTS_EMPTY")) {
                    fi1Var.b = true;
                }
                fi1Var.a = false;
                cqcVar.a(fi1Var);
                break;
            case 15:
                fj1 fj1Var = (fj1) obj3;
                TLRPC.Chat chat = (TLRPC.Chat) obj2;
                TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = (TL_stories.TL_premium_boostsStatus) obj;
                fj1Var.c = tL_premium_boostsStatus;
                if (tL_premium_boostsStatus != null) {
                    int i11 = tL_premium_boostsStatus.level;
                    fj1Var.b = i11;
                    if (chat != null) {
                        chat.flags |= 1024;
                        chat.level = i11;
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
                gk7 gk7Var = (gk7) obj2;
                View view2 = (View) obj;
                if (view2 instanceof vi1) {
                    vi1 vi1Var = (vi1) view2;
                    vi1Var.setBackgroundColor(p0c.u0(p0c.X5, wi1Var.a));
                    wi1Var.b.getClass();
                    int U = RecyclerView.U(view2);
                    if (gk7Var != null) {
                        ArrayList arrayList = gk7Var.c;
                        if (U >= 0 && U < arrayList.size()) {
                            vi1Var.a((fk7) arrayList.get(U));
                        }
                    }
                    view2.invalidate();
                    break;
                }
                break;
            case 17:
                qb6 qb6Var = (qb6) obj2;
                qb6Var.n1((fi1) obj);
                ((sk1) obj3).m0.showDialog(qb6Var);
                break;
            case 18:
                ((zv1) obj3).O9((uk5[]) obj2, (g16) obj);
                break;
            case 19:
                zv1 zv1Var2 = (zv1) obj3;
                zv1Var2.getClass();
                TLMethod_messages_sendQuickReplyMessages tLMethod_messages_sendQuickReplyMessages = new TLMethod_messages_sendQuickReplyMessages();
                tLMethod_messages_sendQuickReplyMessages.peer = zv1Var2.getMessagesController().l1(zv1Var2.m6);
                tLMethod_messages_sendQuickReplyMessages.shortcut_id = ((ac9) obj2).a;
                zv1Var2.getConnectionsManager().sendRequest(tLMethod_messages_sendQuickReplyMessages, null);
                ps1 ps1Var2 = zv1Var2.b0;
                if (ps1Var2 != null) {
                    ps1Var2.setFieldText(null);
                    break;
                }
                break;
            case 20:
                zv1 zv1Var3 = (zv1) obj3;
                zv1Var3.getClass();
                nia b6 = nia.b((String) obj2, zv1Var3.m6, zv1Var3.G5, zv1Var3.n4, null, false, null, null, null, true, 0, 0, null, false);
                b6.K = zv1Var3.W6();
                b6.S = ((Long) obj).longValue();
                b6.T = zv1Var3.i7();
                b6.V = zv1Var3.z5;
                zv1Var3.getSendMessagesHelper().q0(b6);
                zv1Var3.b0.setFieldText("");
                zv1Var3.B7(false);
                break;
            case 21:
                zv1 zv1Var4 = (zv1) obj3;
                TLRPC.BotInlineResult botInlineResult = (TLRPC.BotInlineResult) obj2;
                Long l = (Long) obj;
                if (zv1Var4.h4 == 1) {
                    dk.I(zv1Var4.getParentActivity(), zv1Var4.m6, new cf((Object) zv1Var4, (Object) botInlineResult, (Object) l, (byte) 13), zv1Var4.Ia);
                    break;
                } else {
                    zv1Var4.yb(botInlineResult, true, 0, l.longValue());
                    break;
                }
            case 22:
                zv1 zv1Var5 = (zv1) obj3;
                de[] deVarArr = (de[]) obj2;
                TL_stats.TL_statsPollStats tL_statsPollStats = (TL_stats.TL_statsPollStats) obj;
                try {
                    deVarArr[0].dismiss();
                } catch (Throwable unused2) {
                }
                deVarArr[0] = null;
                if (tL_statsPollStats != null) {
                    if (tL_statsPollStats.votes_graph instanceof TL_stats.TL_statsGraphError) {
                        xu2.u(null, 2131746749, j41.b0(zv1Var5), R.raw.timer_toast, 24);
                        break;
                    } else {
                        new zs8(zv1Var5.getParentActivity(), zv1Var5.Ia, tL_statsPollStats).show();
                        break;
                    }
                }
                break;
            case 23:
                zv1 zv1Var6 = (zv1) obj3;
                fc7 fc7Var = (fc7) obj2;
                TLRPC.SuggestedPost c = ((te7) obj).c();
                if (fc7Var != null && fc7Var.k != null) {
                    zv1Var6.getMessagesController().e(fc7Var, c);
                    break;
                }
                break;
            case 24:
                ((zv1) obj3).jc = true;
                ((ek1) obj2).run();
                break;
            case 25:
                ac9 ac9Var = (ac9) obj2;
                String str12 = (String) obj;
                zv1 zv1Var7 = ((qr1) obj3).b;
                if (ac9Var != null) {
                    i2 = ((e) zv1Var7).currentAccount;
                    bc9.f(i2).k(ac9Var.a, str12);
                }
                zv1Var7.g4 = str12;
                zv1Var7.q1.setTitle(str12);
                break;
            case 26:
                fc7 fc7Var2 = (fc7) obj2;
                Long l2 = (Long) obj;
                zv1 zv1Var8 = ((jv1) obj3).a;
                if (zv1Var8.q5()) {
                    nia b7 = nia.b(fc7Var2.F0(), zv1Var8.m6, zv1Var8.G5, zv1Var8.n4, null, false, null, null, null, true, 0, 0, null, false);
                    b7.K = zv1Var8.W6();
                    b7.Y = l2.longValue();
                    zv1Var8.getSendMessagesHelper().q0(b7);
                    break;
                }
                break;
            case 27:
                yd2 yd2Var = (yd2) obj2;
                zv1 zv1Var9 = ((jv1) obj3).a;
                if (((Boolean) obj).booleanValue()) {
                    while (i3 < zv1Var9.B0.getChildCount()) {
                        View childAt = zv1Var9.B0.getChildAt(i3);
                        if (childAt instanceof yd2) {
                            yd2 yd2Var2 = (yd2) childAt;
                            if (yd2Var2.getMessageObject() != null && yd2Var2.getMessageObject().y4()) {
                                yd2Var2.Z3();
                            }
                        }
                        i3++;
                    }
                    break;
                } else {
                    if (yd2Var.getMessageObject() != null) {
                        yd2Var.getMessageObject().u2 = Boolean.FALSE;
                    }
                    yd2Var.Z3();
                    break;
                }
                break;
            case 28:
                jv1 jv1Var = (jv1) obj3;
                y0 y0Var = (y0) obj2;
                boolean booleanValue = ((Boolean) obj).booleanValue();
                zv1 zv1Var10 = jv1Var.a;
                if (booleanValue) {
                    zv1Var10.getMessagesController().V4(true);
                    j41.b0(zv1Var10).P(R.raw.chats_infotip, bm.H2(bm.R2(wi6.M0(2131745158, null), -1, 2, new su1(jv1Var, b2), null), true)).k(true);
                    y0Var.a(Boolean.TRUE);
                    break;
                } else {
                    j41.b0(zv1Var10).I(R.raw.error, wi6.M0(2131754296, null), wi6.M0(2131754297, null)).j();
                    break;
                }
            default:
                TLRPC.Message message = (TLRPC.Message) obj2;
                ((jv1) obj3).a.getMessagesController().t(message.id, -1, qi3.n(message.peer_id), (String) obj, true);
                break;
        }
    }
}
