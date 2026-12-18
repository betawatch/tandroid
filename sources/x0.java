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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class x0 implements yvc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ x0(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    /* JADX WARN: Removed duplicated region for block: B:188:0x0473  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x04cc  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x04d7  */
    /* JADX WARN: Removed duplicated region for block: B:212:0x053f  */
    /* JADX WARN: Removed duplicated region for block: B:223:0x052c  */
    /* JADX WARN: Removed duplicated region for block: B:224:0x04cf  */
    @Override // yvc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj) {
        TLRPC.Document document;
        djd djdVar;
        String str;
        String str2;
        File file;
        String str3;
        FrameLayout frameLayout;
        String str4;
        Uri uri;
        int i;
        float f;
        lq lqVar;
        ix0 ix0Var;
        zw1 zw1Var;
        ot1 ot1Var;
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
                        y0Var.h.k(qy5.b(document), "24_24", qy5.c(kj4.x(document.thumbs, 24, false, null, false), document), "24_24", m14.g(str5), null);
                        break;
                    }
                }
                break;
            case 1:
                zd zdVar = (zd) obj3;
                Float f2 = (Float) obj;
                if (zdVar.n == ((ValueAnimator[]) obj2)[0]) {
                    xd xdVar = zdVar.k;
                    float floatValue = f2.floatValue();
                    if (xdVar.b != floatValue) {
                        xdVar.b = floatValue;
                        xdVar.invalidate();
                    }
                    ee eeVar = zdVar.o;
                    hn0 hn0Var = eeVar.H0;
                    if (hn0Var != null) {
                        hn0Var.updateColors();
                        eeVar.b1.invalidate();
                        break;
                    }
                }
                break;
            case 2:
                o oVar = (o) obj3;
                Activity activity = (Activity) obj2;
                Integer num = (Integer) obj;
                rx rxVar = oVar.O;
                ld[] ldVarArr = oVar.X0;
                if ((!oVar.y0[0].b() || oVar.y0[0].c.I != null) && oVar.P != null) {
                    if (num.intValue() == 1) {
                        vu vuVar = oVar.l0;
                        int M = cm.M(56.0f);
                        oVar.N0 = M;
                        vuVar.setHeight(M);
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
                        String r = nx0.r(str4);
                        oVar.Y(new tva(oVar.P, null, r, false, r, false, cm.B(oVar.l0.getBackgroundColor()) < 0.721f ? new y93() : null));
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
                        o.c(str3, oVar.b0, frameLayout, rxVar, null);
                        break;
                    } else if (num.intValue() == 7) {
                        vh0 vh0Var = new vh0();
                        vh0Var.a = true;
                        e S = LaunchActivity.S();
                        if (S != null) {
                            S.showAsSheet(new do0(rxVar != null ? new zt(oVar, b3) : null, new wt(oVar, b3)), vh0Var);
                            break;
                        }
                    } else {
                        byte b4 = 3;
                        if (num.intValue() == 8) {
                            vh0 vh0Var2 = new vh0();
                            vh0Var2.a = true;
                            e S2 = LaunchActivity.S();
                            if (S2 != null) {
                                S2.showAsSheet(new sr5(rxVar != null ? new zt(oVar, b4) : null, new wt(oVar, b4)), vh0Var2);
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
                                    e S3 = LaunchActivity.S();
                                    if (S3 != null) {
                                        vh0 vh0Var3 = new vh0();
                                        vh0Var3.a = true;
                                        S3.showAsSheet(new uid(new wt(oVar, b4)), vh0Var3);
                                        break;
                                    }
                                } else {
                                    jz0 i6 = wz8.i(oVar.P, false, 1, null);
                                    i6.w0 = false;
                                    LinearLayout linearLayout = new LinearLayout(oVar.P);
                                    linearLayout.setPadding(0, 0, 0, cm.M(4.0f));
                                    linearLayout.setOrientation(1);
                                    qq5 qq5Var = new qq5(oVar.P, (f6c) null);
                                    qq5Var.setText(on6.M0(2131750563, null));
                                    linearLayout.addView(qq5Var, zdf.t(-2, -2, 51, 3, 1, 3, 0));
                                    linearLayout.addView(new ay(oVar, oVar.P), zdf.t(-1, -2, 51, 3, 0, 3, 0));
                                    qq5 qq5Var2 = new qq5(oVar.P, (f6c) null);
                                    qq5Var2.setText(on6.M0(2131750558, null));
                                    linearLayout.addView(qq5Var2, zdf.t(-2, -2, 51, 3, 4, 3, 2));
                                    int i7 = 0;
                                    while (i7 < b3) {
                                        Activity activity2 = oVar.P;
                                        ld ldVar = new ld((Context) activity2, (byte) (z ? 1 : 0));
                                        int i8 = j6c.c6;
                                        w2a c0 = j6c.c0(j6c.v0(null, i8, false), b3, -1);
                                        i7c M2 = m7c.M(i8);
                                        ldVar.setBackground(c0);
                                        m7c.j(ldVar, c0, null, M2, null);
                                        RadioButton radioButton = new RadioButton(activity2);
                                        ldVar.b = radioButton;
                                        radioButton.setSize(cm.M(20.0f));
                                        m7c.O(radioButton, j6c.x5, j6c.y5, null);
                                        boolean z4 = on6.a0;
                                        ldVar.addView(radioButton, zdf.d(22, 22.0f, (z4 ? 5 : 3) | 48, z4 ? 0 : 22, 13.0f, z4 ? 22 : 0, 0.0f));
                                        TextView textView = new TextView(activity2);
                                        m7c.X(textView, j6c.A6, null);
                                        wz8.x(textView, 1, 16.0f, 1, 1);
                                        textView.setSingleLine(true);
                                        textView.setGravity((on6.a0 ? 5 : 3) | 16);
                                        boolean z5 = on6.a0;
                                        ldVar.addView(textView, zdf.d(-1, -1.0f, (z5 ? 5 : 3) | 48, z5 ? 17 : 62, 0.0f, z5 ? 62 : 17, 0.0f));
                                        ldVarArr[i7] = ldVar;
                                        if (i7 == 0) {
                                            String M0 = on6.M0(2131751559, null);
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
                                        ldVarArr[i7].setOnClickListener(new xt(oVar, b5));
                                        linearLayout.addView(ldVarArr[i7], zdf.o(-1, 50));
                                        i7++;
                                        b3 = 2;
                                    }
                                    i6.Q = linearLayout;
                                    oVar.M = i6;
                                    oVar.Y(i6);
                                    break;
                                }
                            } else if (num.intValue() != 5) {
                                if (num.intValue() == 10 && (djdVar = oVar.y0[0].I) != null && djdVar.b() != null) {
                                    oVar.e(djdVar.b(), null, 1);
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
                                str = oVar.y0[0].getWebView().getUrl();
                                str2 = oVar.y0[0].getWebView().getOpenURL();
                                file = null;
                            }
                            Activity activity3 = oVar.P;
                            if (activity3 != null && !activity3.isFinishing()) {
                                if (file != null) {
                                    String E = kj4.E(file);
                                    Pattern pattern = rx6.a;
                                    cm.v2(file, null, ("diff".equalsIgnoreCase(E) || "patch".equalsIgnoreCase(E)) ? "text/x-diff" : "text/markdown", oVar.P, null, true);
                                    break;
                                } else if (str != null) {
                                    String K0 = cm.K0(str2, true);
                                    String K02 = cm.K0(str, true);
                                    gu guVar = new gu(oVar, str, z3 ? 1 : 0);
                                    sd sdVar = new sd(oVar, K02, K0, b3);
                                    if (!oVar.y0[0].e() || !ep7.s1(oVar.b0).T2(K02) || ep7.s1(oVar.b0).R2(true)) {
                                        guVar.run();
                                        break;
                                    } else {
                                        ek.l0(activity, null, str, true, new ai2((Object) sdVar, (Object) guVar, (byte) (z2 ? 1 : 0)));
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
                    cm.c(spannableStringBuilder, 1, false, true);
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
                            ix0 webView = mVar2.getWebView();
                            String str8 = sca.a().b;
                            webView.loadUrl(str8 != null ? str8 + URLEncoder.encode(str7) : null);
                            break;
                        } else {
                            if (uri != null && uri.getScheme() == null && uri.getHost() == null && uri.getPath() != null) {
                                str7 = l21.x(uri, "https", null, uri.getEncodedPath(), "/");
                            }
                            mVar2.getWebView().loadUrl(str7);
                            break;
                        }
                    }
                }
                break;
            case 4:
                cm.f3(new e47(obj3, obj, obj2, (byte) 15));
                break;
            case 5:
                ss0 ss0Var = (ss0) obj3;
                vv0 vv0Var = (vv0) obj2;
                int[] iArr = (int[]) obj;
                ss0Var.getClass();
                boolean z6 = false;
                while (i3 < iArr.length) {
                    if (iArr[i3] == 0) {
                        z6 = true;
                    }
                    i3++;
                }
                ss0Var.d = true;
                ss0Var.e = true;
                ss0Var.j();
                Iterator it = ss0Var.f.iterator();
                while (it.hasNext()) {
                    ((Runnable) it.next()).run();
                }
                vv0Var.a(Boolean.TRUE, Boolean.valueOf(z6));
                break;
            case 6:
                ss0 ss0Var2 = (ss0) obj3;
                k39 k39Var = (k39) obj2;
                int[] iArr2 = (int[]) obj;
                boolean z7 = false;
                while (i3 < iArr2.length) {
                    if (iArr2[i3] == 0) {
                        z7 = true;
                    }
                    i3++;
                }
                ss0Var2.d = z7;
                ss0Var2.e = z7;
                ss0Var2.j();
                Iterator it2 = ss0Var2.f.iterator();
                while (it2.hasNext()) {
                    ((Runnable) it2.next()).run();
                }
                if (k39Var != null) {
                    k39Var.run();
                    break;
                }
                break;
            case 7:
                ((File[]) obj3)[0] = (File) obj;
                ((au0) obj2).run();
                break;
            case 8:
                ((oy0) obj3).d.H.D((String) obj2, (String) obj, false);
                break;
            case 9:
                vz0 vz0Var = (vz0) obj3;
                uz0 uz0Var = (uz0) obj2;
                e eVar = (e) obj;
                if (eVar != null) {
                    if ((eVar instanceof zw1) && (ot1Var = (zw1Var = (zw1) eVar).d0) != null) {
                        ot1Var.V();
                        zw1Var.d0.Q0(true, false, true);
                    }
                    if (eVar.getContext() != null && eVar.getParentActivity() != null) {
                        ty0 ty0Var = new ty0(eVar.getContext(), eVar.getResourceProvider());
                        ty0Var.p0 = eVar.getParentActivity();
                        if (uz0Var != null && uz0Var.a != null) {
                            ty0Var.J0 = true;
                            boolean z8 = uz0Var.o;
                            ty0Var.a0 = z8;
                            if (z8) {
                                ty0Var.A(uz0Var.r, false);
                            }
                            if (uz0Var.n) {
                                i = uz0Var.q;
                            } else {
                                int i10 = uz0Var.p;
                                if (i10 < 0) {
                                    i10 = j6c.X5;
                                }
                                i = j6c.u0(i10, ty0Var.J);
                            }
                            ty0Var.y(i, uz0Var.n, false);
                            ty0Var.D(uz0Var.s, false);
                            ty0Var.K0 = uz0Var.j;
                            ty0Var.L0 = uz0Var.k;
                            boolean z9 = uz0Var.u;
                            ty0Var.B0 = z9;
                            ly0 ly0Var = ty0Var.H;
                            ly0Var.setIsBackButtonVisible(z9);
                            ty0Var.x.setAllowSwipes(uz0Var.l);
                            cm.O3(ty0Var.b0.getBackButton(), ty0Var.B0 ? R.drawable.ic_ab_back : R.drawable.ic_close_white);
                            xr0 xr0Var = ty0Var.r0;
                            if (xr0Var != null) {
                                boolean z10 = ty0Var.B0;
                                xr0Var.O = z10;
                                xr0Var.P.d(z10);
                                xr0Var.invalidate();
                            }
                            ty0Var.w0 = uz0Var.y;
                            ty0Var.E0 = Boolean.valueOf(uz0Var.B);
                            ty0Var.F0 = uz0Var.C;
                            tt0 tt0Var = uz0Var.K;
                            ty0Var.G0 = tt0Var;
                            if (tt0Var != null) {
                                qt0 qt0Var = tt0Var.r;
                                SensorManager sensorManager = tt0Var.a;
                                if (tt0Var.l) {
                                    tt0Var.l = false;
                                    if (sensorManager != null) {
                                        Sensor sensor = tt0Var.b;
                                        if (sensor != null) {
                                            f = 0.721f;
                                            sensorManager.registerListener(tt0Var.n, sensor, tt0.a(tt0Var.c));
                                        } else {
                                            f = 0.721f;
                                        }
                                        Sensor sensor2 = tt0Var.d;
                                        if (sensor2 != null) {
                                            sensorManager.registerListener(tt0Var.p, sensor2, tt0.a(tt0Var.e));
                                        }
                                        Sensor sensor3 = tt0Var.g;
                                        if (sensor3 != null) {
                                            sensorManager.registerListener(qt0Var, sensor3, tt0.a(tt0Var.h));
                                        }
                                        Sensor sensor4 = tt0Var.f;
                                        if (sensor4 != null) {
                                            sensorManager.registerListener(qt0Var, sensor4, tt0.a(tt0Var.h));
                                        }
                                        Sensor sensor5 = tt0Var.i;
                                        if (sensor5 != null) {
                                            sensorManager.registerListener(tt0Var.t, sensor5, tt0.a(tt0Var.j));
                                        }
                                        lqVar = uz0Var.w;
                                        if (lqVar != null) {
                                            py0 py0Var = ty0Var.q0;
                                            int totalHeight = py0Var.getTotalHeight();
                                            py0Var.e = lqVar;
                                            wq0[] wq0VarArr = py0Var.f;
                                            yq0.b(wq0VarArr[0].l, (xq0) lqVar.c, false);
                                            yq0.b(wq0VarArr[1].l, (xq0) lqVar.d, false);
                                            py0Var.invalidate();
                                            if (totalHeight != py0Var.getTotalHeight() && py0Var.r != null) {
                                                int totalHeight2 = py0Var.getTotalHeight();
                                                Runnable runnable = py0Var.r;
                                                if (totalHeight < totalHeight2) {
                                                    cm.g3(runnable, 200L);
                                                } else {
                                                    runnable.run();
                                                }
                                            }
                                            int i11 = lqVar.b;
                                            Paint paint = py0Var.a;
                                            py0Var.e.b = i11;
                                            paint.setColor(i11);
                                            py0Var.d.a(i11, true);
                                        }
                                        ty0Var.C(uz0Var.z, false, uz0Var.A);
                                        tkd tkdVar = uz0Var.a;
                                        ty0Var.L = tkdVar == null ? tkdVar.a : ztc.w0;
                                        ix0Var = uz0Var.b;
                                        if (ix0Var == null) {
                                            ix0Var.onResume();
                                            ly0Var.L(ty0Var.L, uz0Var.b, uz0Var.d, uz0Var.f, uz0Var.e);
                                            boolean z11 = uz0Var.t || uz0Var.b.b;
                                            String str9 = uz0Var.x;
                                            ly0Var.e("setState(" + z11 + ", " + str9 + ")");
                                            ly0Var.R = z11;
                                            ly0Var.b = str9;
                                            if (j6c.I.o() != uz0Var.D) {
                                                ly0Var.w();
                                            }
                                        } else {
                                            tkdVar.q = null;
                                            tkdVar.r = 0L;
                                        }
                                        ty0Var.x(eVar, uz0Var.a);
                                        ty0Var.g0 = uz0Var.v;
                                        if (uz0Var.G) {
                                            ty0Var.a1 = true;
                                            ty0Var.j();
                                            bx bxVar = ty0Var.c1;
                                            String r2 = ty0Var.o() ? ty0Var.A0.e : muc.r(ep7.s1(ty0Var.L).X1(Long.valueOf(ty0Var.M)));
                                            String str10 = uz0Var.H;
                                            ty0Var.b1 = str10;
                                            bxVar.a(r2, str10);
                                            bx bxVar2 = ty0Var.c1;
                                            Paint paint2 = ty0Var.U;
                                            bxVar2.b(cm.B(paint2.getColor()) <= f, false);
                                            ty0Var.c1.setBackgroundColor(paint2.getColor());
                                            ty0Var.c1.setVisibility(0);
                                            ty0Var.c1.setAlpha(1.0f);
                                        }
                                        ty0Var.t(uz0Var.L);
                                        vz0Var.h(vz0Var.x, uz0Var, false);
                                        ty0Var.show();
                                        break;
                                    }
                                }
                            }
                            f = 0.721f;
                            lqVar = uz0Var.w;
                            if (lqVar != null) {
                            }
                            ty0Var.C(uz0Var.z, false, uz0Var.A);
                            tkd tkdVar2 = uz0Var.a;
                            ty0Var.L = tkdVar2 == null ? tkdVar2.a : ztc.w0;
                            ix0Var = uz0Var.b;
                            if (ix0Var == null) {
                            }
                            ty0Var.x(eVar, uz0Var.a);
                            ty0Var.g0 = uz0Var.v;
                            if (uz0Var.G) {
                            }
                            ty0Var.t(uz0Var.L);
                            vz0Var.h(vz0Var.x, uz0Var, false);
                            ty0Var.show();
                        }
                    }
                }
                break;
            case 10:
                a01 a01Var = (a01) obj2;
                ((uz0) obj3).m = (Bitmap) obj;
                a01Var.d().setDrawingFromOverlay(false);
                a01Var.release();
                break;
            case 11:
                c01 c01Var = (c01) obj2;
                d01 d01Var = (d01) ((zz0) obj3).q;
                if (((Boolean) obj).booleanValue()) {
                    c01Var.a(1.0f);
                    if (d01Var.a.getTabs().isEmpty()) {
                        d01Var.a(false);
                        break;
                    }
                } else {
                    c01Var.a(0.0f);
                    break;
                }
                break;
            case 12:
                View view = (View) obj3;
                k61 k61Var = (k61) obj2;
                Runnable runnable2 = (Runnable) obj;
                if (view != null) {
                    view.requestFocus();
                }
                cm.w1(k61Var);
                cm.g3(runnable2, 80L);
                break;
            case 13:
                ke1 ke1Var = (ke1) obj3;
                pe1 pe1Var = (pe1) obj2;
                Boolean bool = (Boolean) obj;
                ke1Var.a.o(bool.booleanValue());
                ke1Var.f(bool.booleanValue() ? pe1Var : null);
                break;
            case 14:
                cj1 cj1Var = (cj1) obj3;
                yvc yvcVar = (yvc) obj2;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj;
                boolean startsWith = tL_error.text.startsWith("FLOOD_WAIT");
                String str11 = tL_error.text;
                if (startsWith) {
                    cj1Var.f = Utilities.z(str11).intValue();
                } else if (str11.startsWith("BOOSTS_EMPTY")) {
                    cj1Var.b = true;
                }
                cj1Var.a = false;
                yvcVar.a(cj1Var);
                break;
            case 15:
                ck1 ck1Var = (ck1) obj3;
                TLRPC.Chat chat = (TLRPC.Chat) obj2;
                TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = (TL_stories.TL_premium_boostsStatus) obj;
                ck1Var.c = tL_premium_boostsStatus;
                if (tL_premium_boostsStatus != null) {
                    int i12 = tL_premium_boostsStatus.level;
                    ck1Var.b = i12;
                    if (chat != null) {
                        chat.flags |= 1024;
                        chat.level = i12;
                    }
                }
                ck1Var.m1(true);
                f71 f71Var = ck1Var.T;
                if (f71Var != null) {
                    f71Var.setLoading(false);
                    break;
                }
                break;
            case 16:
                tj1 tj1Var = (tj1) obj3;
                vo7 vo7Var = (vo7) obj2;
                View view2 = (View) obj;
                if (view2 instanceof sj1) {
                    sj1 sj1Var = (sj1) view2;
                    sj1Var.setBackgroundColor(j6c.u0(j6c.X5, tj1Var.a));
                    tj1Var.b.getClass();
                    int U = RecyclerView.U(view2);
                    if (vo7Var != null) {
                        ArrayList arrayList = vo7Var.c;
                        if (U >= 0 && U < arrayList.size()) {
                            sj1Var.a((uo7) arrayList.get(U));
                        }
                    }
                    view2.invalidate();
                    break;
                }
                break;
            case 17:
                ig6 ig6Var = (ig6) obj2;
                ig6Var.m1((cj1) obj);
                ((rl1) obj3).p0.showDialog(ig6Var);
                break;
            case 18:
                ((zw1) obj3).T9((bp5[]) obj2, (y56) obj);
                break;
            case 19:
                zw1 zw1Var2 = (zw1) obj3;
                zw1Var2.getClass();
                TLRPC.TL_messages_sendQuickReplyMessages tL_messages_sendQuickReplyMessages = new TLRPC.TL_messages_sendQuickReplyMessages();
                tL_messages_sendQuickReplyMessages.peer = zw1Var2.getMessagesController().j1(zw1Var2.o6);
                tL_messages_sendQuickReplyMessages.shortcut_id = ((ah9) obj2).a;
                zw1Var2.getConnectionsManager().sendRequest(tL_messages_sendQuickReplyMessages, null);
                ot1 ot1Var2 = zw1Var2.d0;
                if (ot1Var2 != null) {
                    ot1Var2.setFieldText(null);
                    break;
                }
                break;
            case 20:
                zw1 zw1Var3 = (zw1) obj3;
                zw1Var3.getClass();
                loa b6 = loa.b((String) obj2, zw1Var3.o6, zw1Var3.I5, zw1Var3.p4, null, false, null, null, null, true, 0, 0, null, false);
                b6.K = zw1Var3.d7();
                b6.S = ((Long) obj).longValue();
                b6.T = zw1Var3.p7();
                b6.V = zw1Var3.B5;
                zw1Var3.getSendMessagesHelper().q0(b6);
                zw1Var3.d0.setFieldText("");
                zw1Var3.H7(false);
                break;
            case 21:
                zw1 zw1Var4 = (zw1) obj3;
                TLRPC.BotInlineResult botInlineResult = (TLRPC.BotInlineResult) obj2;
                Long l = (Long) obj;
                if (zw1Var4.j4 == 1) {
                    ek.I(zw1Var4.getParentActivity(), zw1Var4.o6, new df((Object) zw1Var4, (Object) botInlineResult, (Object) l, (byte) 12), zw1Var4.Ka);
                    break;
                } else {
                    zw1Var4.Db(botInlineResult, true, 0, l.longValue());
                    break;
                }
            case 22:
                zw1 zw1Var5 = (zw1) obj3;
                ee[] eeVarArr = (ee[]) obj2;
                TL_stats.TL_statsPollStats tL_statsPollStats = (TL_stats.TL_statsPollStats) obj;
                try {
                    eeVarArr[0].dismiss();
                } catch (Throwable unused2) {
                }
                eeVarArr[0] = null;
                if (tL_statsPollStats != null) {
                    if (tL_statsPollStats.votes_graph instanceof TL_stats.TL_statsGraphError) {
                        xv2.v(null, 2131746763, d51.b0(zw1Var5), R.raw.timer_toast, 24);
                        break;
                    } else {
                        new ay8(zw1Var5.getParentActivity(), zw1Var5.Ka, tL_statsPollStats).show();
                        break;
                    }
                }
                break;
            case 23:
                zw1 zw1Var6 = (zw1) obj3;
                ug7 ug7Var = (ug7) obj2;
                TLRPC.SuggestedPost c = ((ij7) obj).c();
                if (ug7Var != null && ug7Var.k != null) {
                    zw1Var6.getMessagesController().e(ug7Var, c);
                    break;
                }
                break;
            case 24:
                ((zw1) obj3).kc = true;
                ((bl1) obj2).run();
                break;
            case 25:
                ah9 ah9Var = (ah9) obj2;
                String str12 = (String) obj;
                zw1 zw1Var7 = ((qs1) obj3).b;
                if (ah9Var != null) {
                    i2 = ((e) zw1Var7).currentAccount;
                    bh9.f(i2).k(ah9Var.a, str12);
                }
                zw1Var7.i4 = str12;
                zw1Var7.s1.setTitle(str12);
                break;
            case 26:
                ug7 ug7Var2 = (ug7) obj2;
                Long l2 = (Long) obj;
                zw1 zw1Var8 = ((jw1) obj3).a;
                if (zw1Var8.x5()) {
                    loa b7 = loa.b(ug7Var2.C0(), zw1Var8.o6, zw1Var8.I5, zw1Var8.p4, null, false, null, null, null, true, 0, 0, null, false);
                    b7.K = zw1Var8.d7();
                    b7.Y = l2.longValue();
                    zw1Var8.getSendMessagesHelper().q0(b7);
                    break;
                }
                break;
            case 27:
                bf2 bf2Var = (bf2) obj2;
                zw1 zw1Var9 = ((jw1) obj3).a;
                if (((Boolean) obj).booleanValue()) {
                    while (i3 < zw1Var9.D0.getChildCount()) {
                        View childAt = zw1Var9.D0.getChildAt(i3);
                        if (childAt instanceof bf2) {
                            bf2 bf2Var2 = (bf2) childAt;
                            if (bf2Var2.getMessageObject() != null && bf2Var2.getMessageObject().t4()) {
                                bf2Var2.R3();
                            }
                        }
                        i3++;
                    }
                    break;
                } else {
                    if (bf2Var.getMessageObject() != null) {
                        bf2Var.getMessageObject().t2 = Boolean.FALSE;
                    }
                    bf2Var.R3();
                    break;
                }
                break;
            default:
                jw1 jw1Var = (jw1) obj3;
                x0 x0Var = (x0) obj2;
                boolean booleanValue = ((Boolean) obj).booleanValue();
                zw1 zw1Var10 = jw1Var.a;
                if (booleanValue) {
                    zw1Var10.getMessagesController().T4(true);
                    d51.b0(zw1Var10).P(R.raw.chats_infotip, cm.G2(cm.Q2(on6.M0(2131745172, null), -1, 2, new sv1(jw1Var, b2), null), true)).k(true);
                    x0Var.a(Boolean.TRUE);
                    break;
                } else {
                    d51.b0(zw1Var10).I(R.raw.error, on6.M0(2131754296, null), on6.M0(2131754297, null)).j();
                    break;
                }
        }
    }
}
